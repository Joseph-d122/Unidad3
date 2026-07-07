package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mail;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

//esta clase que esta destinada a una tarea implementa de runnable
//esto implica que debo implementar el metodo run() que es el que se ejecuta en un hilo especifico
@Dependent
public class MailServiceTarea implements Runnable {

    @Inject
    private MailService mailService;

    private Mail mail;

    /* public MailServiceTarea(Mail mail, MailService mailService) {
        this.mail = mail;
        this.mailService = mailService;
    } */
    //todo lo que esta dentro se ejecuta en un hilo especifico de manera paralela
    @Override
    public void run() {
        System.out.println("Nombre del hilo MailServiceTarea: " + Thread.currentThread().getName());
        this.mailService.guardarMail(this.mail);
        System.out.println("Termino el hilo");
    }

    public Mail getMail() {
        return mail;
    }

    public void setMail(Mail mail) {
        this.mail = mail;
    }

}
