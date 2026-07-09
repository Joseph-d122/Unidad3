package ec.com.uce.application.service;

import ec.com.uce.application.service.interceptors.Auditar;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProcesamientoDatosService {

    @Auditar
    public void validarDatos() throws InterruptedException {
        imprimirInfoHilo("validarDatos");
        Thread.sleep(150); 
    }

    @Auditar
    public void transformarFormato() throws InterruptedException {
        imprimirInfoHilo("transformarFormato");
        Thread.sleep(250); 
    }

    @Auditar
    public void encriptarInformacion() throws InterruptedException {
        imprimirInfoHilo("encriptarInformacion");
        Thread.sleep(300); 
    }

    @Auditar
    public void guardarEnBaseDeDatos() throws InterruptedException {
        imprimirInfoHilo("guardarEnBaseDeDatos");
        Thread.sleep(300); 
    }
    
    private void imprimirInfoHilo(String nombreMetodo) {
        Thread hiloActual = Thread.currentThread();
        System.out.println("...Ejecutando " + nombreMetodo + " Hilo: " + hiloActual.getName() + ", ID: " + hiloActual.getId());
    }
}
