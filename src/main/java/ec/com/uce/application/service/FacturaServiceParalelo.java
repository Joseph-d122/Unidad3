package ec.com.uce.application.service;

import java.time.LocalDate;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import ec.com.uce.application.service.interceptors.MedirTiempo;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
//Esta clase llama a los servicios de manera paralela
//es decir no espera que termine un servicio para llamar al siguiente
public class FacturaServiceParalelo {

    @Inject
    private FacturaRepositoryImpl facturaRepositoryImpl;

    @Inject
    private ReporteService reporteService;

    @Inject
    private MailService mailService;

    //mediante la instanciacion de las clases de tarea se puede 
    //llamar a los servicios de manera paralela
    @MedirTiempo
    public void guardarFactura(Factura factura) {

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo Main" + nombreHilo);
        System.out.println("ID:" + Thread.currentThread().threadId());

        this.facturaRepositoryImpl.persist(factura);

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Reporte repo = new Reporte();
        repo.setNumero("4234234");
        repo.setTitulo("reporte de factura");
        repo.setFecha(LocalDate.now());
        repo.setDescripcion("Factura - 001");
        //this.reporteService.guardarReporte(repo); //ya no va al ser asincrona
        ReporteServiceTarea reporteTarea = new ReporteServiceTarea(repo, reporteService);
        Future<?> reporteFuture = executorService.submit(reporteTarea);

        Mail mail = new Mail();
        mail.setAsunto("Factura");
        mail.setDestinatario("jdcondor@uce.edu.ec");
        mail.setFechaEnvio(LocalDate.now());
        //this.mailService.guardarMail(mail); //ya no va al ser asincrona
        MailServiceTarea mailTarea = new MailServiceTarea(mail, mailService);
        Future<?> mailFuture = executorService.submit(mailTarea);

        //cerrrar el proceso de ejecucion de hilos
        
        try {
            reporteFuture.get();
            mailFuture.get();
        } catch (Exception e) {
            executorService.shutdown();
        } 

    }
}
