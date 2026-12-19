# Практическая работа №2 — Приложение на Spring

Предметная область: **библиотека** (авторы и книги) — та же модель и тот же SQL-скрипт, что в работе №1.

## Архитектура (три слоя)

| Слой | Технология | Где лежит |
|---|---|---|
| Данные | Hibernate/JPA-сущности `Author`, `Book` + репозитории Spring Data | `library/entity`, `library/repository` |
| Бизнес-логика | Spring Beans (`@Service`) `AuthorService`, `BookService` | `library/service` |
| Представление | Spring MVC (`@Controller`) + шаблоны Thymeleaf | `library/controller`, `resources/templates` |

Настройки подключения к БД и Hibernate — в `src/main/resources/application.properties`.
Приложение умеет добавлять, редактировать и удалять и авторов, и книги.

## Требования
- JDK 17+
- Maven
- PostgreSQL

## Запуск

**1. База данных**
```
psql -U postgres -f sql/create_db.sql
```
(если база `library` уже создана в работе №1, повторно запускать скрипт не нужно)

**2. Пароль**
В файле `src/main/resources/application.properties` замените `ВАШ_ПАРОЛЬ` на пароль от PostgreSQL.

**3. Запуск приложения**
```
mvn spring-boot:run
```

**4. Открыть:** http://localhost:8080/

## Сборка в jar (по желанию)
```
mvn clean package
java -jar target/library-spring-1.0.jar
```
