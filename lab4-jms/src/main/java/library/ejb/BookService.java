package library.ejb;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import library.entity.Author;
import library.entity.Book;

import java.util.List;

// Бизнес-слой: сессионный EJB для работы с книгами
// После каждого изменения отправляется сообщение в JMS (ChangeSender)
@Stateless
public class BookService {

    @PersistenceContext(unitName = "libraryPU")
    private EntityManager em;

    @EJB
    private ChangeSender sender;

    public List<Book> findAll() {
        return em.createQuery("SELECT b FROM Book b ORDER BY b.id", Book.class).getResultList();
    }

    public Book find(Integer id) {
        return em.find(Book.class, id);
    }

    // Добавление (id == null) или редактирование (id задан)
    public void save(Integer id, String title, Integer year, Integer authorId) {
        Author author = em.find(Author.class, authorId);
        if (id == null) {
            Book b = new Book();
            b.setTitle(title);
            b.setYear(year);
            b.setAuthor(author);
            em.persist(b);
            em.flush(); // id выдаёт база: нужно получить его до отправки сообщения
            sender.send("INSERT", "Book", b.getId(), describe(b));
        } else {
            Book b = em.find(Book.class, id);
            b.setTitle(title);
            b.setYear(year);
            b.setAuthor(author);
            sender.send("UPDATE", "Book", b.getId(), describe(b));
        }
    }

    public void delete(Integer id) {
        Book b = em.find(Book.class, id);
        String details = describe(b); // запоминаем, что удаляем
        em.remove(b);
        sender.send("DELETE", "Book", id, details);
    }

    private String describe(Book b) {
        return "title=" + b.getTitle() + "; year=" + b.getYear()
                + "; author=" + b.getAuthor().getName();
    }
}
