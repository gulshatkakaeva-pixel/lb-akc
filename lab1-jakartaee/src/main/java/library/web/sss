package library.web;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import library.ejb.AuthorService;

import java.io.IOException;

// Слой представления: сервлет страницы "Авторы"
@WebServlet("/authors")
public class AuthorServlet extends HttpServlet {

    @EJB
    private AuthorService authorService;

    // Показать список (и, если передан ?edit=ID, подставить автора в форму)
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("authors", authorService.findAll());

        String edit = req.getParameter("edit");
        if (edit != null) {
            req.setAttribute("author", authorService.find(Integer.valueOf(edit)));
        }
        req.getRequestDispatcher("/authors.jsp").forward(req, resp);
    }

    // Обработать форму: сохранить или удалить
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        req.setCharacterEncoding("UTF-8");

        String action = req.getParameter("action");
        String idStr = req.getParameter("id");
        Integer id = (idStr == null || idStr.isEmpty()) ? null : Integer.valueOf(idStr);

        if ("delete".equals(action)) {
            authorService.delete(id);
        } else {
            authorService.save(id, req.getParameter("name"), req.getParameter("country"));
        }
        resp.sendRedirect("authors");
    }
}
