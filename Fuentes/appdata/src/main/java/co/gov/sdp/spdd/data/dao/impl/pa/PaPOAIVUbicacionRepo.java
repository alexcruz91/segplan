package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaPOAIVUbicacionServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaPOAIVUbicacionRepo;
import co.gov.sdp.spdd.data.model.pa.PaPOAIVUbicacion;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad  PaPOAIVUbicacion
 *
 * @author Nicolas Zuluaga
 * @version 1.0 27/11/2020
 */
@Service
public class PaPOAIVUbicacionRepo extends OperacionesBasicasFacade<PaPOAIVUbicacion, Long>
		implements IPaPOAIVUbicacionServiceRepo, Serializable {

	@Autowired
	IPaPOAIVUbicacionRepo paPOAIVUbicacionRepo;

	@Override
	public CrudRepository<PaPOAIVUbicacion, Long> getRepo() {
		return paPOAIVUbicacionRepo;
	}

	@Override
	public List<PaPOAIVUbicacion> obtenerTodosPaPOAIVUbicacionPorIdPOAIProyecto(Long idPOAIProyecto)
			throws SpddExceptions {
		return paPOAIVUbicacionRepo.obtenerTodosPaPOAIVUbicacionPorIdPOAIProyecto(idPOAIProyecto);
	}

	@Override
	public void eliminarPaPOAIVUbicacionPorIdPaActividad(Long idPaActividad) throws SpddExceptions {
		paPOAIVUbicacionRepo.eliminarPaPOAIVUbicacionPorIdPaActividad(idPaActividad);
	}

	@Override
	public void eliminarPaPOAIVUbicacionPorIdPaActividadHis(Long idPaActividad) throws SpddExceptions {
		paPOAIVUbicacionRepo.eliminarPaPOAIVUbicacionPorIdPaActividadHis(idPaActividad);
	}

	@Override
	public void eliminarPaPOAIVUbicacionSinRecursosSinValidadoPorUbicacion(Long idPaUbicacion) throws SpddExceptions {
		paPOAIVUbicacionRepo.eliminarPaPOAIVUbicacionSinRecursosSinValidadoPorUbicacion(
				idPaUbicacion, NHSPDDConstantes.PLAN_APERTURA_POAI_VALIDADO, new BigDecimal(0));
	}

	@Override
	public void eliminarPaPOAIVUbicacionSinRecursosSinValidadoPorUbicacionHis(Long idPaUbicacion) throws SpddExceptions {
		paPOAIVUbicacionRepo.eliminarPaPOAIVUbicacionSinRecursosSinValidadoPorUbicacionHis(
				idPaUbicacion, new BigDecimal(0));
	}

	@Override
	public List<PaPOAIVUbicacion> obtenerPoaiVUbicacionValidadoPorIdPaUbicacionYVigencia(Long idPaUbicacion, Long vigencia, Long planificacionActual) throws SpddExceptions {
		return paPOAIVUbicacionRepo.obtenerPoaiVUbicacionValidadoPorIdPaUbicacionYVigencia(
				idPaUbicacion, vigencia, NHSPDDConstantes.PLAN_APERTURA_POAI_VALIDADO, planificacionActual);
	}
}
