package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.application.service.interceptors.Auditar;
import ec.com.uce.domain.model.Producto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class ProductoService {

    public void guardarProducto(Producto producto) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("Nombre del hilo Producto" + nombreHilo);
        System.out.println("ID:" +Thread.currentThread().threadId());
        
        producto.persist();
    }

    @Auditar
    public void guardarListaProductos(List<Producto> lista){
        for(Producto p : lista){
            this.guardarProducto(p);
        }
    }

    @Auditar
    public void guardarListaProductosParalelo(List<Producto> lista) {
        lista.parallelStream().forEach(producto -> {
            this.guardarProducto(producto);
        });
    }

    public Producto buscarProductoPorId(Integer id) {
        return Producto.findById(id);
    }
}