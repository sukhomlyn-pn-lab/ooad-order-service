package ua.edu.ucu.apps.orders.mail;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

/**
 * Picks the strategy by mail code. BIRTHDAY and GIFT are registered in the constructor;
 * a code without a template is an IllegalArgumentException.
 */
public class MailTemplates {
    private final Map<MailCode, MailTemplate> templates = new EnumMap<>(MailCode.class);

    public MailTemplates() {
        register(MailCode.BIRTHDAY, new BirthdayMail());
        register(MailCode.GIFT, new GiftMail());
    }

    public final void register(MailCode code, MailTemplate template) {
        Objects.requireNonNull(code, "code");
        Objects.requireNonNull(template, "template");
        templates.put(code, template);
    }

    public Mail create(MailInfo info) {
        Objects.requireNonNull(info, "info");
        MailTemplate template = templates.get(info.mailCode());
        if (template == null) {
            throw new IllegalArgumentException("No template registered for " + info.mailCode());
        }
        return template.create(info.client());
    }
}
