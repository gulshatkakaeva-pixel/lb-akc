# LibraryApp

Практические работы по дисциплине «Технологии промежуточного слоя» (JakartaEE, Spring, REST, JMS).

**Студент:** ФИО ______________________  **Группа:** ________

Во всех работах одна предметная область — **библиотека** (авторы и книги, связь «один автор — много книг»).
Каждая следующая работа развивает предыдущую. В каждой папке есть свой `README.md` с описанием
архитектуры и пошаговой инструкцией запуска.

| Работа | Папка | Тема | Технологии |
|---|---|---|---|
| №1 | [lab1-jakartaee](lab1-jakartaee) | Приложение с типовой архитектурой JakartaEE | JPA, Stateless EJB, Servlet + JSP, GlassFish, PostgreSQL |
| №2 | [lab2-spring](lab2-spring) | Приложение на Spring | Spring Boot, Spring MVC, Hibernate, Spring Data JPA, Thymeleaf |
| №3 | [lab3-rest](lab3-rest) | RESTful веб-сервис | Spring REST, JSON и XML, XSL-преобразования |
| №4 | [lab4-jms](lab4-jms) | Java Message Service | JMS (Topic), MDB, JavaMail, журнал изменений в БД |

## Как проверить

Нужны: JDK 17+, Maven, PostgreSQL. Для работ №1 и №4 дополнительно GlassFish 7.

1. Создать базу данных: `psql -U postgres -f labN-.../sql/create_db.sql`
   (скрипт одинаковый в работах №1–3; в работе №4 в него добавлена таблица журнала `change_log`).
2. Перейти в папку нужной работы и выполнить шаги из её `README.md`:
   - работы №2 и №3 запускаются одной командой `mvn spring-boot:run`;
   - работы №1 и №4 собираются через `mvn clean package` и развёртываются на GlassFish через консоль `asadmin`.

## Структура каждой работы

```
labN-.../
├── pom.xml                      сборка Maven
├── README.md                    описание и инструкция запуска
├── sql/                         скрипты создания и наполнения базы данных
└── src/main/
    ├── java/library/            слои: entity (данные), ejb или service (логика), web или controller (представление)
    ├── resources/               настройки (persistence.xml или application.properties, шаблоны, XSL)
    └── webapp/                  JSP-страницы (только работы №1 и №4)
```
