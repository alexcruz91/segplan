package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.pa.PaPOAIVUbicacion;
import co.gov.sdp.spdd.data.model.pa.historicas.PaPOAIVActividadHis;
import co.gov.sdp.spdd.data.model.pa.historicas.PaPOAIVUbicacionHis;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaPOAIVActividadServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaPOAIVActividadRepo;
import co.gov.sdp.spdd.data.model.pa.PaPOAIVActividad;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad  PaPOAIVActividad
 *
 * @author Nicolas Zuluaga
 * @version 1.0 27/11/2020
 */
@Service
public class PaPOAIVActividadRepo extends OperacionesBasicasFacade<PaPOAIVActividad, Long>
		implements IPaPOAIVActividadServiceRepo, Serializable {

	@Autowired
	IPaPOAIVActividadRepo paPOAIVActividadRepo;

	@Override
	public CrudRepository<PaPOAIVActividad, Long> getRepo() {
		return paPOAIVActividadRepo;
	}

	@Override
	public List<PaPOAIVActividad> obtenerTodosPaPOAIVActividadPorIdPOAIProyecto(Long idPOAIProyecto)
			throws SpddExceptions {
		return paPOAIVActividadRepo.obtenerTodosPaPOAIVActividadPorIdPOAIProyecto(idPOAIProyecto);
	}

	@Override
	public List<PaPOAIVActividad> obtenerTodosPaPOAIVActividadPorIdProyInversionYAnio(Long idProyInversion, Long vigencia, Long idPlanAperturaPOAI) throws SpddExceptions {
		return paPOAIVActividadRepo.obtenerTodosPaPOAIVActividadPorIdProyInversionYAnio(idProyInversion, vigencia, idPlanAperturaPOAI);
	}

	@Override
	public List<PaPOAIVUbicacion> obtenerTodosPaPOAIVUbicacionPorIdPaActividadYAnio(Long idProyInversion, Long idPaActividad, Long vigencia, Long idPlanAperturaPOAI) throws SpddExceptions {
		return paPOAIVActividadRepo.obtenerTodosPaPOAIVUbicacionPorIdPaActividadYAnio(idProyInversion, idPaActividad, vigencia, idPlanAperturaPOAI);
	}

	@Override
	public List<PaPOAIVActividadHis> obtenerTodosPaPOAIVActividadPorIdProyInversionYAnioHis(Long idProyInversion, Long vigencia, Long idPlanAperturaAnterior) throws SpddExceptions {
		return paPOAIVActividadRepo.obtenerTodosPaPOAIVActividadPorIdProyInversionYAnioHis(idProyInversion, vigencia, idPlanAperturaAnterior);
	}

	@Override
	public List<PaPOAIVUbicacionHis> obtenerTodosPaPOAIVUbicacionPorIdPaActividadYAnioHis(Long idPaActividad, Long vigencia, Long idPlanAperturaAnterior) {
		return paPOAIVActividadRepo.obtenerTodosPaPOAIVUbicacionPorIdPaActividadYAnioHis(idPaActividad, vigencia, idPlanAperturaAnterior);
	}

	@Override
	public List<PaPOAIVActividadHis> obtenerTodosPorIdPOAIVProyectoYPlanAperturaHis(Long idPaPOAIVProy, Long idPlanAperturaAnterior) throws SpddExceptions {
		return paPOAIVActividadRepo.obtenerTodosPorIdPOAIVProyectoYPlanAperturaHis(idPaPOAIVProy, idPlanAperturaAnterior);
	}

	@Override
	public List<PaPOAIVActividad> obtenerTodosPaPOAIVActividadValidadoPorIdPaActividad(Long idPaActividad) throws SpddExceptions {
		return paPOAIVActividadRepo.obtenerTodosPaPOAIVActividadValidadoPorIdPaActividad(idPaActividad, NHSPDDConstantes.PLAN_APERTURA_POAI_VALIDADO);
	}

	@Override
	public void eliminarPaPOAIVActividadPorIdPaActividad(Long idPaActividad) throws SpddExceptions {
		paPOAIVActividadRepo.eliminarPaPOAIVActividadPorIdPaActividad(idPaActividad);
	}

	@Override
	public void eliminarPaPOAIVActividadPorIdPaActividadHis(Long idPaActividad) throws SpddExceptions {
		paPOAIVActividadRepo.eliminarPaPOAIVActividadPorIdPaActividadHis(idPaActividad);
	}
}
