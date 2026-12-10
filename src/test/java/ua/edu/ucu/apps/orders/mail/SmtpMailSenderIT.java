package ua.edu.ucu.apps.orders.mail;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;

/**
 * Sends a real letter through SMTP and finds it in Mailpit.
 * Runs only when MAILPIT_URL is set (docker compose run --rm test, and in CI); skipped otherwise.
 */
@EnabledIfEnvironmentVariable(named = "MAILPIT_URL", matches = ".+")
class SmtpMailSenderIT {

    @Test
    void letterArrivesInMailpit() throws Exception {
        String subject = "Integration " + UUID.randomUUID();
        SmtpMailSender.fromEnvironment().send(new Mail("test@example.com", subject, "Привіт з тесту"));

        HttpClient http = HttpClient.newHttpClient();
        String search = System.getenv("MAILPIT_URL") + "/api/v1/search?query=" + subject.replace(" ", "%20");
        String body = "";
        for (int i = 0; i < 20 && !body.contains(subject); i++) {
            Thread.sleep(250);
            body = http.send(HttpRequest.newBuilder(URI.create(search)).build(),
                    HttpResponse.BodyHandlers.ofString()).body();
        }
        assertTrue(body.contains(subject), "Mailpit did not receive the letter: " + body);
    }
}
