package ua.edu.ucu.apps.orders.mail;

import java.util.ArrayList;
import java.util.List;

/** Keeps letters in a list. Use it in unit tests. */
public class InMemoryMailSender implements MailSender {
    private final List<Mail> sent = new ArrayList<>();

    @Override
    public void send(Mail mail) {
        sent.add(mail);
    }

    public List<Mail> getSent() {
        return List.copyOf(sent);
    }
}
