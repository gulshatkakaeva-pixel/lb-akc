<?xml version="1.0" encoding="UTF-8"?>
<!-- Список авторов: <authors> -> HTML-таблица -->
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="html" encoding="UTF-8"/>

    <xsl:template match="/authors">
        <html>
        <head><meta charset="UTF-8"/><title>Авторы</title></head>
        <body>
            <p><a href="/">Главная</a> | <a href="/api/authors">Авторы</a> | <a href="/api/books">Книги</a></p>
            <h1>Авторы</h1>
            <table border="1" cellpadding="5">
                <tr><th>ID</th><th>Имя</th><th>Страна</th><th>Книги</th></tr>
                <xsl:for-each select="author">
                    <tr>
                        <td><xsl:value-of select="id"/></td>
                        <td><a href="/api/authors/{id}"><xsl:value-of select="name"/></a></td>
                        <td><xsl:value-of select="country"/></td>
                        <td><a href="/api/authors/{id}/books">книги автора</a></td>
                    </tr>
                </xsl:for-each>
            </table>
        </body>
        </html>
    </xsl:template>
</xsl:stylesheet>
