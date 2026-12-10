package ua.edu.ucu.apps.orders.mail;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

/**
 * Sends letters through SMTP. Configured by environment variables:
 * SMTP_HOST (default localhost), SMTP_PORT (1025), SMTP_USER, SMTP_PASSWORD (both empty = no login),
 * SMTP_STARTTLS (false), MAIL_FROM (shop@flower-store.local).
 * With docker compose the defaults point to Mailpit; open http://localhost:8025 to read the letters.
 */
public class SmtpMailSender implements MailSender {
    private final Session session;
    private final String from;

    public SmtpMailSender(String host, int port, String user, String password, boolean startTls, String from) {
        Properties props = new Properties();
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.port", String.valueOf(port));
        props.put("mail.smtp.starttls.enable", String.valueOf(startTls));
        props.put("mail.smtp.connectiontimeout", "10000");
        props.put("mail.smtp.timeout", "10000");
        boolean auth = user != null && !user.isBlank();
        props.put("mail.smtp.auth", String.valueOf(auth));
        this.session = auth
                ? Session.getInstance(props, new Authenticator() {
                    @Override
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(user, password);
                    }
                })
                : Session.getInstance(props);
        this.from = from;
    }

    public static SmtpMailSender fromEnvironment() {
        return new SmtpMailSender(
                env("SMTP_HOST", "localhost"),
                Integer.parseInt(env("SMTP_PORT", "1025")),
                env("SMTP_USER", ""),
                env("SMTP_PASSWORD", ""),
                Boolean.parseBoolean(env("SMTP_STARTTLS", "false")),
                env("MAIL_FROM", "shop@flower-store.local"));
    }

    @Override
    public void send(Mail mail) {
        try {
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress(from));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(mail.to()));
            message.setSubject(mail.subject(), StandardCharsets.UTF_8.name());
            message.setText(mail.body(), StandardCharsets.UTF_8.name());
            Transport.send(message);
        } catch (MessagingException e) {
            throw new IllegalStateException("could not send mail to " + mail.to(), e);
        }
    }

    private static String env(String name, String fallback) {
        String value = System.getenv(name);
        return value == null || value.isBlank() ? fallback : value;
    }
}
