package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IPaActUbiEtariGrpoHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaActUbiEtariGrpoHisRepo;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiEtariGrpoHis;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiEtarioHis;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiEtaGrupoSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad Pa Act Ubi Etari Grpo His
 * 
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
@Service
public class PaActUbiEtariGrpoHisRepo extends OperacionesBasicasFacade<PaActUbiEtariGrpoHis, Long>
		implements IPaActUbiEtariGrpoHisServiceRepo, Serializable {

	@Autowired
	IPaActUbiEtariGrpoHisRepo paActUbiEtarioGrupoRepository;

	@Override
	public CrudRepository<PaActUbiEtariGrpoHis, Long> getRepo() {
		return paActUbiEtarioGrupoRepository;
	}

	@Override
	public PaActUbiEtariGrpoHis obtenerPaActUbiEtarioGrupoPorIdUbiEtarioYIdGrupoProyHis(Long idUbiEtario, Long idGrupoProy)
			throws SpddExceptions {
		return paActUbiEtarioGrupoRepository.obtenerPaActUbiEtarioGrupoPorIdUbiEtarioYIdGrupoProyHis(idUbiEtario, idGrupoProy);
	}

	@Override
	public List<PaActUbiEtariGrpoHis> obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtarioHis(Long idUbiEtario, Long idPlanAperturaAnterior)
			throws SpddExceptions {
		return paActUbiEtarioGrupoRepository.obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtarioHis(idUbiEtario, idPlanAperturaAnterior);
	}

	@Override
	public List<PaActUbiEtaGrupoSeg> obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtarioSeguimientoHis(Long idUbiEtario) throws SpddExceptions {
		return paActUbiEtarioGrupoRepository.obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtarioSeguimientoHis(idUbiEtario);
	}

	@Override
	public List<PaActUbiEtariGrpoHis> obetenerTodosPorIdActividadHis(Long idPaActividad) {
		
		return paActUbiEtarioGrupoRepository.obtenerTodosPaActUbiEtarioGrupoPorIdPaActividadHis(idPaActividad);
	}

	@Override
	public List<PaActUbiEtarioHis> consultarUbiEtariosPorBpIdPoblacionHis(Long idPoblacion) {
		return paActUbiEtarioGrupoRepository.consultarUbiEtariosPorBpIdPoblacionHis(idPoblacion);
	}

	@Override
	public List<PaActUbiEtariGrpoHis> consultarTodosUbiEtarioGrupoPorBpIdEtnicoHis(Long idEtnico) {
		return paActUbiEtarioGrupoRepository.consultarTodosUbiEtarioGrupoPorBpIdEtnicoHis(idEtnico);
	}

	@Override
	public List<PaActUbiEtarioHis> obtenerGrupoEtarioPorIdUbicacionYIdPaActividadHis(Long idPaUbicacion, Long idPaActividad, Long idPlanAperturaAnterior) {
		return paActUbiEtarioGrupoRepository.obtenerGrupoEtarioPorIdUbicacionYIdPaActividadHis(idPaUbicacion, idPaActividad, idPlanAperturaAnterior);
	}

	@Override
	public List<PaActUbiEtarioHis> obtenerGrupoEtarioSegPorIdUbicacionYIdPaActividadHis(Long idPaUbicacion, Long idPaActividad, Long idPlanValidacionAnterior, Long idProyInv) {
		return paActUbiEtarioGrupoRepository.obtenerGrupoEtarioSegPorIdUbicacionYIdPaActividadHis(idPaUbicacion, idPaActividad, idPlanValidacionAnterior, idProyInv);
	}
}
