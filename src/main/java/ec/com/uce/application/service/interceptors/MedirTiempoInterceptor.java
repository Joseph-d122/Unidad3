package ec.com.uce.application.service.interceptors;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@MedirTiempo
@Interceptor
@Priority(1)
public class MedirTiempoInterceptor { 

    @AroundInvoke
    public Object medirTiempo(InvocationContext context) throws Exception {
        long tiempoInicio = System.currentTimeMillis();
        
        // Ejecutar el método interceptado
        Object resultado = context.proceed();
        
        long tiempoFin = System.currentTimeMillis();
        long tiempoTotal = tiempoFin - tiempoInicio;
        
        Thread hiloActual = Thread.currentThread();
        System.out.println("Método: " + context.getMethod().getName() + ", Tiempo de ejecución: " + tiempoTotal + " ms, Hilo: " + hiloActual.getName() + " (ID: " + hiloActual.getId() + ")");
                           
        return resultado;
    }
}
