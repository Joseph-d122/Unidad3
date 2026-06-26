package ec.com.uce.infraestructure.repository;

import ec.com.uce.domain.model.Mail;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class MailRepositoryImpl implements PanacheRepository<Mail> {

}
