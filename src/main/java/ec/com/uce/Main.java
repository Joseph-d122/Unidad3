package ec.com.uce;

import java.util.ArrayList;
import java.util.List;

import ec.com.uce.application.service.ProductoService;
import ec.com.uce.domain.model.Producto;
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
        private ProductoService productoService;

        @Override
        public int run(String... args) throws Exception {
            
            List<Producto> listaProductos = new ArrayList<>();
            System.out.println("Generando 500 registros de Producto...");

            for(int i = 1; i <= 500; i++) {
                Producto p = new Producto();
                p.setNombre("Producto " + i);
                p.setPrecio(10.50 + (i * 0.5));
                p.setCategoria(i % 2 == 0 ? "Electrónica" : "Hogar"); 
                p.setStock(100 + i);
                
                listaProductos.add(p);
            }

            this.productoService.guardarLoteProductos(listaProductos);
            System.out.println("¡Inserción completada!");

            return 0;
        }
    }
}