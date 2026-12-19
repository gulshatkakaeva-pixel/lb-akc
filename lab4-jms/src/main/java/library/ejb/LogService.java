package library.ejb;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import library.entity.ChangeLog;

import java.util.List;

// Бизнес-слой: чтение журнала изменений (для страницы /log)
@Stateless
public class LogService {

    @PersistenceContext(unitName = "libraryPU")
    private EntityManager em;

    // Новые записи сверху
    public List<ChangeLog> findAll() {
        return em.createQuery("SELECT l FROM ChangeLog l ORDER BY l.id DESC", ChangeLog.class)
                .getResultList();
    }
}
