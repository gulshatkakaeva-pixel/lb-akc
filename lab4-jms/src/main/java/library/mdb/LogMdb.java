package library.mdb;

import jakarta.ejb.ActivationConfigProperty;
import jakarta.ejb.EJBException;
import jakarta.ejb.MessageDriven;
import jakarta.jms.JMSException;
import jakarta.jms.MapMessage;
import jakarta.jms.Message;
import jakarta.jms.MessageListener;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import library.entity.ChangeLog;

import java.time.LocalDateTime;
import java.util.List;
import java.util.logging.Logger;

// MDB №1: получает сообщения об изменениях и записывает их в таблицу change_log
@MessageDriven(activationConfig = {
        @ActivationConfigProperty(propertyName = "destinationLookup", propertyValue = "jms/ChangeTopic"),
        @ActivationConfigProperty(propertyName = "destinationType", propertyValue = "jakarta.jms.Topic")
})
public class LogMdb implements MessageListener {

    private static final Logger LOG = Logger.getLogger(LogMdb.class.getName());
    private static final List<String> TYPES = List.of("INSERT", "UPDATE", "DELETE");

    @PersistenceContext(unitName = "libraryPU")
    private EntityManager em;

    @Override
    public void onMessage(Message message) {
        try {
            // 1. Проверяем тип сообщения
            if (!(message instanceof MapMessage)) {
                LOG.warning("Получено сообщение неверного типа, пропускаем: " + message.getClass());
                return;
            }
            MapMessage m = (MapMessage) message;

            // 2. Проверяем структуру: должны быть нужные поля и допустимый тип изменения
            if (!m.itemExists("changeType") || !m.itemExists("entityClass") || !m.itemExists("entityId")
                    || !TYPES.contains(m.getString("changeType"))) {
                LOG.warning("Сообщение с неверной структурой, пропускаем");
                return;
            }

            // 3. Создаём запись в журнале
            ChangeLog entry = new ChangeLog();
            entry.setChangeType(m.getString("changeType"));
            entry.setEntityClass(m.getString("entityClass"));
            entry.setEntityId(m.getInt("entityId"));
            entry.setDetails(m.getString("details"));
            entry.setCreatedAt(LocalDateTime.now());
            em.persist(entry);

        } catch (JMSException e) {
            throw new EJBException(e);
        }
    }
}
