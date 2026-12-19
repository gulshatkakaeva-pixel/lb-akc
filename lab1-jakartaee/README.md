# Работа №1. Приложение на JakartaEE

Приложение «Библиотека»: два списка (авторы и книги), у каждого можно добавлять,
изменять и удалять записи.

## Устройство

- данные: `src/main/java/library/entity` — классы `Author` и `Book` (JPA)
- логика: `src/main/java/library/ejb` — сессионные EJB `AuthorService` и `BookService`
- представление: сервлеты в `src/main/java/library/web` и JSP-страницы в `src/main/webapp`
- база данных: PostgreSQL, скрипт `sql/create_db.sql`

## Запуск

`$GF` — папка с GlassFish. Развёртывание делается через `asadmin`, не через IDE.

1. Создать базу: `psql -U postgres -f sql/create_db.sql`
2. Положить драйвер `postgresql-*.jar` в `$GF/glassfish/domains/domain1/lib/`
3. Запустить сервер: `$GF/bin/asadmin start-domain`
4. Создать подключение к базе (в пароле указать свой):
```
$GF/bin/asadmin create-jdbc-connection-pool --datasourceclassname org.postgresql.ds.PGSimpleDataSource --restype javax.sql.DataSource --property serverName=localhost:portNumber=5432:databaseName=library:user=postgres:password=ВАШ_ПАРОЛЬ LibraryPool
$GF/bin/asadmin create-jdbc-resource --connectionpoolid LibraryPool jdbc/library
```
5. Собрать: `mvn clean package`
6. Развернуть: `$GF/bin/asadmin deploy target/library.war`
7. Открыть http://localhost:8080/library/
