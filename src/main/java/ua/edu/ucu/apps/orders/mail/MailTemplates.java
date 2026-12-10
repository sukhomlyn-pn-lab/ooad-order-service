package ua.edu.ucu.apps.orders.mail;

/**
 * Picks the strategy by mail code. BIRTHDAY and GIFT are registered in the constructor;
 * a code without a template is an IllegalArgumentException. TODO: implement (no switch on the code).
 */
public class MailTemplates {

    public MailTemplates() {
        // TODO
    }

    public final void register(MailCode code, MailTemplate template) {
        throw new UnsupportedOperationException("TODO");
    }

    public Mail create(MailInfo info) {
        throw new UnsupportedOperationException("TODO");
    }
}
