package library.web;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import library.ejb.LogService;

import java.io.IOException;

// Слой представления: страница "Журнал изменений"
@WebServlet("/log")
public class LogServlet extends HttpServlet {

    @EJB
    private LogService logService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("logs", logService.findAll());
        req.getRequestDispatcher("/log.jsp").forward(req, resp);
    }
}
