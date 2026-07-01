package ec.com.uce.application.service;

import ec.com.uce.application.service.interceptors.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProcesamientoDatosService {

    @MedirTiempo
    public void validarDatos() throws InterruptedException {
        imprimirInfoHilo("validarDatos");
        Thread.sleep(150); 
    }

    @MedirTiempo
    public void transformarFormato() throws InterruptedException {
        imprimirInfoHilo("transformarFormato");
        Thread.sleep(250); 
    }

    @MedirTiempo
    public void encriptarInformacion() throws InterruptedException {
        imprimirInfoHilo("encriptarInformacion");
        Thread.sleep(300); 
    }

    @MedirTiempo
    public void guardarEnBaseDeDatos() throws InterruptedException {
        imprimirInfoHilo("guardarEnBaseDeDatos");
        Thread.sleep(300); 
    }

    private void imprimirInfoHilo(String nombreMetodo) {
        Thread hiloActual = Thread.currentThread();
        System.out.println("...Ejecutando " + nombreMetodo + " Hilo: " + hiloActual.getName() + ", ID: " + hiloActual.getId());
    }
}
