-- Вставляем пользователей
INSERT INTO users (name, email)
VALUES ('Anna Petrova', 'anna.petrova@example.com'),
       ('Petr Ivanov', 'petr.ivanov@example.com'),
       ('Charlie Brown', 'charlie.brown@example.com'),
       ('Maria Garcia', 'maria.garcia@example.com'),
       ('David Kim', 'david.kim@example.com'),
       ('Lena Müller', 'lena.mueller@example.com'),
       ('James Wilson', 'james.wilson@example.com'),
       ('Sofia Chen', 'sofia.chen@example.com'),
       ('Alexei Volkov', 'alexei.volkov@example.com'),
       ('Emma Dubois', 'emma.dubois@example.com');

-- Вставляем профили
INSERT INTO profiles (user_id, bio, birth_date, create_at, is_active, height, avatar)
VALUES (1, 'Java-разработчик, люблю котиков и утренний кофе', '1990-05-15', NOW(), TRUE, 165.5, NULL),
       (2, 'Тестировщик, обожаю настольные игры', '1992-04-18', NOW(), TRUE, 178.0, NULL),
       (3, 'UI/UX дизайнер, рисую каждый день', '2002-01-04', NOW(), TRUE, 182.5, NULL),
       (4, 'Frontend-разработчик, фанат React', '1995-07-22', NOW(), TRUE, 160.0, NULL),
       (5, 'Android-разработчик, бегаю по утрам', '1988-11-30', NOW(), FALSE, 175.0, NULL),
       (6, 'Data Analyst, люблю визуализацию данных', '1993-03-10', NOW(), TRUE, 168.5, NULL),
       (7, 'DevOps инженер, люблю автоматизацию', '1985-09-12', NOW(), TRUE, 185.0, NULL),
       (8, 'Python-разработчик, участвую в open-source', '2000-06-18', NOW(), TRUE, 158.0, NULL),
       (9, 'Fullstack, люблю сложные задачи', '1987-12-05', NOW(), TRUE, 172.5, NULL),
       (10, 'QA Lead, пишу тесты на Java и Selenium', '1991-08-25', NOW(), TRUE, 163.0, NULL);

INSERT INTO posts (user_id, title, content, is_public)
VALUES
-- Посты пользователя 1 (Anna Petrova, Java-разработчик)
(1, 'Почему я люблю Spring Boot', 'Spring Boot упрощает разработку backend-приложений на Java. Вот почему я выбираю его каждый раз...', TRUE),
(1, 'Как я начал(а) программировать', 'Всё началось с первой лекции по Java в университете. С тех пор — погружение в мир backend...', TRUE),

-- Посты пользователя 2 (Petr Ivanov, тестировщик)
(2, '5 полезных инструментов для тестировщика', 'В этом посте делюсь своим арсеналом: от Postman до JMeter и Selenium.', TRUE),
(2, 'Разница между smoke и regression тестами', 'Объясняю на пальцах, чем отличаются эти два важных вида тестирования.', TRUE),

-- Посты пользователя 3 (Charlie Brown, UI/UX)
(3, 'Как создать идеальный дизайн-систему', 'Ключевые принципы, которые я использую при создании дизайн-системы для продуктов.', TRUE),
(3, 'Figma vs Adobe XD: мой выбор', 'Сравниваю два популярных инструмента для дизайна интерфейсов.', FALSE), -- черновик

-- Посты пользователя 4 (Maria Garcia, frontend)
(4, 'React Hooks: useState и useEffect на практике', 'Разбираем базовые хуки на реальных примерах из проекта.', TRUE),
(4, 'Зачем нужен useMemo и когда его использовать', 'Оптимизация производительности в React — это важно. Рассказываю, как я подхожу к этому.', TRUE),
(4, 'Мои любимые библиотеки для стилей в React', 'Styled-components, Tailwind, CSS Modules — плюсы и минусы каждого подхода.', TRUE),

