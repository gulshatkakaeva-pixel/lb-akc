# Работа №3. REST-сервис

За основу взята работа №2. Вместо HTML-страниц приложение отдаёт данные через REST API
в формате JSON или XML. Браузер показывает XML как HTML-страницу с помощью XSL.

## JAX-RS или Spring REST

Выбран Spring REST, потому что:
- можно использовать готовые сущности, сервисы и репозитории из работы №2;
- не нужен сервер приложений, Tomcat встроен;
- JSON и XML поддерживаются через Jackson, для XML достаточно одной зависимости.

## API

| Метод | Адрес | Что делает |
|---|---|---|
| GET | `/api/authors` | список авторов |
| GET | `/api/authors/{id}` | один автор |
| GET | `/api/authors/{id}/books` | книги автора |
| POST | `/api/authors` | добавить автора |
| PUT | `/api/authors/{id}` | изменить автора |
| DELETE | `/api/authors/{id}` | удалить автора |
| GET, POST | `/api/books` | список книг, добавить книгу |
| GET, PUT, DELETE | `/api/books/{id}` | одна книга, изменить, удалить |

## JSON и XML

Формат ответа выбирается по заголовку `Accept`, формат тела запроса — по `Content-Type`.
Корневые элементы XML заданы аннотацией `@JacksonXmlRootElement`, для списков сделаны
классы `AuthorList` и `BookList`.

## XSL

Файлы `authors.xsl`, `author.xsl`, `books.xsl`, `book.xsl` лежат в `src/main/resources/static/xsl`.
В них есть ссылки на связанные объекты и списки. Строку `<?xml-stylesheet ...?>` в начало
XML-ответов добавляет `XslFilter` (`src/main/java/library/web`).

## Запуск

1. База и пароль — как в работе №2
2. `mvn spring-boot:run`
3. Открыть http://localhost:8080/api/authors

Примеры запросов:
```
curl -H "Accept: application/json" http://localhost:8080/api/authors
curl -H "Accept: application/xml" http://localhost:8080/api/books/1
curl -X POST -H "Content-Type: application/json" -d '{"name":"Иван Тургенев","country":"Россия"}' http://localhost:8080/api/authors
```

Примечание: Chrome с версии 158 не выполняет XSLT, поэтому там будет виден обычный XML.
XSL-страницы смотрела в другом браузере.
