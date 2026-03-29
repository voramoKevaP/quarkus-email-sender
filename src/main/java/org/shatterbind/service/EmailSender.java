package org.shatterbind.service;

import io.quarkus.mailer.Mail;
import io.quarkus.mailer.Mailer;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import org.shatterbind.model.Contraparty;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;
import java.util.List;

@ApplicationScoped
public class EmailSender {

    private static final Logger log = LoggerFactory.getLogger(EmailSender.class);

    private final Mailer mailer;
    private final ContrapartyService contrapartyService;

    public EmailSender(Mailer mailer, ContrapartyService contrapartyService) {
        this.mailer = mailer;
        this.contrapartyService = contrapartyService;
    }

    void onStart(@Observes StartupEvent ev) throws Exception {
        log.info("The application is starting... Sending notification email.");

        try (InputStream is = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream("list.csv")) {

            if (is == null) {
                throw new IllegalArgumentException("File list.csv not found!");
            }

            List<Contraparty> list = contrapartyService.parseCsv(is);

            list.forEach(contraparty ->
                    contraparty.getEmails().forEach(email -> {
                        log.info("Email [{}]", email);
                        mailer.send(
                                Mail.withText(email,
                                        "Здрасьте (заголовок)",
                                        "Тута должно быть что-то для письма")
                        );
                        log.info("Email to [{}] sent successfully.", email);
                    })
            );

        } catch (Exception e) {
            log.error("Error while sending notification email.", e);
            Quarkus.asyncExit(1);
        }

        log.info("All emails sent successfully.");
        Quarkus.asyncExit(0);
    }
}
