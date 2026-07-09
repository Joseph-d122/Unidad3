package ec.com.uce.application.service.interceptors;

import java.time.LocalDateTime;
import java.util.Arrays;

import ec.com.uce.application.service.AuditoriaService;
import ec.com.uce.domain.model.Auditoria;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Auditar
@Interceptor
@Priority(1)
public class AuditarInterceptor {

    @Inject
    private AuditoriaService auditoriaService;

    @AroundInvoke
    public Object medir(InvocationContext context) throws Exception {

        String nombreMetodo = context.getMethod().getName();
        String nombreClase = context.getMethod().getDeclaringClass().getSimpleName();
        String nombreHilo = Thread.currentThread().getName();
        
        Object[] parametros = context.getParameters();
        String argumentosString = (parametros != null && parametros.length > 0) ? Arrays.deepToString(parametros) : "Sin argumentos";

        long inicio = System.currentTimeMillis();
        System.out.println("Iniciando el metodo: " + nombreMetodo);
        System.out.println("Argumentos: " + argumentosString);
        System.out.println("Hilo: " + nombreHilo);

        try {
            return context.proceed();
        } finally {
            long fin = System.currentTimeMillis();
            System.out.println("Tiempo de ejecución de: " + (fin - inicio) + "ms");

            Auditoria auditoria = new Auditoria();
            auditoria.setMetodo(nombreClase + " del metodo " + nombreMetodo);
            auditoria.setArgumentos(argumentosString);
            auditoria.setTiempoEjecucion((fin - inicio));
            auditoria.setFecha(LocalDateTime.now());

            this.auditoriaService.insertarAuditoria(auditoria);
        }
    }
}
