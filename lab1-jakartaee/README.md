# Практическая работа №1 — Приложение на JakartaEE

Предметная область: **библиотека** (авторы и книги).

## Архитектура (три слоя)

| Слой | Технология | Где лежит |
|---|---|---|
| Данные | JPA-сущности `Author`, `Book` | `src/main/java/library/entity` |
| Бизнес-логика | Stateless EJB `AuthorService`, `BookService` | `src/main/java/library/ejb` |
| Представление | Servlet + JSP (JSTL) | `src/main/java/library/web`, `src/main/webapp` |

База данных: PostgreSQL, скрипт создания и наполнения — `sql/create_db.sql`.
Приложение умеет добавлять, редактировать и удалять и авторов, и книги.

## Требования
- JDK 17+
- Maven
- GlassFish 7 (Jakarta EE 10)
- PostgreSQL

## Запуск (без IDE, через консоль)

Ниже `$GF` — папка, куда распакован GlassFish.

**1. База данных**
```
psql -U postgres -f sql/create_db.sql
```

**2. Драйвер PostgreSQL** — скачать `postgresql-*.jar` и положить в `$GF/glassfish/domains/domain1/lib/`.

**3. Запуск сервера**
```
$GF/bin/asadmin start-domain
```

**4. Пул соединений и JDBC-ресурс** (имя `jdbc/library` указано в `persistence.xml`)
```
$GF/bin/asadmin create-jdbc-connection-pool --datasourceclassname org.postgresql.ds.PGSimpleDataSource --restype javax.sql.DataSource --property serverName=localhost:portNumber=5432:databaseName=library:user=postgres:password=ВАШ_ПАРОЛЬ LibraryPool

$GF/bin/asadmin create-jdbc-resource --connectionpoolid LibraryPool jdbc/library
```
Проверка: `$GF/bin/asadmin ping-connection-pool LibraryPool`

**5. Сборка**
```
mvn clean package
```
Получится файл `target/library.war`.

**6. Развёртывание**
```
$GF/bin/asadmin deploy target/library.war
```
(или через веб-консоль администратора: http://localhost:4848 → Applications → Deploy)

**7. Открыть:** http://localhost:8080/library/
