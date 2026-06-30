package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mail;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MailService {

    public void guardarMail(Mail mail){
        String nombreHilo= Thread.currentThread().getName();
        System.out.println("nombre del hilo Mail" + nombreHilo);
        mail.persist();
    }

    public Mail buscarMailPorId(Integer id){
        return Mail.findById(id);
    }
}
