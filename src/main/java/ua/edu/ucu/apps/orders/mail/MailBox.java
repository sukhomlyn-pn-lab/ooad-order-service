package ua.edu.ucu.apps.orders.mail;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Collects what has to be sent; sendAll() writes each letter with its strategy and sends it. */
public class MailBox {
    private final MailTemplates templates;
    private final MailSender sender;
    private final List<MailInfo> infos = new ArrayList<>();

    public MailBox(MailTemplates templates, MailSender sender) {
        this.templates = Objects.requireNonNull(templates, "templates");
        this.sender = Objects.requireNonNull(sender, "sender");
    }

    public void addMailInfo(MailInfo info) {
        infos.add(Objects.requireNonNull(info, "info"));
    }

    public int size() {
        return infos.size();
    }

    /** Sends everything and empties the box. Returns how many letters were sent. */
    public int sendAll() {
        List<MailInfo> pending = List.copyOf(infos);
        infos.clear();
        for (MailInfo info : pending) {
            sender.send(templates.create(info));
        }
        return pending.size();
    }
}
