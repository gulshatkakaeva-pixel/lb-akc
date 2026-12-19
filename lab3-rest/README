# Практическая работа №3 — RESTful веб-сервис

Предметная область: **библиотека** (авторы и книги). За основу взято приложение из работы №2 (Spring):
та же модель, тот же SQL-скрипт, тот же слой данных. Вместо страниц Thymeleaf теперь REST API.

## Задание 1. JAX-RS или Spring REST

| | JAX-RS | Spring REST |
|---|---|---|
| Что это | Стандарт Jakarta EE (Jersey, RESTEasy) | Часть Spring MVC |
| Классы | `@Path`, `@GET`, `@Produces`, `@Consumes` | `@RestController`, `@GetMapping`, `produces`, `consumes` |
| Запуск | Нужен сервер приложений (GlassFish, WildFly) или отдельная настройка | Встроенный Tomcat, запуск одной командой |
| JSON / XML | Через провайдеры (JSON-B, JAXB) | Через Jackson, подключается зависимостью |
| Внедрение зависимостей | CDI / EJB | Spring Beans |

**Выбран Spring REST.** Аргументы:
1. Используем готовую работу №2: те же сущности, сервисы и репозитории, переписываются только контроллеры.
2. Не нужно настраивать сервер приложений и пул соединений. Приложение запускается командой `mvn spring-boot:run`.
3. JSON и XML поддерживаются почти без кода: достаточно зависимости `jackson-dataformat-xml`.
4. Меньше конфигурации и меньше кода, чем в JAX-RS.

## Архитектура

| Слой | Где лежит |
|---|---|
| Данные (Hibernate/JPA) | `library/entity`, `library/repository` |
| Бизнес-логика (Spring Beans) | `library/service` |
| REST API | `library/controller` |
| XSL-фильтр | `library/web/XslFilter.java` |
| Статическая часть (XSL, стартовая страница) | `src/main/resources/static` |

## Задание 2. REST API

| Метод | Адрес | Действие |
|---|---|---|
| GET | `/api/authors` | список авторов |
| GET | `/api/authors/{id}` | один автор |
| GET | `/api/authors/{id}/books` | книги автора |
| POST | `/api/authors` | добавить автора |
| PUT | `/api/authors/{id}` | изменить автора |
| DELETE | `/api/authors/{id}` | удалить автора |
| GET | `/api/books` | список книг |
| GET | `/api/books/{id}` | одна книга |
| POST | `/api/books` | добавить книгу |
| PUT | `/api/books/{id}` | изменить книгу |
| DELETE | `/api/books/{id}` | удалить книгу |

Коды ответов: 200 (успех), 201 (создано), 204 (удалено), 400 (не указан автор книги), 404 (не найдено).

## Задание 3. JSON и XML

Формат выбирается автоматически:
- ответ: по заголовку запроса `Accept` (`application/json` или `application/xml`);
- тело запроса: по заголовку `Content-Type`.

Как это сделано:
- в `pom.xml` добавлена зависимость `jackson-dataformat-xml`, после этого Spring сам умеет и JSON, и XML;
- в контроллерах указано `produces` и `consumes` с обоими форматами;
- имена XML-элементов заданы аннотацией `@JacksonXmlRootElement` (`<author>`, `<book>`);
- для списков сделаны классы-обёртки `AuthorList` и `BookList`, чтобы в XML был корень `<authors>` / `<books>`.

Примеры XML:
```xml
<author><id>1</id><name>Лев Толстой</name><country>Россия</country></author>

<books>
  <book><id>1</id><title>Война и мир</title><year>1869</year>
    <author><id>1</id><name>Лев Толстой</name><country>Россия</country></author>
  </book>
</books>
```

## Задание 4. XSL-преобразования

Файлы лежат в `src/main/resources/static/xsl/` (статическая часть приложения):

| Файл | Для какого XML |
|---|---|
| `authors.xsl` | список авторов (`<authors>`) |
| `author.xsl` | один автор (`<author>`) |
| `books.xsl` | список книг (`<books>`) |
| `book.xsl` | одна книга (`<book>`) |

В каждой странице есть ссылки на главную, на списки авторов и книг, а также на связанные объекты
(автор книги, книги автора, страница объекта из списка).

## Задание 5. Тег xml-stylesheet

Класс `XslFilter` перехватывает GET-запросы к `/api/*`. Если ответ в формате XML, он добавляет в начало
```
<?xml-stylesheet type="text/xsl" href="/xsl/authors.xsl"?>
```
Имя файла берётся из имени корневого элемента. JSON-ответы фильтр не трогает.

## Запуск

**1. База данных** (если ещё не создана в предыдущих работах)
```
psql -U postgres -f sql/create_db.sql
```

**2. Пароль:** в `src/main/resources/application.properties` замените `ВАШ_ПАРОЛЬ` на пароль от PostgreSQL.

**3. Запуск**
```
mvn spring-boot:run
```

**4. Открыть в браузере:** http://localhost:8080/ , затем http://localhost:8080/api/authors

> **Важно про браузеры.** Chrome, начиная с версии 158 (17 ноября 2026), больше не выполняет XSLT.
> В Chrome вы увидите «голый» XML вместо HTML-страницы. Это не ошибка приложения.
> Проверяйте в браузере, который ещё поддерживает XSLT (например, Firefox или Safari),
> или в Chrome с включённой корпоративной политикой XSLTEnabled.

## Проверка API через curl

```
# список авторов в JSON и в XML
curl -H "Accept: application/json" http://localhost:8080/api/authors
curl -H "Accept: application/xml"  http://localhost:8080/api/authors

# добавить автора (JSON)
curl -X POST -H "Content-Type: application/json" -H "Accept: application/json" \
     -d '{"name":"Иван Тургенев","country":"Россия"}' http://localhost:8080/api/authors

# добавить автора (XML)
curl -X POST -H "Content-Type: application/xml" -H "Accept: application/xml" \
     -d '<author><name>Николай Гоголь</name><country>Россия</country></author>' http://localhost:8080/api/authors

# добавить книгу (автор указывается по id)
curl -X POST -H "Content-Type: application/json" -H "Accept: application/json" \
     -d '{"title":"Отцы и дети","year":1862,"author":{"id":4}}' http://localhost:8080/api/books

# изменить и удалить
curl -X PUT -H "Content-Type: application/json" -d '{"name":"И. С. Тургенев","country":"Россия"}' http://localhost:8080/api/authors/4
curl -X DELETE http://localhost:8080/api/books/6
```
(В Windows PowerShell удобнее использовать `curl.exe` и одинарные кавычки заменить на экранированные двойные, либо Postman.)

В JSON список приходит в виде `{"author":[...]}` / `{"book":[...]}`: так задан формат обёрток для XML.
