package ec.com.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;

import ec.com.uce.application.service.EstudianteService;
import ec.com.uce.domain.model.Auditoria;
import ec.com.uce.domain.model.Estudiante;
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
        private EstudianteService estudianteService;

        @Override
        public int run(String... args) throws Exception {
            
            String nombreHilo = Thread.currentThread().getName();
            System.out.println("nombre del hilo Main: " + nombreHilo);
            System.out.println("ID:" + Thread.currentThread().threadId());

            Estudiante estudiante = new Estudiante();
            estudiante.setNombre("Joseph");
            estudiante.setApellido("Condor");
            estudiante.setGenero("Masculino");
            estudiante.setFechaNacimiento(LocalDate.of(2000, 12, 12));
            
            this.estudianteService.crear(estudiante);
            System.out.println("Estudiante creado con ID: " + estudiante.getId());

            estudiante.setNombre("Joseph Actualizado");
            this.estudianteService.actualizar(estudiante);
            System.out.println("Estudiante actualizado");

            this.estudianteService.eliminar(estudiante.getId());
            System.out.println("Estudiante eliminado");

            return 0;
        }
    }
}