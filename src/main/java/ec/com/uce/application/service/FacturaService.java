package ec.com.uce.application.service;

import java.time.LocalDate;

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
public class FacturaService {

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
        this.reporteService.guardarReporte(repo);

        Mail mail = new Mail();
        mail.setAsunto("Factura");
        mail.setDestinatario("jdcondor@uce.edu.ec");
        mail.setFechaEnvio(LocalDate.now());
        this.mailService.guardarMail(mail);

    }

    public Factura buscarPorId(Integer id) {
        return Factura.findById(id);
        /* return this.facturaRepositoryImpl.findById(id); */
    }
}
