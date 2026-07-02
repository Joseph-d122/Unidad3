package ec.com.uce.application.service;

import ec.com.uce.domain.model.Mail;

//esta clase que esta destinada a una tarea implementa de runnable
//esto implica que debo implementar el metodo run() que es el que se ejecuta en un hilo especifico
public class MailServiceTarea implements Runnable {

    //@Inject
    private MailService mailService;

    private Mail mail;

    public MailServiceTarea(Mail mail, MailService mailService) {
        this.mail = mail;
        this.mailService = mailService;
    }

    //todo lo que esta dentro se ejecuta en un hilo especifico de manera paralela
    @Override
    public void run() {
        this.mailService.guardarMail(this.mail);
    }

}
