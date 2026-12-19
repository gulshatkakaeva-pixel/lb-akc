package library.web;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import library.ejb.AuthorService;
import library.ejb.BookService;

import java.io.IOException;

// Слой представления: сервлет страницы "Книги"
@WebServlet("/books")
public class BookServlet extends HttpServlet {

    @EJB
    private BookService bookService;

    @EJB
    private AuthorService authorService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("books", bookService.findAll());
        req.setAttribute("authors", authorService.findAll()); // для выпадающего списка

        String edit = req.getParameter("edit");
        if (edit != null) {
            req.setAttribute("book", bookService.find(Integer.valueOf(edit)));
        }
        req.getRequestDispatcher("/books.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        req.setCharacterEncoding("UTF-8");

        String action = req.getParameter("action");
        String idStr = req.getParameter("id");
        Integer id = (idStr == null || idStr.isEmpty()) ? null : Integer.valueOf(idStr);

        if ("delete".equals(action)) {
            bookService.delete(id);
        } else {
            bookService.save(id,
                    req.getParameter("title"),
                    Integer.valueOf(req.getParameter("year")),
                    Integer.valueOf(req.getParameter("authorId")));
        }
        resp.sendRedirect("books");
    }
}
