package com.javarush;

import com.javarush.entity.Profile;
import com.javarush.entity.UserPreference;
import com.javarush.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Map;

public class BlobDemo {

    public static void main(String[] args) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = null;

            try {
                tx = session.beginTransaction();

                // Найдём профиль
                Profile profile = session.get(Profile.class, 1L);

                // Загрузим изображение как массив байт
                byte[] avatarBytes = Files.readAllBytes(Paths.get("src/main/resources/vid-na-trehmernuu-mul-tasnuu-pticu.jpg"));

                // Установим аватар
                profile.setAvatar(avatarBytes);

                // Сохраняем
                tx.commit();

                System.out.println("✅ Аватар успешно загружен и сохранён в БД!");

                // Начинаем транзакцию — все операции с базой данных будут выполнены в рамках одной транзакции
                tx = session.beginTransaction();

                // Загружаем сущность UserPreference по её идентификатору (ID = 1)
                // Метод session.get() немедленно выполняет запрос к БД и возвращает объект
                UserPreference pref = session.get(UserPreference.class, 1);

// Получаем поле metadata из объекта UserPreference
// Ожидается, что это поле имеет тип Map<String, Object> и хранит произвольные данные в формате "ключ-значение"
                Map<String, Object> data = pref.getMetadata();

// Из общего мета-объекта извлекаем вложенный объект "notifications"
// Предполагается, что в metadata есть ключ "notifications", значение которого — тоже Map
                Map<String, Object> notifications = (Map<String, Object>) data.get("notifications");

// Из объекта notifications извлекаем значение по ключу "email"
// Ожидается, что это булево значение (true/false), указывающее, включены ли email-уведомления
                boolean emailEnabled = (Boolean) notifications.get("email");

// Выводим на экран содержимое объекта notifications (для отладки)
                System.out.println(notifications);

// Выводим значение флага emailEnabled (для проверки)
                System.out.println(emailEnabled);

// Завершаем транзакцию — фиксируем изменения (в данном случае чтение, так что изменения нет, но закрыть нужно)
                tx.commit();


            } catch (Exception e) {
                if (tx != null) tx.rollback();
                System.err.println("Ошибка при сохранении аватара: " + e.getMessage());
                e.printStackTrace();
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            HibernateUtil.shutdown();
        }
    }
}