<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Журнал изменений</title></head>
<body>
    <p><a href="index.jsp">Главная</a> | <a href="authors">Авторы</a> | <a href="books">Книги</a></p>
    <h1>Журнал изменений</h1>

    <table border="1" cellpadding="5">
        <tr><th>ID</th><th>Время</th><th>Тип</th><th>Сущность</th><th>Id записи</th><th>Данные</th></tr>
        <c:forEach var="l" items="${logs}">
            <tr>
                <td>${l.id}</td>
                <td>${l.createdAt}</td>
                <td>${l.changeType}</td>
                <td>${l.entityClass}</td>
                <td>${l.entityId}</td>
                <td>${l.details}</td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>
