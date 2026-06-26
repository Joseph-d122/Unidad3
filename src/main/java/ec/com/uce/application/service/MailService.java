package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mail;
import ec.com.uce.infraestructure.repository.MailRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
@Transactional
public class MailService {

    @Inject
    MailRepositoryImpl mailRepository;

    public List<Mail> listarTodos() {
        return mailRepository.listAll();
    }

    public Mail buscarPorId(Long id) {
        return mailRepository.findById(id);
    }

    public void guardar(Mail mail) {
        mailRepository.persist(mail);
    }

    public void actualizar(Long id, Mail mailActualizado) {
        Mail mailExistente = mailRepository.findById(id);
        mailExistente.setRemitente(mailActualizado.getRemitente());
        mailExistente.setDestinatario(mailActualizado.getDestinatario());
        mailExistente.setAsunto(mailActualizado.getAsunto());
        mailExistente.setCuerpo(mailActualizado.getCuerpo());
        mailExistente.setFechaEnvio(mailActualizado.getFechaEnvio());

    }

    public void eliminar(Long id) {
        mailRepository.deleteById(id);
    }
}
