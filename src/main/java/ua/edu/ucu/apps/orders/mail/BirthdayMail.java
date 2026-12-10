package ua.edu.ucu.apps.orders.mail;

/** Strategy for birthday greetings. */
public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String subject = "Happy birthday, " + client.getName() + "!";
        String body = MailTemplate.greeting(client)
                + "\n\nHappy birthday! Wishing you joy and fresh flowers all year round.";
        return new Mail(client.getEmail(), subject, body);
    }
}
