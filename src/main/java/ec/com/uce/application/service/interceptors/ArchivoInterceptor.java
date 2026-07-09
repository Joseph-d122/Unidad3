package ec.com.uce.application.service.interceptors;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;

import ec.com.uce.domain.model.Estudiante;
import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Archivo
@Interceptor
@Priority(2) 
public class ArchivoInterceptor {

    @AroundInvoke
    public Object registrarEnArchivo(InvocationContext context) throws Exception {
        Object[] parametros = context.getParameters();
        
        Object resultado = context.proceed();

        if (parametros != null && parametros.length > 0) {
            Object entidad = parametros[0];
            String nombreClase = entidad.getClass().getSimpleName();
            String nombreArchivo = nombreClase + ".txt";

            try (FileWriter fw = new FileWriter(nombreArchivo, true);
                 PrintWriter pw = new PrintWriter(fw)) {
                
                pw.println("Fecha: " + LocalDateTime.now());
                pw.println("Acción: " + context.getMethod().getName());
                pw.println("Datos: "+ entidad.toString());
                System.out.println("Datos guardados en: " + nombreArchivo);
            } catch (IOException e) {
                System.err.println("Error al escribir en el archivo: " + e.getMessage());
            }
        }

        return resultado;
    }
}
