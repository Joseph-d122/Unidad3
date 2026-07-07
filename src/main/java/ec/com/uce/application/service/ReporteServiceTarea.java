package ec.com.uce.application.service;

import ec.com.uce.domain.model.Reporte;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

@Dependent
public class ReporteServiceTarea implements Runnable {

    @Inject
    private ReporteService reporteService;

    private Reporte reporte;

    /* public ReporteServiceTarea(Reporte reporte) {
        //this.reporteService = reporteService;
        this.reporte = reporte;
    } */
  

    @Override
    public void run() {
        System.out.println("Nombre del hilo ReporteServiceTarea: "+Thread.currentThread().getName());
        this.reporteService.guardarReporte(this.reporte);
        System.out.println("Termino el hilo");
    }

    public Reporte getReporte() {
        return reporte;
    }

    public void setReporte(Reporte reporte) {
        this.reporte = reporte;
    }
 //NoSuchMethodError es cuando se llama a un metodo que no existe
}
