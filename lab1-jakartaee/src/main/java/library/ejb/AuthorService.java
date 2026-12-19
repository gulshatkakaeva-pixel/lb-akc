package library.ejb;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import library.entity.Author;

import java.util.List;

// Бизнес-слой: сессионный EJB для работы с авторами
@Stateless
public class AuthorService {

    @PersistenceContext(unitName = "libraryPU")
    private EntityManager em;

    public List<Author> findAll() {
        return em.createQuery("SELECT a FROM Author a ORDER BY a.id", Author.class).getResultList();
    }

    public Author find(Integer id) {
        return em.find(Author.class, id);
    }

    // Добавление (id == null) или редактирование (id задан)
    public void save(Integer id, String name, String country) {
        if (id == null) {
            Author a = new Author();
            a.setName(name);
            a.setCountry(country);
            em.persist(a);
        } else {
            Author a = em.find(Author.class, id);
            a.setName(name);
            a.setCountry(country);
        }
    }

    public void delete(Integer id) {
        em.remove(em.find(Author.class, id));
    }
}
