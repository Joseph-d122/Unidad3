package ec.com.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;

import ec.com.uce.application.service.FacturaService;
import ec.com.uce.application.service.MailService;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private FacturaService facturaService;

        @Inject
        private MailService mailService;

        @Inject
        private ReporteService reporteService;

        @Override
        public int run(String... args) {
            System.out.println("-----Prueba de nuevo proyecto-----");

            Reporte reporte = new Reporte();
            reporte.setTitulo("Reporte de Ventas del Cordoves");
            reporte.setDescripcion("Consolidado de las ventas del 2026");
            reporte.setAutor("Carlos Andrade");
            reporte.setEstado("Completado");
            reporte.setFechaGeneracion(LocalDateTime.now());

            reporteService.guardar(reporte);
            System.out.println("Reporte " + reporte.getId() + " guardado exitosamente");

            Mail mail = new Mail();
            mail.setRemitente("administracion@uce.edu.ec");
            mail.setDestinatario("jdcondorl@uce.edu.ec");
            mail.setAsunto("Confirmación de Matrícula");
            mail.setCuerpo("Estimado estudiante, su matrícula ha sido procesada con éxito.");
            mail.setFechaEnvio(LocalDateTime.now());

            mailService.guardar(mail);
            System.out.println("Mail guardado exitosamente");

            System.out.println("Reportes encontrados:");
            reporteService.listarTodos().forEach(System.out::println);

            System.out.println("Mails encontrados:");
            mailService.listarTodos().forEach(System.out::println);

            return 0;
        }
    }
}
