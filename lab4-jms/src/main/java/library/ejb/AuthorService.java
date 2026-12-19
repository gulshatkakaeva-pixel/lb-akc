package library.ejb;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import library.entity.Author;

import java.util.List;

// Бизнес-слой: сессионный EJB для работы с авторами
// После каждого изменения отправляется сообщение в JMS (ChangeSender)
@Stateless
public class AuthorService {

    @PersistenceContext(unitName = "libraryPU")
    private EntityManager em;

    @EJB
    private ChangeSender sender;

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
            em.flush(); // id выдаёт база: нужно получить его до отправки сообщения
            sender.send("INSERT", "Author", a.getId(), describe(a));
        } else {
            Author a = em.find(Author.class, id);
            a.setName(name);
            a.setCountry(country);
            sender.send("UPDATE", "Author", a.getId(), describe(a));
        }
    }

    public void delete(Integer id) {
        Author a = em.find(Author.class, id);
        String details = describe(a); // запоминаем, что удаляем
        em.remove(a);
        sender.send("DELETE", "Author", id, details);
    }

    private String describe(Author a) {
        return "name=" + a.getName() + "; country=" + a.getCountry();
    }
}
