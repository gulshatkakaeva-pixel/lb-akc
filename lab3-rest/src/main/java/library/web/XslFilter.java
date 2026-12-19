package library.web;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

// Фильтр: добавляет в начало XML-ответов REST-сервиса строку
//   <?xml-stylesheet type="text/xsl" href="/xsl/ИМЯ.xsl"?>
// чтобы браузер сам превратил XML в HTML-страницу.
// Имя файла стилей = имя корневого элемента: authors -> authors.xsl, book -> book.xsl и т.д.
// JSON-ответы фильтр не трогает.
@Component
public class XslFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain chain) throws ServletException, IOException {

        // Нас интересуют только GET-запросы к API
        if (!"GET".equals(request.getMethod()) || !request.getRequestURI().startsWith("/api/")) {
            chain.doFilter(request, response);
            return;
        }

        // Пропускаем запрос дальше, но ответ пока "перехватываем" в обёртку
        ContentCachingResponseWrapper wrapper = new ContentCachingResponseWrapper(response);
        chain.doFilter(request, wrapper);

        String type = wrapper.getContentType();
        boolean isXml = wrapper.getStatus() == 200 && type != null && type.contains("xml");

        if (!isXml) {
            wrapper.copyBodyToResponse(); // JSON и ошибки отдаём как есть
            return;
        }

        String body = new String(wrapper.getContentAsByteArray(), StandardCharsets.UTF_8);
        String root = body.substring(1).split("[ />]")[0]; // имя первого тега, например "authors"
        String stylesheet = "<?xml-stylesheet type=\"text/xsl\" href=\"/xsl/" + root + ".xsl\"?>";

        byte[] result = (stylesheet + body).getBytes(StandardCharsets.UTF_8);
        response.setContentLength(result.length);
        response.getOutputStream().write(result);
    }
}
