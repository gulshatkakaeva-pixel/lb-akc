# Работа №4. JMS

К приложению из работы №1 (JakartaEE) добавлены журнал изменений и оповещения по почте.
При каждом добавлении, изменении или удалении автора или книги отправляется JMS-сообщение,
которое получают два MDB.

## Что сделано

1. Таблица `change_log` (тип изменения, класс сущности, id, новые значения, время) — `sql/create_db.sql`
2. Объекты JMS на сервере: фабрика соединений `jms/LibraryConnectionFactory` и тема `jms/ChangeTopic`.
   Выбрана тема (Topic), а не очередь, потому что каждое сообщение нужно двум получателям
   (журнал и почта), а из очереди сообщение получает только один.
3. `ChangeSender` отправляет `MapMessage` с полями `changeType`, `entityClass`, `entityId`, `details`.
   Вызывается из `AuthorService` и `BookService`.
4. `LogMdb` проверяет тип и поля сообщения и записывает строку в `change_log`.
5. Оповещения отправляются при любом изменении книги (`Book`).
6. `MailMdb` проверяет это условие и отправляет письмо через почтовую сессию `mail/library`.
   Адрес получателя задаётся в `MailMdb.java` (константа `RECIPIENTS`).

Журнал можно посмотреть на странице `/log`.

## Запуск

Шаги 1–4 такие же, как в работе №1 (если таблица `change_log` ещё не создана, выполнить
`psql -U postgres -d library -f sql/add_change_log.sql`).

5. Создать объекты JMS:
```
$GF/bin/asadmin create-jms-resource --restype jakarta.jms.ConnectionFactory jms/LibraryConnectionFactory
$GF/bin/asadmin create-jms-resource --restype jakarta.jms.Topic --property Name=ChangeTopic jms/ChangeTopic
```
6. Создать почтовую сессию (для проверки использовался локальный тестовый SMTP-сервер на порту 1025):
```
$GF/bin/asadmin create-javamail-resource --mailhost localhost --mailuser test --fromaddress library@example.com --property mail.smtp.port=1025 mail/library
```
7. Собрать и развернуть:
```
mvn clean package
$GF/bin/asadmin deploy target/library.war
```
8. Открыть http://localhost:8080/library/, изменить данные и посмотреть «Журнал изменений».
