package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.application.service.interceptors.MedirTiempo;
import ec.com.uce.domain.model.Producto;
import ec.com.uce.infraestructure.repository.ProductoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class ProductoService {

    @Inject
    private ProductoRepositoryImpl productoRepository;

    @MedirTiempo
    public void guardarLoteProductos(List<Producto> productos) {
        this.productoRepository.persist(productos);
    }
}
