package ua.edu.ucu.apps.orders.mail;

/** Collects what has to be sent; sendAll() writes each letter with its strategy and sends it. TODO: implement. */
public class MailBox {

    public MailBox(MailTemplates templates, MailSender sender) {
        // TODO
    }

    public void addMailInfo(MailInfo info) {
        throw new UnsupportedOperationException("TODO");
    }

    public int size() {
        throw new UnsupportedOperationException("TODO");
    }

    /** Sends everything and empties the box. Returns how many letters were sent. */
    public int sendAll() {
        throw new UnsupportedOperationException("TODO");
    }
}
