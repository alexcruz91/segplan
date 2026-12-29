package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaActividadAsociadaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaActividadAsociadaRepo;
import co.gov.sdp.spdd.data.model.pa.PaActividadAsociada;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaActividadAsociada
 * 
 * @author eleal@sumset.com
 * @version 1.0 17/06/2020
 */
@Service
public class PaActividadAsociadaRepo extends OperacionesBasicasFacade<PaActividadAsociada, Long>
		implements IPaActividadAsociadaServiceRepo, Serializable {

	@Autowired
	IPaActividadAsociadaRepo paActividadAsociadaRepository;

	@Override
	public CrudRepository<PaActividadAsociada, Long> getRepo() {
		return paActividadAsociadaRepository;
	}

	@Override
	public PaActividadAsociada obtenerPorIdActividad(Long idActividad) {
		return paActividadAsociadaRepository.obtenerPorIdActividad(idActividad);
	}

	@Override
	public List<PaActividadAsociada> obtenerTodosPorIdProyInversion(Long idProyInversion) {
		return paActividadAsociadaRepository.obtenerTodosPorIdProyInversion(idProyInversion);
	}

	@Override
	public PaActividadAsociada obtenerActividadAsociadaPorId(Long idActividad) {
		return paActividadAsociadaRepository.obtenerActividadAsociadaPorId(idActividad);
	}

	@Override
	public PaActividadAsociada obtenerPorIdActividadFiltro(Long idActividad, String descripcion) {
		return paActividadAsociadaRepository.obtenerPorIdActividadFiltro(idActividad, descripcion);
	}

	@Override
	public PaActividadAsociada obtenerPorIdActividadFiltroUbicacionInversion(Long idActividad, String descripcion) {
		return paActividadAsociadaRepository.obtenerPorIdActividadFiltroUbicacionInversion(idActividad, descripcion);
	}

	@Override
	public List<PaActividadAsociada> obtenerActividadAsociadaPorIdActividadYPorIdProyInd(
			Long idActividad, Long idMetaProdInd) {
	
		return paActividadAsociadaRepository.obtenerActividadAsociadaPorIdActividadYPorIdProyInd(idActividad, idMetaProdInd);
	}

	@Override
	public void actualizarEstadoActividadAsociada(
			Long idEstado, Long idPaActividad) {
		 paActividadAsociadaRepository.actualizarEstadoActividadAsociada( idEstado,idPaActividad);
	}

	@Override
	public PaActividadAsociada obtenerProgramadaPorIdActividad(Long idActividad, Long anioVigente) {
		return paActividadAsociadaRepository.obtenerProgramadaPorIdActividad(idActividad, anioVigente, NHSPDDConstantes.REGLA_LS_PA_ACTIVIDAD_ESTADO_EJECUCION);
	}

	@Override
	public PaActividadAsociada obtenerPorIdActividadFiltroUbicacionInversionProgramada(Long idActividad, String descripcion, Long anioVigente) {
		return paActividadAsociadaRepository.obtenerPorIdActividadFiltroUbicacionInversionProgramada(idActividad, descripcion, anioVigente, NHSPDDConstantes.REGLA_LS_PA_ACTIVIDAD_ESTADO_EJECUCION);
	}

	@Override
	public PaActividadAsociada obtenerPorIdActividadFiltroUbicacionInversionProgramadaPoblacion(Long idActividad, String descripcion, Long anioVigente) {
		return paActividadAsociadaRepository.obtenerPorIdActividadFiltroUbicacionInversionProgramadaPoblacion(idActividad, descripcion, NHSPDDConstantes.REGLA_LS_PA_ACTIVIDAD_ESTADO_EJECUCION);
	}

	@Override
	public List<PaActividadAsociada> obtenerActividadAsociadaPorIdsProyInd(List<Long> idsProyInvInd) {
		return paActividadAsociadaRepository.obtenerActividadAsociadaPorIdsProyInd(idsProyInvInd);
	}

	@Override
	public List<PaActividadAsociada> consultarPaActividadAsociadaPorIdProyInversion(Long idProyInversion) {
		return paActividadAsociadaRepository.consultarPaActividadAsociadaPorIdProyInversion(idProyInversion);
	}
}
