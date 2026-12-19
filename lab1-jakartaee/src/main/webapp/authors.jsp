<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Авторы</title></head>
<body>
    <p><a href="index.jsp">Главная</a> | <a href="books">Книги</a></p>
    <h1>Авторы</h1>

    <table border="1" cellpadding="5">
        <tr><th>ID</th><th>Имя</th><th>Страна</th><th></th></tr>
        <c:forEach var="a" items="${authors}">
            <tr>
                <td>${a.id}</td>
                <td>${a.name}</td>
                <td>${a.country}</td>
                <td>
                    <a href="authors?edit=${a.id}">Изменить</a>
                    <form method="post" action="authors" style="display:inline">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="${a.id}">
                        <button type="submit">Удалить</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>

    <h2>${empty author ? "Добавить автора" : "Изменить автора"}</h2>
    <form method="post" action="authors">
        <input type="hidden" name="id" value="${author.id}">
        Имя: <input type="text" name="name" value="${author.name}" required><br>
        Страна: <input type="text" name="country" value="${author.country}"><br>
        <button type="submit">Сохранить</button>
    </form>
</body>
</html>
