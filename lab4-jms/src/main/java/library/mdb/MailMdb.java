package library.mdb;

import jakarta.annotation.Resource;
import jakarta.ejb.ActivationConfigProperty;
import jakarta.ejb.EJBException;
import jakarta.ejb.MessageDriven;
import jakarta.jms.JMSException;
import jakarta.jms.MapMessage;
import jakarta.jms.Message;
import jakarta.jms.MessageListener;
import jakarta.mail.MessagingException;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.logging.Level;
import java.util.logging.Logger;

// MDB №2: получает те же сообщения и отправляет письма.
//
// Выбранное условие для оповещений (задание 5):
//   письмо отправляется при любом изменении КНИГИ (entityClass = "Book").
//   Изменения авторов письма не вызывают.
@MessageDriven(activationConfig = {
        @ActivationConfigProperty(propertyName = "destinationLookup", propertyValue = "jms/ChangeTopic"),
        @ActivationConfigProperty(propertyName = "destinationType", propertyValue = "jakarta.jms.Topic")
})
public class MailMdb implements MessageListener {

    private static final Logger LOG = Logger.getLogger(MailMdb.class.getName());

    // Адреса получателей - ЗАМЕНИТЕ на свои
    private static final String[] RECIPIENTS = {"student@example.com"};

    // Почтовая сессия, настроенная на сервере GlassFish (asadmin create-javamail-resource)
    @Resource(lookup = "mail/library")
    private Session mailSession;

    @Override
    public void onMessage(Message message) {
        try {
            if (!(message instanceof MapMessage)) {
                return;
            }
            MapMessage m = (MapMessage) message;
            if (!m.itemExists("changeType") || !m.itemExists("entityClass") || !m.itemExists("entityId")) {
                return;
            }

            // Проверка условия: только изменения книг
            if (!"Book".equals(m.getString("entityClass"))) {
                return;
            }

            String subject = "Библиотека: " + m.getString("changeType") + " Book #" + m.getInt("entityId");
            String text = "Тип изменения: " + m.getString("changeType") + "\n"
                    + "Сущность: " + m.getString("entityClass") + "\n"
                    + "Id: " + m.getInt("entityId") + "\n"
                    + "Данные: " + m.getString("details") + "\n";

            sendMail(subject, text);

        } catch (JMSException e) {
            throw new EJBException(e);
        }
    }

    private void sendMail(String subject, String text) {
        try {
            MimeMessage mail = new MimeMessage(mailSession);
            for (String to : RECIPIENTS) {
                mail.addRecipient(jakarta.mail.Message.RecipientType.TO, new InternetAddress(to));
            }
            mail.setSubject(subject, "UTF-8");
            mail.setText(text, "UTF-8");
            Transport.send(mail);
        } catch (MessagingException e) {
            // Если почта недоступна, просто пишем в лог (иначе сообщение будет приходить снова и снова)
            LOG.log(Level.WARNING, "Не удалось отправить письмо: " + e.getMessage());
        }
    }
}
