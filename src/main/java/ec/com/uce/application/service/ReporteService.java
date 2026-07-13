package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.application.service.interceptors.Auditar;
import ec.com.uce.domain.model.Reporte;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class ReporteService {

    //@MedirTiempo
    public void guardarReporte(Reporte reporte){
        String nombreHilo= Thread.currentThread().getName();
        System.out.println("nombre del hilo Reporte" + nombreHilo);
        System.out.println("ID:" +Thread.currentThread().threadId());
        
        /* try{
            Thread.sleep(2000);
        }catch(Exception e){
       
        }
        reporte.persist(); */
    }

    @Auditar
    public void guardarListaReportes(List<Reporte> lista){
        for(Reporte p : lista){
            this.guardarReporte(p);
        }

    }

    public Reporte buscarReporteporId(Integer id){
        return Reporte.findById(id);
    }
}
