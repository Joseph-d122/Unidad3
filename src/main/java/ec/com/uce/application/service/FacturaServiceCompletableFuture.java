package ec.com.uce.application.service;

import java.time.LocalDate;
import java.util.concurrent.CompletableFuture;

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
//Forma dos de hacer la llamada a los servicios en paralelo con el CompletableFuture
public class FacturaServiceCompletableFuture {

    @Inject
    private FacturaRepositoryImpl facturaRepositoryImpl;

    @Inject
    private ReporteService reporteService;

    @Inject
    private MailService mailService;

    @MedirTiempo
    public void guardar(Factura factura) {

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo Main: " + nombreHilo);
        System.out.println("ID:" + Thread.currentThread().threadId());

        this.facturaRepositoryImpl.persist(factura);

        Reporte repo = new Reporte();
        repo.setNumero("4234234");
        repo.setTitulo("reporte de factura");
        repo.setFecha(LocalDate.now());
        repo.setDescripcion("Factura - 001");

        CompletableFuture<Void> completableReporte = CompletableFuture.runAsync(() -> this.reporteService.guardarReporte(repo));

        Mail mail = new Mail();
        mail.setAsunto("Factura");
        mail.setDestinatario("jdcondor@uce.edu.ec");
        mail.setFechaEnvio(LocalDate.now());

        CompletableFuture<Void> completableMail = CompletableFuture.runAsync(()-> this.mailService.guardarMail(mail));
        
        //Espera hasta que las dos tareas/hilos asincronas terminen para continuar
        CompletableFuture.allOf(completableReporte, completableMail).join();

    }

}
