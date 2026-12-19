package library.ejb;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import library.entity.Author;
import library.entity.Book;

import java.util.List;

// Бизнес-слой: сессионный EJB для работы с книгами
@Stateless
public class BookService {

    @PersistenceContext(unitName = "libraryPU")
    private EntityManager em;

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
        } else {
            Book b = em.find(Book.class, id);
            b.setTitle(title);
            b.setYear(year);
            b.setAuthor(author);
        }
    }

    public void delete(Integer id) {
        em.remove(em.find(Book.class, id));
    }
}
