package ec.com.uce.application.service;

import ec.com.uce.application.service.interceptors.MedirTiempo;
import ec.com.uce.domain.model.Estudiante;
import ec.com.uce.infraestructure.repository.EstudianteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class EstudianteService {

    @Inject
    private EstudianteRepositoryImpl estudianteRepository;

    @MedirTiempo
    public void crear(Estudiante estudiante) {
        this.estudianteRepository.persist(estudiante);
    }

    @MedirTiempo
    public void actualizar(Estudiante estudiante) {
        this.estudianteRepository.getEntityManager().merge(estudiante); // En hibernate el merge actualiza 
        //si existe el ID actualiza o inserta si no hay ID
       
    }

    @MedirTiempo
    public void eliminar(Integer id) {
        this.estudianteRepository.deleteById(id);
    }
}
