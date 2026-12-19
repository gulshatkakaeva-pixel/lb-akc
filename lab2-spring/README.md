# Работа №2. Приложение на Spring

То же приложение «Библиотека», но на Spring Boot. Модель и SQL-скрипт взяты из работы №1.

## Устройство

- данные: `entity` (классы `Author`, `Book` для Hibernate) и `repository` (Spring Data JPA)
- логика: `service` — классы `AuthorService` и `BookService` (Spring Beans)
- представление: `controller` (Spring MVC) и шаблоны Thymeleaf в `src/main/resources/templates`
- подключение к базе и настройки Hibernate: `src/main/resources/application.properties`

## Запуск

1. Создать базу: `psql -U postgres -f sql/create_db.sql` (если база уже есть с работы №1, пропустить)
2. В `application.properties` указать свой пароль от PostgreSQL
3. Запустить: `mvn spring-boot:run`
4. Открыть http://localhost:8080/
