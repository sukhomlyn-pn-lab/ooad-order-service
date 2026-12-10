package ua.edu.ucu.apps.orders.mail;

/** Where letters go: a real SMTP server, or a list in memory for tests. */
public interface MailSender {
    void send(Mail mail);
}
