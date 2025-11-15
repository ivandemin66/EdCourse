Проект: Учебная платформа (Spring Boot + JPA + PostgreSQL)

Кратко
- Приложение реализует модель учебной платформы: пользователи (студенты/преподаватели), курсы, модули, уроки, задания, отправки решений, викторины, теги, отзывы и т.д.
- Реализована модель данных (JPA сущности), репозитории Spring Data, сервисный слой и REST API.
- Flyway выполняет миграции схемы, есть CommandLineRunner для загрузки демо‑данных.

Технологии
- Java 17, Spring Boot 3, Spring Data JPA, Hibernate
- Flyway для миграций
- PostgreSQL (production), H2 (in-memory, для разработки и тестов)
- Docker / docker-compose для локального Postgres
- Maven, JUnit + SpringBootTest для интеграционных тестов
- OpenAPI (springdoc) для документации API

Структура репозитория (ключевые каталоги)
- src/main/java/com/example/eduplatform/entities — JPA сущности
- src/main/java/com/example/eduplatform/repositories — Spring Data репозитории
- src/main/java/com/example/eduplatform/services — бизнес‑логика
- src/main/java/com/example/eduplatform/web — REST‑контроллеры
- src/main/resources/db/migration — миграции Flyway (V1__init.sql)
- src/main/resources — конфигурации (application.yml, application-dev.yml)

Предусловия
- Java 17, Maven
- Для запуска с Postgres: Docker (рекомендуется) или локальная PostgreSQL

Запуск локально (рекомендуемый быстрый способ — H2)
1) В корне проекта запустите:
   ./mvnw spring-boot:run
   или (Windows PowerShell):
   .\mvnw.cmd spring-boot:run
2) По умолчанию приложение использует in‑memory H2 и автоматически применяет миграции Flyway и инициализирует демо‑данные.
3) Swagger UI: http://localhost:8080/swagger-ui.html

Запуск с PostgreSQL (Docker)
1) Убедитесь, что Docker запущен.
2) В папке проекта выполните:
   docker compose up -d
   Это создаст контейнер postgres по docker-compose.yml.
3) Установите переменные окружения (PowerShell):
   $env:SPRING_DATASOURCE_URL='jdbc:postgresql://localhost:5432/edu_platform_db'
   $env:SPRING_DATASOURCE_USERNAME='postgres'
   $env:SPRING_DATASOURCE_PASSWORD='postgres'
4) Запустите приложение:
   .\mvnw.cmd spring-boot:run
   Приложение сначала попробует подключиться к Postgres; при успехе Flyway применит миграции из src/main/resources/db/migration.

Тесты
- Запуск интеграционных и юнит тестов:
  ./mvnw test
  (Интеграционные тесты используют H2, профиль test)

Миграции и наполнение данных
- Миграции: src/main/resources/db/migration/V1__init.sql (Flyway)
- Демо‑данные: src/main/java/com/example/eduplatform/config/DataInitializer.java (CommandLineRunner)

Сборка и контейнеризация
- Собрать jar:
  ./mvnw -DskipTests package
- Dockerfile присутствует для сборки образа приложения.

Полезные команды
- docker compose up -d
- docker compose logs --tail 200 postgres
- .\mvnw.cmd spring-boot:run
- .\mvnw.cmd test
- .\mvnw.cmd -DskipTests package

Контакты и дальнейшие шаги
- README можно расширить: добавить примеры запросов (curl), описание DTO и политики авторизации (если добавите Spring Security).
