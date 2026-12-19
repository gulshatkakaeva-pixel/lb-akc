<?xml version="1.0" encoding="UTF-8"?>
<!-- Одна книга: <book> -> HTML-страница -->
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="html" encoding="UTF-8"/>

    <xsl:template match="/book">
        <html>
        <head><meta charset="UTF-8"/><title>Книга</title></head>
        <body>
            <p><a href="/">Главная</a> | <a href="/api/authors">Авторы</a> | <a href="/api/books">Книги</a></p>
            <h1><xsl:value-of select="title"/></h1>
            <p>ID: <xsl:value-of select="id"/></p>
            <p>Год: <xsl:value-of select="year"/></p>
            <p>Автор: <a href="/api/authors/{author/id}"><xsl:value-of select="author/name"/></a></p>
        </body>
        </html>
    </xsl:template>
</xsl:stylesheet>
