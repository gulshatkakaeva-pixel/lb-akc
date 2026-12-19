# Практическая работа №4 — Java Message Service

Развитие приложения из работы №1 (Jakarta EE, GlassFish): к «Библиотеке» добавлены
**журналирование** изменений в БД и **оповещения по электронной почте**. Обе функции работают
через JMS: при любом изменении данных приложение отправляет сообщение, а два MDB его получают.

Платформа Jakarta EE выбрана потому, что в задании нужны административные объекты JMS на сервере
приложений и MDB: в GlassFish JMS-брокер встроен.

## Как это работает

```
 Страница (Servlet)
      |
 AuthorService / BookService  --(после изменения)-->  ChangeSender
                                                          |  MapMessage
                                                          v
                                               Topic  jms/ChangeTopic
                                                  |                |
                                                  v                v
                                              LogMdb            MailMdb
                                        (запись в change_log)  (письмо, только для Book)
```

## Задание 1. Таблица журнала

Таблица `change_log` (см. `sql/create_db.sql`, сущность `ChangeLog`):

| Поле | Что хранит |
|---|---|
| `change_type` | тип изменения: INSERT, UPDATE, DELETE |
| `entity_class` | класс сущности: Author или Book |
| `entity_id` | id изменённой записи |
| `details` | суть изменения: новые значения полей (при DELETE — удалённые значения) |
| `created_at` | время изменения |

## Задание 2. Административные объекты JMS

| Объект | JNDI-имя | Тип |
|---|---|---|
| Фабрика соединений | `jms/LibraryConnectionFactory` | `jakarta.jms.ConnectionFactory` |
| Назначение | `jms/ChangeTopic` | `jakarta.jms.Topic` |

**Почему Topic, а не Queue.** Каждое изменение должно получить *два независимых потребителя*:
журнал и оповещения. В очереди (Queue) сообщение достаётся только одному получателю, и второй
остался бы без него. В теме (Topic, «публикация-подписка») каждый подписчик получает свою копию.
Это же позволяет потом добавить новых потребителей, не меняя отправителя.

## Задание 3. Отправка сообщений

Класс `ChangeSender` вызывается из `AuthorService` и `BookService` после добавления, изменения и удаления.

**Почему MapMessage.** Сообщение состоит из нескольких простых именованных полей, поэтому удобен
`MapMessage`: поля читаются по имени, а получатель может проверить, что нужные поля есть.

| Поле | Значение |
|---|---|
| `changeType` | INSERT / UPDATE / DELETE |
| `entityClass` | Author / Book |
| `entityId` | id записи |
| `details` | новые значения полей текстом |

Сообщение отправляется в одной транзакции с изменением данных: если запись в БД отменена,
сообщение не уйдёт.

## Задание 4. MDB журналирования — `LogMdb`

Получает сообщение, проверяет, что это `MapMessage`, что есть все нужные поля и что тип изменения
допустимый, и создаёт строку в `change_log`. Неподходящие сообщения пропускаются с записью в лог сервера.
Журнал можно посмотреть на странице `/log` или запросом `SELECT * FROM change_log;`.

## Задание 5. Условие для оповещений

Письмо отправляется при **любом изменении сущности Book** (добавление, изменение, удаление).
Изменения авторов письма не вызывают.

## Задание 6. MDB оповещений — `MailMdb`

Получает те же сообщения, проверяет структуру и условие (`entityClass = Book`) и отправляет письмо
через почтовую сессию `mail/library`, настроенную на сервере. Если почта недоступна, ошибка пишется
в лог сервера, а работа приложения не прерывается.

**Адрес получателя** задаётся в `MailMdb.java` в константе `RECIPIENTS`. Замените его на свой.

## Задание 7. Запуск

Нужны: JDK 17+, Maven, GlassFish 7, PostgreSQL. `$GF` — папка с GlassFish.

**1. База данных**
- новая база: `psql -U postgres -f sql/create_db.sql`
- база из работы №1 уже есть: `psql -U postgres -d library -f sql/add_change_log.sql`

**2. Драйвер PostgreSQL** положите в `$GF/glassfish/domains/domain1/lib/` (если ещё не сделано в работе №1).

**3. Запуск сервера**
```
$GF/bin/asadmin start-domain
```

**4. Пул соединений и JDBC-ресурс** (если ещё не созданы в работе №1)
```
$GF/bin/asadmin create-jdbc-connection-pool --datasourceclassname org.postgresql.ds.PGSimpleDataSource --restype javax.sql.DataSource --property serverName=localhost:portNumber=5432:databaseName=library:user=postgres:password=ВАШ_ПАРОЛЬ LibraryPool

$GF/bin/asadmin create-jdbc-resource --connectionpoolid LibraryPool jdbc/library
```

**5. Объекты JMS**
```
$GF/bin/asadmin create-jms-resource --restype jakarta.jms.ConnectionFactory jms/LibraryConnectionFactory

$GF/bin/asadmin create-jms-resource --restype jakarta.jms.Topic --property Name=ChangeTopic jms/ChangeTopic
```
Проверка: `$GF/bin/asadmin list-jms-resources`

**6. Почтовая сессия**

Для проверки удобно использовать локальный тестовый SMTP-сервер без пароля (например, smtp4dev или MailHog,
порт 1025). Тогда:
```
$GF/bin/asadmin create-javamail-resource --mailhost localhost --mailuser test --fromaddress library@example.com --property mail.smtp.port=1025 mail/library
```
Для настоящего почтового сервера укажите его `--mailhost` и дополнительные свойства (порт, шифрование,
авторизация) через `--property`; подробности есть в документации GlassFish и вашего почтового провайдера.
Без SMTP-сервера приложение тоже работает, но в логе сервера будет предупреждение, что письмо не отправлено.

**7. Сборка и развёртывание**
```
mvn clean package
$GF/bin/asadmin deploy target/library.war
```

**8. Проверка**
1. Откройте http://localhost:8080/library/ и измените, добавьте или удалите книгу или автора.
2. Откройте «Журнал изменений» (`/log`): появилась запись о каждом изменении.
3. При изменении книги в почтовом ящике получателя (или в интерфейсе тестового SMTP-сервера) появляется письмо.

## Ограничения
- Если удалить автора, его книги удаляются в самой базе (`ON DELETE CASCADE`), и по ним отдельные записи
  в журнале не создаются. Запись будет только об удалении автора.
- Подписки на тему не постоянные: если приложение остановлено, сообщения за это время не доставляются.
