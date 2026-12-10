package ua.edu.ucu.apps.orders.mail;

/** Strategy for gift letters, picking chocolates under 18 and wine otherwise. */
public class GiftMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String gift = client.getAge() < 18 ? "chocolates" : "wine";
        String body = MailTemplate.greeting(client)
                + "\n\nWe have prepared a special gift for you: " + gift + ".";
        return new Mail(client.getEmail(), "A gift for you", body);
    }
}
