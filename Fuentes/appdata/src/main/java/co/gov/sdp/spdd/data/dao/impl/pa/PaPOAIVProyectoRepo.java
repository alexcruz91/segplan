package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;

import co.gov.sdp.spdd.data.model.pa.historicas.PaPOAIVProyectoHis;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaPOAIVProyectoServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaPOAIVProyectoRepo;
import co.gov.sdp.spdd.data.model.pa.PaPOAIVProyecto;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad  PaPOAIVProyecto
 *
 * @author Nicolas Zuluaga
 * @version 1.0 27/11/2020
 */
@Service
public class PaPOAIVProyectoRepo extends OperacionesBasicasFacade<PaPOAIVProyecto, Long>
		implements IPaPOAIVProyectoServiceRepo, Serializable {

	@Autowired
	IPaPOAIVProyectoRepo paPOAIVProyectoRepo;

	@Override
	public CrudRepository<PaPOAIVProyecto, Long> getRepo() {
		return paPOAIVProyectoRepo;
	}

	@Override
	public List<PaPOAIVProyecto> obtenerTodosPaPOAIVProyectoPorIdPOAIProyecto(Long idPOAIProyecto)
			throws SpddExceptions {
		return paPOAIVProyectoRepo.obtenerTodosPaPOAIVProyectoPorIdPOAIProyecto(idPOAIProyecto);
	};

	@Override
	public List<PaPOAIVProyectoHis> obtenerTodosPorIdProyInversionYPlanAperturaHis(Long idProyInversion, Long idPlanAperturaAnterior, Long vigencia) throws SpddExceptions {
		return paPOAIVProyectoRepo.obtenerTodosPorIdProyInversionYPlanAperturaHis(idProyInversion, idPlanAperturaAnterior, vigencia);
	}

	@Override
	public List<PaPOAIVProyectoHis> obtenerTodosPaPOAIVProyectoHisPorIdPlanAperturaAnterior(Long idPlanAperturaAnterior, Long vigencia) throws SpddExceptions {
		return paPOAIVProyectoRepo.obtenerTodosPaPOAIVProyectoHisPorIdPlanAperturaAnterior(idPlanAperturaAnterior, vigencia);
	}

    @Override
    public List<Long> obtenerProyectosVaPoaiPorAnioYPlanDesarrolloYEntidad(Long anio, Long idPlanDesarrollo, List<String> codigosEntidad) {
        return paPOAIVProyectoRepo.obtenerProyectosVaPoaiPorAnioYPlanDesarrolloYEntidad(anio, idPlanDesarrollo, codigosEntidad);
    }

	@Override
	public List<Long> obtenerProyectosVaPoaiPorAnioYProyecto(Long anio, List<Long> proyectos) {
		return paPOAIVProyectoRepo.obtenerProyectosVaPoaiPorAnioYProyecto(anio, proyectos);
	}

	@Override
	public List<PaPOAIVProyecto> obtenerTodosPaPOAIVProyectoPorIdApertura(Long idPlanApertura) {
		return paPOAIVProyectoRepo.obtenerTodosPaPOAIVProyectoPorIdApertura(idPlanApertura);
	}
}
