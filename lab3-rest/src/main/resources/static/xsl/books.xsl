<?xml version="1.0" encoding="UTF-8"?>
<!-- Список книг: <books> -> HTML-таблица -->
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="html" encoding="UTF-8"/>

    <xsl:template match="/books">
        <html>
        <head><meta charset="UTF-8"/><title>Книги</title></head>
        <body>
            <p><a href="/">Главная</a> | <a href="/api/authors">Авторы</a> | <a href="/api/books">Книги</a></p>
            <h1>Книги</h1>
            <table border="1" cellpadding="5">
                <tr><th>ID</th><th>Название</th><th>Год</th><th>Автор</th></tr>
                <xsl:for-each select="book">
                    <tr>
                        <td><xsl:value-of select="id"/></td>
                        <td><a href="/api/books/{id}"><xsl:value-of select="title"/></a></td>
                        <td><xsl:value-of select="year"/></td>
                        <td><a href="/api/authors/{author/id}"><xsl:value-of select="author/name"/></a></td>
                    </tr>
                </xsl:for-each>
            </table>
        </body>
        </html>
    </xsl:template>
</xsl:stylesheet>
