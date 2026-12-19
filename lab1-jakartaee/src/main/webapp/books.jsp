<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Книги</title></head>
<body>
    <p><a href="index.jsp">Главная</a> | <a href="authors">Авторы</a></p>
    <h1>Книги</h1>

    <table border="1" cellpadding="5">
        <tr><th>ID</th><th>Название</th><th>Год</th><th>Автор</th><th></th></tr>
        <c:forEach var="b" items="${books}">
            <tr>
                <td>${b.id}</td>
                <td>${b.title}</td>
                <td>${b.year}</td>
                <td>${b.author.name}</td>
                <td>
                    <a href="books?edit=${b.id}">Изменить</a>
                    <form method="post" action="books" style="display:inline">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="${b.id}">
                        <button type="submit">Удалить</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>

    <h2>${empty book ? "Добавить книгу" : "Изменить книгу"}</h2>
    <form method="post" action="books">
        <input type="hidden" name="id" value="${book.id}">
        Название: <input type="text" name="title" value="${book.title}" required><br>
        Год: <input type="number" name="year" value="${book.year}" required><br>
        Автор:
        <select name="authorId">
            <c:forEach var="a" items="${authors}">
                <option value="${a.id}" ${a.id == book.author.id ? "selected" : ""}>${a.name}</option>
            </c:forEach>
        </select><br>
        <button type="submit">Сохранить</button>
    </form>
</body>
</html>
