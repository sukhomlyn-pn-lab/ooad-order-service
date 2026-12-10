package ua.edu.ucu.apps.orders.mail;

/** Strategy: how a letter of one kind is written for a given client. */
public interface MailTemplate {
    Mail create(Client client);

    /** "Hi Taras!" for clients under 18, otherwise "Dear Mr. Taras," / "Dear Ms. Olena,". TODO: implement. */
    static String greeting(Client client) {
        throw new UnsupportedOperationException("TODO");
    }
}