-- Посты пользователя 5 (David Kim, Android)
(5, 'Kotlin vs Java в Android-разработке', 'Почему я перешёл на Kotlin и не жалею.', FALSE), -- не опубликован
(5, 'Как ускорить сборку Android-приложения', 'Gradle — мощный, но иногда медленный. Делюсь лайфхаками.', TRUE),

-- Посты пользователя 6 (Lena Müller, Data Analyst)
(6, 'Визуализация данных с помощью Matplotlib', 'Простые графики, которые говорят больше, чем 1000 строк данных.', TRUE),
(6, 'Как я анализирую поведение пользователей', 'Рассказываю о фан-факторе и retention-анализе.', TRUE),

-- Посты пользователя 7 (James Wilson, DevOps)
(7, 'Docker: основы для начинающих', 'Что такое контейнеры и зачем они нужны — объясняю без сложных терминов.', TRUE),
(7, 'Мой CI/CD пайплайн на GitHub Actions', 'Как автоматизирую деплой своих приложений.', TRUE),

-- Посты пользователя 8 (Sofia Chen, Python)
(8, 'Async в Python: asyncio за 10 минут', 'Разбираемся, как писать асинхронный код без головной боли.', TRUE),
(8, 'Почему я участвую в open-source', 'Это не только про код — это про сообщество, рост и обратную связь.', TRUE),

-- Посты пользователя 9 (Alexei Volkov, Fullstack)
(9, 'Как собрать MVP за неделю', 'Мой стек: Node.js + React + MongoDB. Делюсь чек-листом.', TRUE),
(9, 'Борьба с техническим долгом', 'Как я рефакторю старый код, не ломая приложение.', TRUE),

-- Посты пользователя 10 (Emma Dubois, QA Lead)
(10, 'Пишу тесты на Selenium: лучшие практики', 'Page Object Model, явные ожидания, логирование — что помогает мне быть эффективной.', TRUE),
(10, 'Как стать QA Lead: мой путь', 'От стажёра до руководителя команды тестирования за 5 лет.', TRUE);

INSERT INTO user_preferences (user_id, theme, language, metadata)
VALUES
-- Anna Petrova — Java-разработчик, любит светлую тему
(1, 'light', 'en', '{"notifications": {"email": true, "push": true}, "timezone": "Europe/Moscow"}'),

-- Petr Ivanov — тестировщик, использует тёмную тему
(2, 'dark', 'ru', '{"notifications": {"email": false, "push": true}, "timezone": "Europe/Moscow"}'),

-- Charlie Brown — дизайнер, предпочитает auto
(3, 'auto', 'en', '{"notifications": {"email": true, "push": true}, "timezone": "America/New_York"}'),

-- Maria Garcia — frontend, светлая тема
(4, 'light', 'es', '{"notifications": {"email": true, "push": false}, "timezone": "Europe/Madrid"}'),

-- David Kim — Android, тёмная тема
(5, 'dark', 'ko', '{"notifications": {"email": true, "push": true}, "timezone": "Asia/Seoul"}'),

-- Lena Müller — Data Analyst, светлая
(6, 'light', 'de', '{"notifications": {"email": true, "push": true}, "timezone": "Europe/Berlin"}'),

-- James Wilson — DevOps, тёмная
(7, 'dark', 'en', '{"notifications": {"email": true, "push": true}, "timezone": "UTC"}'),

-- Sofia Chen — Python, auto
(8, 'auto', 'zh', '{"notifications": {"email": false, "push": true}, "timezone": "Asia/Shanghai"}'),

-- Alexei Volkov — Fullstack, тёмная
(9, 'dark', 'ru', '{"notifications": {"email": true, "push": true}, "timezone": "Europe/Moscow"}'),

-- Emma Dubois — QA Lead, светлая
(10, 'light', 'fr', '{"notifications": {"email": true, "push": false}, "timezone": "Europe/Paris"}');