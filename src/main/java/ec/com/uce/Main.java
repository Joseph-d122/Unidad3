package ec.com.uce;

import ec.com.uce.application.service.ProcesamientoDatosService;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    ProcesamientoDatosService procesamientoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        long inicioMain = System.currentTimeMillis();
        Thread hiloMain = Thread.currentThread();
    
        System.out.println("Inicio hilo: " + hiloMain.getName() + ", ID: " + hiloMain.getId());

        procesamientoService.validarDatos();
        procesamientoService.transformarFormato();
        procesamientoService.encriptarInformacion();
        procesamientoService.guardarEnBaseDeDatos();

        long finMain = System.currentTimeMillis();
        System.out.println("Fin Main: " + (finMain - inicioMain) + " ms");
        
        return 0;
    }
}