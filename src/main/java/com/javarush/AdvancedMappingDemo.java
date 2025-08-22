package com.javarush;

import com.javarush.entity.*;
import com.javarush.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;

public class AdvancedMappingDemo {

    public static void main(String[] args) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            Transaction tx = session.beginTransaction();

            // Демонстрация: Маппинг enum через @Enumerated(EnumType.STRING)
            // Получаем настройки пользователя с id = 1
            UserPreference pref = session.get(UserPreference.class, 1);

            if (pref != null) {
                System.out.println("👤 Пользователь ID: " + pref.getUser().getId());
                System.out.println("🎨 Тема интерфейса: " + pref.getTheme()); // Выведет: LIGHT, DARK или AUTO
                System.out.println("🌍 Язык: " + pref.getLanguage());
                System.out.println("🔔 JSON-настройки: " + pref.getMetadata());
            } else {
                System.err.println("UserPreference с ID=1 не найден. Убедитесь, что данные вставлены в БД.");
            }

            Profile profile = session.get(Profile.class, 1);
            System.out.println("Дата рождения: " + profile.getBirthDate());
            System.out.println("Возраст: " + profile.getAge());


            // Найдём профиль пользователя по ID (например, у Anna Petrova)
            Profile profile1 = session.createQuery("SELECT p FROM Profile p WHERE p.user.id = :userId", Profile.class)
                    .setParameter("userId", 1)
                    .getSingleResult();

            // Создаём новый адрес
            Address newAddress = Address.builder()
                    .country("Russia")
                    .city("Moscow")
                    .street("Tverskaya St.")
                    .home("10")
                    .build();

            // Устанавливаем адрес в профиль
            profile1.setAddress(newAddress);

            // Сохраняем изменения
            // Никакого session.update() не нужно — т.к. объект в состоянии "managed"
            // Любое изменение в рамках транзакции будет автоматически синхронизировано с БД


            System.out.println("\n--- 🕰 ДЕМО: Работа с временной зоной ---");

            // 1. Узнаём, какая временная зона установлена в JVM
            System.out.println("Текущая зона JVM: " + ZoneId.systemDefault());

            // 2. Пример: пользователь создаёт пост в Минске
            LocalDateTime localPostTime = LocalDateTime.now();
            ZoneId localZone = ZoneId.of("Europe/Minsk");
            OffsetDateTime localTime = localPostTime.atZone(localZone).toOffsetDateTime();

            System.out.println("Время в Минске: " + localTime);

            // 3. Сохраняем в UTC (рекомендуемый способ)
            OffsetDateTime utcTime = localTime.withOffsetSameInstant(ZoneOffset.UTC);
            System.out.println("Сохраняем в UTC: " + utcTime);

            // 4. При отображении — конвертируем обратно
            OffsetDateTime userTime = utcTime.withOffsetSameInstant(ZoneOffset.of("+03:00")); // или ZoneId.of("Europe/Moscow")
            System.out.println("Пользователь видит: " + userTime);

            // 5. Форматированный вывод
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
            System.out.println("Форматировано: " + userTime.format(formatter));


            //1. Создаём пост
            User user = session.get(User.class, 3);
            Post post = Post.builder()
                    .user(user)
                    .title("Новый пост")
                    .content("Содержимое...")
                    .isPublic(true)
                    .build();

            session.persist(post);
            tx.commit(); // → createdAt = NOW(), updatedAt = NOW()

            //2. Ждём немного
            Thread.sleep(2000);

            //3. Обновляем пост
            tx = session.beginTransaction();
            post.setTitle("Обновлённый заголовок");
            // Ничего больше не делаем — время обновится автоматически
            tx.commit(); // → updatedAt = NOW() (новое время!)

            System.out.println("Создан: " + post.getCreatedAt());
            System.out.println("Обновлён: " + post.getUpdatedAt());

            tx = session.beginTransaction();


            // 1. Получаем пользователя
            User user1 = session.createQuery("SELECT u FROM User u WHERE u.email = :email", User.class)
                    .setParameter("email", "anna.petrova@example.com")
                    .getSingleResult();

            // 2. Создаём новый пост (сработает @PrePersist)
            Post post1 = Post.builder()
                    .user(user1)
                    .title("Мой первый пост о жизненном цикле в Hibernate")
                    .content("Сегодня я узнал, как работают @PrePersist и @PreUpdate.")
                    .isPublic(true)
                    .build();
            // → @PrePersist вызывается здесь
            session.persist(post1);

            // 3. Сохраняем
            tx.commit(); // → INSERT в БД

            System.out.println("\n✅ Пост успешно создан: " + post.getTitle());
            System.out.println("📅 Создан: " + post.getCreatedAt());
            System.out.println("🔄 Обновлён: " + post.getUpdatedAt());

            // 4. Обновим пост (сработает @PreUpdate)
            tx = session.beginTransaction();

            post.setTitle("Обновлённый: Как работают @PrePersist и @PreUpdate");
            // Никаких дополнительных вызовов — Hibernate сам вызовет @PreUpdate при коммите

            tx.commit(); // → UPDATE в БД, @PreUpdate сработает

            System.out.println("\n✅ Пост успешно обновлён");
            System.out.println("🔄 Новое время обновления: " + post.getUpdatedAt());


        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
        }
    }
}