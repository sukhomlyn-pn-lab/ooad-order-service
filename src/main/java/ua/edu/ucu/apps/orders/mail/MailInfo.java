package ua.edu.ucu.apps.orders.mail;

/** Who gets a letter and which kind. */
public record MailInfo(Client client, MailCode mailCode) {
}
