package co.gov.sdp.spdd.data.dao.impl.pa;

import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaVersionProyectoServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.afs.IUbiDetalleDepartamenPgRepoI;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaVersionProyectoRepo;
import co.gov.sdp.spdd.data.model.pa.PaVersionProyecto;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad PaVersionProyectoDTO
 *
 * @author Jaider Pinto
 * @version 1.0 27/01/2023
 */
@Service
public class PaVersionProyectoServiceRepo extends OperacionesBasicasFacade<PaVersionProyecto, Long>
        implements IPaVersionProyectoServiceRepo, Serializable {

    private static final long serialVersionUID = 1L;

    @Autowired
    private IPaVersionProyectoRepo paVersionProyectoRepo;


    @Override
    public CrudRepository<PaVersionProyecto, Long> getRepo() {
        return paVersionProyectoRepo;
    }

    @Override
    public List<PaVersionProyecto> obtenerVersionesProyectoPorIdAperturaYProyectosInversion(Long idPlanApertura, List<Long> idsProyectosInversion) {
        return paVersionProyectoRepo.obtenerVersionesProyectoPorIdAperturaYProyectosInversion(idPlanApertura, idsProyectosInversion);
    }

    @Override
    public List<PaVersionProyecto> obtenerVersionesProyectoPorIdApertura(Long idPlanApertura) {
        return paVersionProyectoRepo.obtenerVersionesProyectoPorIdApertura(idPlanApertura);
    }

    @Override
    public List<PaVersionProyecto> obtenerVersionesProyectoPorIdValidacionYProyectosInversion(Long idPlanValidacion, List<Long> idsProyectosInversion) {
        return paVersionProyectoRepo.obtenerVersionesProyectoPorIdValidacionYProyectosInversion(idPlanValidacion, idsProyectosInversion);
    }

    @Override
    public List<PaVersionProyecto> obtenerVersionesProyectoPorIdValidacion(Long idPlanValidacion) {
        return paVersionProyectoRepo.obtenerVersionesProyectoPorIdValidacion(idPlanValidacion);
    }

    @Override
    public List<Long> obtenerProyectosHistoricosPorTipoPlanYProcesoYAnioYPlanDesarrollo(Long idLsTipoPlan, Long idLsProceso, Long anio, Long idPlanDesarrollo) {
        return paVersionProyectoRepo.obtenerProyectosHistoricosPorTipoPlanYProcesoYAnioYPlanDesarrollo(idLsTipoPlan, idLsProceso, anio, idPlanDesarrollo);
    }

    @Override
    public List<Long> obtenerProyectosHistoricosPorProcesoYAnioYPlanDesarrolloYEntidad(Long idLsProceso, Long anio, Long idPlanDesarrollo, List<String> codigosEntidad) {
        return paVersionProyectoRepo.obtenerProyectosHistoricosPorProcesoYAnioYPlanDesarrolloYEntidad(idLsProceso, anio, idPlanDesarrollo, codigosEntidad);
    }

    @Override
    public List<Long> obtenerProyectosHistoricosPorProcesoYAnioYProyecto(Long idLsProceso, Long anio, List<Long> proyectos) {
        return paVersionProyectoRepo.obtenerProyectosHistoricosPorProcesoYAnioYProyecto(idLsProceso, anio, proyectos);
    }

    @Override
    public List<Long> obtenerProyectosHistoricosSeguimientoTodasEntidadesPorPlanificacion(Long idPlanificacion) {
        return paVersionProyectoRepo.obtenerProyectosHistoricosSeguimientoTodasEntidadesPorPlanificacion(idPlanificacion);
    }

    @Override
    public List<Long> obtenerProyectosHistoricosSeguimientoPorPlanificacionYEntidad(Long idPlanificacion, List<String> codigosEntidad) {
        return paVersionProyectoRepo.obtenerProyectosHistoricosSeguimientoPorPlanificacionYEntidad(idPlanificacion, codigosEntidad);
    }

    @Override
    public List<Long> obtenerProyectosHistoricosSeguimientoPorPlanificacionYProyecto(Long idPlanificacion, List<Long> proyectos) {
        return paVersionProyectoRepo.obtenerProyectosHistoricosSeguimientoPorPlanificacionYProyecto(idPlanificacion, proyectos);
    }

    @Override
    public List<Long> obtenerProyectosHistoricosAperturaTodasEntidadesPorPlanificacion(Long idPlanificacion) {
        return paVersionProyectoRepo.obtenerProyectosHistoricosAperturaTodasEntidadesPorPlanificacion(idPlanificacion);
    }

    @Override
    public List<Long> obtenerProyectosHistoricosAperturaPorPlanificacionYEntidad(Long idPlanificacion, List<String> codigosEntidad) {
        return paVersionProyectoRepo.obtenerProyectosHistoricosAperturaPorPlanificacionYEntidad(idPlanificacion, codigosEntidad);
    }

    @Override
    public List<Long> obtenerProyectosHistoricosAperturaPorPlanificacionYProyecto(Long idPlanificacion, List<Long> proyectos) {
        return paVersionProyectoRepo.obtenerProyectosHistoricosAperturaPorPlanificacionYProyecto(idPlanificacion, proyectos);
    }
}
