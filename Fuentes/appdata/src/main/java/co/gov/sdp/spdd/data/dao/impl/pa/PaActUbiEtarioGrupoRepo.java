package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.spdd.data.model.pa.PaActUbiEtario;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiEtaGrupoSeg;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiEtarioSeg;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaActUbiEtarioGrupoServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaActUbiEtarioGrupoRepo;
import co.gov.sdp.spdd.data.model.pa.PaActUbiEtarioGrupo;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad PaActUbiEtarioGrupo
 * 
 * @author Nicolas Zuluaga
 * @version 1.0 27/08/2020
 */
@Service
public class PaActUbiEtarioGrupoRepo extends OperacionesBasicasFacade<PaActUbiEtarioGrupo, Long>
		implements IPaActUbiEtarioGrupoServiceRepo, Serializable {

	@Autowired
	IPaActUbiEtarioGrupoRepo paActUbiEtarioGrupoRepository;

	@Override
	public CrudRepository<PaActUbiEtarioGrupo, Long> getRepo() {
		return paActUbiEtarioGrupoRepository;
	}

	@Override
	public PaActUbiEtarioGrupo obtenerPaActUbiEtarioGrupoPorIdUbiEtarioYIdGrupoProy(Long idUbiEtario, Long idGrupoProy)
			throws SpddExceptions {
		return paActUbiEtarioGrupoRepository.obtenerPaActUbiEtarioGrupoPorIdUbiEtarioYIdGrupoProy(idUbiEtario, idGrupoProy);
	}

	@Override
	public List<PaActUbiEtarioGrupo> obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtario(Long idUbiEtario)
			throws SpddExceptions {
		return paActUbiEtarioGrupoRepository.obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtario(idUbiEtario);
	}

	@Override
	public List<PaActUbiEtaGrupoSeg> obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtarioSeguimiento(Long idUbiEtario) throws SpddExceptions {
		return paActUbiEtarioGrupoRepository.obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtarioSeguimiento(idUbiEtario);
	}

	@Override
	public List<PaActUbiEtarioGrupo> obetenerTodosPorIdActividad(Long idPaActividad) {
		
		return paActUbiEtarioGrupoRepository.obtenerTodosPaActUbiEtarioGrupoPorIdPaActividad(idPaActividad);
	}

	@Override
	public List<PaActUbiEtario> consultarUbiEtariosPorBpIdPoblacion(Long idPoblacion) {
		return paActUbiEtarioGrupoRepository.consultarUbiEtariosPorBpIdPoblacion(idPoblacion);
	}

	@Override
	public List<PaActUbiEtarioGrupo> consultarTodosUbiEtarioGrupoPorBpIdEtnico(Long idEtnico, Long idProyInversion, Long idLsPoblacion) {
		return paActUbiEtarioGrupoRepository.consultarTodosUbiEtarioGrupoPorBpIdEtnico(idEtnico, idProyInversion, idLsPoblacion);
	}

	@Override
	public List<PaActUbiEtario> obtenerGrupoEtarioPorIdUbicacionYIdPaActividad(Long idPaUbicacion, Long idPaActividad) {
		return paActUbiEtarioGrupoRepository.obtenerGrupoEtarioPorIdUbicacionYIdPaActividad(idPaUbicacion, idPaActividad);
	}

	@Override
	public List<PaActUbiEtarioSeg> obtenerGrupoEtarioSegPorIdUbicacionYIdPaActividad(Long idPaUbicacion, Long idPaActividad) {
		return paActUbiEtarioGrupoRepository.obtenerGrupoEtarioSegPorIdUbicacionYIdPaActividad(idPaUbicacion, idPaActividad);
	}
}
