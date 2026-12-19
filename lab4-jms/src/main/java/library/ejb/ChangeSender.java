package library.ejb;

import jakarta.annotation.Resource;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.jms.JMSConnectionFactory;
import jakarta.jms.JMSContext;
import jakarta.jms.JMSException;
import jakarta.jms.MapMessage;
import jakarta.jms.Topic;

// Бизнес-слой: отправляет сообщение об изменении в тему (Topic) jms/ChangeTopic.
//
// Структура сообщения - MapMessage (набор именованных полей):
//   changeType  - INSERT / UPDATE / DELETE
//   entityClass - Author / Book
//   entityId    - id изменённой записи
//   details     - новые значения полей (текстом)
//
// Сообщение уходит вместе с транзакцией: если сохранение в БД отменено,
// сообщение тоже не будет отправлено.
@Stateless
public class ChangeSender {

    @Inject
    @JMSConnectionFactory("jms/LibraryConnectionFactory")
    private JMSContext context;

    @Resource(lookup = "jms/ChangeTopic")
    private Topic topic;

    public void send(String changeType, String entityClass, Integer entityId, String details) {
        try {
            MapMessage message = context.createMapMessage();
            message.setString("changeType", changeType);
            message.setString("entityClass", entityClass);
            message.setInt("entityId", entityId);
            message.setString("details", details);
            context.createProducer().send(topic, message);
        } catch (JMSException e) {
            throw new EJBException(e);
        }
    }
}
