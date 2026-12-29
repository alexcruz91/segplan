package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaActUbicacionServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaActUbicacionRepo;
import co.gov.sdp.spdd.data.model.pa.PaActUbicacion;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaActUbicacion
 * 
 * @author Nicolas Palacios Rios
 * @version 1.0 13/08/2020
 */
@Service
public class PaActUbicacionRepo extends OperacionesBasicasFacade<PaActUbicacion, Long>
		implements IPaActUbicacionServiceRepo, Serializable {

	@Autowired
	IPaActUbicacionRepo paActUbicacionRepository;

	@Override
	public CrudRepository<PaActUbicacion, Long> getRepo() {
		return paActUbicacionRepository;
	}

	@Override
	public List<PaActUbicacion> obtenerUbicacionAsocidaPorActividad(Long idPaActividad) throws SpddExceptions {
		return paActUbicacionRepository.obtenerUbicacionAsocidaPorActividad(idPaActividad);
	}

	@Override
	public List<PaActUbicacion> obtenerTodosPorIdPaActividad(Long idPaActividad) throws SpddExceptions {
		return paActUbicacionRepository.obtenertodosPorIdPaActividad(idPaActividad);
	}

	@Override
	public void guardarListaPaActUbicacion(List<PaActUbicacion> lista) {
		paActUbicacionRepository.saveAll(lista);
	}

	@Override
	public List<PaActUbicacion> obtenerPorIdActividadyDireccion(Long idPaActividad, String direccion) {
		return paActUbicacionRepository.obtenerPorIdActividadyDireccion(idPaActividad, direccion);
	}

	@Override
	public List<PaActUbicacion> obtenerPaActUnicacionPorIdActividadYDenominacionYDireccion(Long idPaActividad, String direccion) {
		return paActUbicacionRepository.obtenerPaActUnicacionPorIdActividadYDenominacionYDireccion(idPaActividad, direccion);
	}

	@Override
	public List<PaActUbicacion> obtenerTodosProgramadasPorIdPaActividadYAnioVigente(Long idPaActividad, Long anioVigente) {
		return paActUbicacionRepository.obtenerTodosProgramadasPorIdPaActividadYAnioVigente(idPaActividad, anioVigente);
	}

	@Override
	public List<PaActUbicacion> obtenerPorIdActividadyDireccionProgramadaAnioVigente(Long idPaActividad, String direccion, Long anioVigente) {
		return paActUbicacionRepository.obtenerPorIdActividadyDireccionProgramadaAnioVigente(idPaActividad, direccion, anioVigente);
	}

	@Override
	public List<PaActUbicacion> consultarTodosPaActUbicacionProgramadaPorIdPaActividadNotInProgramadaMagnitud(Long idPaActividad, List<Long> idsUbicacionesDescartadas) {
		return paActUbicacionRepository.consultarTodosPaActUbicacionProgramadaPorIdPaActividadNotInProgramadaMagnitud(idPaActividad, idsUbicacionesDescartadas);
	}

	@Override
	public List<PaActUbicacion> consultarTodosPaActUbicacionProgramadaPorIdPaActividadYDireccionYNotInProgramadaMagnitud(Long idPaActividad, String direccion, List<Long> idsUbicacionesDescartadas) {
		return paActUbicacionRepository.consultarTodosPaActUbicacionProgramadaPorIdPaActividadYDireccionYNotInProgramadaMagnitud(idPaActividad, direccion, idsUbicacionesDescartadas);
	}

	@Override
	public List<PaActUbicacion> obtenerPorDenominacionYPorIdActividad(String denominacion, Long idPaActividad) {
		
		return paActUbicacionRepository.obtenerPorDenominacionYPorIdActividad(denominacion, idPaActividad);
	}

	@Override
	public List<PaActUbicacion> consultarPaActUbicacionPorCodLimit(Long codLimit) {
		return paActUbicacionRepository.consultarPaActUbicacionPorCodLimit(codLimit);
	}

	@Override
	public List<PaActUbicacion> consultarTodosPaActUbicacionPorCodigoEntidad(String codigoEntidad, Long idPlanDesarrollo) {
		return paActUbicacionRepository.consultarTodosPaActUbicacionPorCodigoEntidad(codigoEntidad, idPlanDesarrollo);
	}

	@Override
	public List<PaActUbicacion> consultarUbicacionAsociadaALimiteProyecto(Long codLimit, Long idProyInversion) {
		return paActUbicacionRepository.consultarUbicacionAsociadaALimiteProyecto(codLimit, idProyInversion);
	}
}
