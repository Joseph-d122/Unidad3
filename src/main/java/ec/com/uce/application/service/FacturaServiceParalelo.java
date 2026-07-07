package ec.com.uce.application.service;

import java.time.LocalDate;
import java.util.concurrent.ExecutionException;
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
// Esta clase llama a los servicios de manera paralela por medio de los runables
public class FacturaServiceParalelo {

    @Inject
    private FacturaRepositoryImpl facturaRepositoryImpl;

    @Inject
    private ReporteServiceTarea reporteServiceTarea;

    @Inject
    private MailServiceTarea mailServiceTarea;

    @Inject
    private ReporteService reporteService;

    @Inject
    private MailService mailService;

    @MedirTiempo
    public void guardarFactura(Factura factura) throws InterruptedException, ExecutionException {

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre del hilo Main: " + nombreHilo);
        System.out.println("ID:" + Thread.currentThread().threadId());

        // 1. Persistir la factura en el hilo principal (funciona perfectamente)
        this.facturaRepositoryImpl.persist(factura);

        // Se conserva el ExecutorService como pide el ingeniero
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        // 2. Preparar datos del Reporte
        Reporte repo = new Reporte();
        repo.setNumero("4234234");
        repo.setTitulo("reporte de factura");
        repo.setFecha(LocalDate.now());
        repo.setDescripcion("Factura - 001");

        this.reporteServiceTarea.setReporte(repo);

        //ReporteServiceTarea reporteTarea = new ReporteServiceTarea(repo);
        Future<?> reporteFuture = executorService.submit(reporteServiceTarea);

        // 3. Preparar datos del Mail
        Mail mail = new Mail();
        mail.setAsunto("Factura");
        mail.setDestinatario("jdcondor@uce.edu.ec");
        mail.setFechaEnvio(LocalDate.now());

        this.mailServiceTarea.setMail(mail);
        Future<?> mailFuture = executorService.submit(mailServiceTarea);

        try {
            // El uso de los throws en la firma del método es para estas dos líneas obligatoriamente
            reporteFuture.get();
            mailFuture.get();
        } finally {
            // Es vital asegurar el cierre del pool manual en un bloque finally
            executorService.shutdown();
        }
    }
}
