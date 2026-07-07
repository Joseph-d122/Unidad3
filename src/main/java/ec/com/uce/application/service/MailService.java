package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mail;
import ec.com.uce.infraestructure.repository.MailRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MailService {

    @Inject
    private MailRepositoryImpl mailRepositoryImpl;

    public void guardarMail(Mail mail) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo Mail: " + nombreHilo);
        System.out.println("ID:" + Thread.currentThread().threadId());
        mail.persist();
    }

    public Mail buscarMailPorId(Integer id) {
        return Mail.findById(id);
    }
}
