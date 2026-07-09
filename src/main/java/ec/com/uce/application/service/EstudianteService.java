package ec.com.uce.application.service;

import ec.com.uce.application.service.interceptors.Archivo;
import ec.com.uce.application.service.interceptors.Auditar;
import ec.com.uce.domain.model.Estudiante;
import ec.com.uce.infraestructure.repository.EstudianteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
@Auditar
public class EstudianteService {

    @Inject
    private EstudianteRepositoryImpl estudianteRepository;
    
    @Archivo
    public void crear(Estudiante estudiante) {
        this.estudianteRepository.persist(estudiante);
    }

    @Archivo
    public void actualizar(Estudiante estudiante) {
        this.estudianteRepository.getEntityManager().merge(estudiante);
       
    }

    @Archivo
    public void eliminar(Integer id) {
        this.estudianteRepository.deleteById(id);
    }
}
