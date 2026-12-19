<?xml version="1.0" encoding="UTF-8"?>
<!-- Один автор: <author> -> HTML-страница -->
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="html" encoding="UTF-8"/>

    <xsl:template match="/author">
        <html>
        <head><meta charset="UTF-8"/><title>Автор</title></head>
        <body>
            <p><a href="/">Главная</a> | <a href="/api/authors">Авторы</a> | <a href="/api/books">Книги</a></p>
            <h1><xsl:value-of select="name"/></h1>
            <p>ID: <xsl:value-of select="id"/></p>
            <p>Страна: <xsl:value-of select="country"/></p>
            <p><a href="/api/authors/{id}/books">Книги этого автора</a></p>
        </body>
        </html>
    </xsl:template>
</xsl:stylesheet>
