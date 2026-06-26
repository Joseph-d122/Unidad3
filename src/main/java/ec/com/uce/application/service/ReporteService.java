package ec.com.uce.application.service;

import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.ReporteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
@Transactional
public class ReporteService {

    @Inject
    ReporteRepositoryImpl reporteRepository;

    public List<Reporte> listarTodos() {
        return reporteRepository.listAll();
    }

    public Reporte buscarPorId(Long id) {
        return reporteRepository.findById(id);
    }

    public void guardar(Reporte reporte) {
        reporteRepository.persist(reporte);
    }

    public void actualizar(Long id, Reporte reporteActualizado) {
        Reporte reporteExistente = reporteRepository.findById(id);
        reporteExistente.setTitulo(reporteActualizado.getTitulo());
        reporteExistente.setDescripcion(reporteActualizado.getDescripcion());
        reporteExistente.setAutor(reporteActualizado.getAutor());
        reporteExistente.setEstado(reporteActualizado.getEstado());
        reporteExistente.setFechaGeneracion(reporteActualizado.getFechaGeneracion());

    }

    public void eliminar(Long id) {
        reporteRepository.deleteById(id);
    }
}
