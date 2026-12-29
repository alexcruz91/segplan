package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IPaActUbiDesagregacHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaActUbiDesagregacHisRepo;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiDesagregacHis;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implementacion del servicio que permite la inyeccion del reporsitorio Act Ubi Desagregac His
 *
 * @author eleal@sumset.com
 * @version 1.0 15/01/2021
 */
@Service
public class PaActUbiDesagregacHisRepo extends OperacionesBasicasFacade<PaActUbiDesagregacHis, Long>
		implements IPaActUbiDesagregacHisServiceRepo, Serializable {

	@Autowired
	IPaActUbiDesagregacHisRepo iPaActUbiDesagregacHisRepo;

	@Override
	public CrudRepository<PaActUbiDesagregacHis, Long> getRepo() {

		return iPaActUbiDesagregacHisRepo;
	}

	@Override
	public List<PaActUbiDesagregacHis> obtenerTodosPaActUbiDesagregacHisPorIdPaUbicacion(Long idPaUbicacion)
			throws SpddExceptions {

		return iPaActUbiDesagregacHisRepo.obtenerTodosPaActUbiDesagregacHisPorIdPaUbicacion(idPaUbicacion);
	}

	@Override
	public List<PaActUbiDesagregacHis> obtenerTodosPaActUbiDesagregacHisPorIdPaUbicacionYVigencia(Long idPaUbicacion,
			Long vigencia) throws SpddExceptions {

		return iPaActUbiDesagregacHisRepo.obtenerTodosPaActUbiDesagregacHisPorIdPaUbicacionYVigencia(idPaUbicacion,
				vigencia);
	}

	@Override
	public List<PaActUbiDesagregacHis> obtenerTodosPaActUbiDesagregacionPorIdDesagregaHis(Long idDesagrega, Long idPlanAperturaAnterior) throws SpddExceptions {
		return iPaActUbiDesagregacHisRepo.obtenerTodosPaActUbiDesagregacionPorIdDesagregaHis(idDesagrega,
				idPlanAperturaAnterior);
	}

	@Override
	public BigDecimal consultarSumatoriaDeMagnitudSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionHis(Long vigOrigen, Long vigencia, Long idPaUbicacion, Long idPlanValidacionAnterior) throws SpddExceptions {
		return iPaActUbiDesagregacHisRepo.consultarSumatoriaDeMagnitudSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionHis(vigOrigen, vigencia, idPaUbicacion , idPlanValidacionAnterior);
	}

	@Override
	public BigDecimal consultarRecursosSeguimientoPorIdPaUbicacionYVigenciaOrigenYVigenciaHis(Long vigOrigen, Long vigencia, Long idPaUbicacion, Long idPlanValidacionAnterior) throws SpddExceptions {
		return iPaActUbiDesagregacHisRepo.consultarRecursosSeguimientoPorIdPaUbicacionYVigenciaOrigenYVigenciaHis(vigOrigen, vigencia, idPaUbicacion , idPlanValidacionAnterior);
	}

	@Override
	public BigDecimal consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionConsolidadoHis(Long vigOrigen, Long vigencia, List<Long> idsUbicacionesSeguimiento, Long idPlanValidacionAnterior) throws SpddExceptions {
		return iPaActUbiDesagregacHisRepo.consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionConsolidadoHis(vigencia, idsUbicacionesSeguimiento , idPlanValidacionAnterior);
	}

	@Override
	public List<PaActUbiDesagregacHis> obtenerTodosPaActUbiDesagregacionPorIdProyInversionYVigenciaHis(Long idProyInversion, Long vigencia, Long idPlanAperturaAnterior) {
		return iPaActUbiDesagregacHisRepo.obtenerTodosPaActUbiDesagregacionPorIdProyInversionYVigenciaHis(idProyInversion, vigencia, idPlanAperturaAnterior);
	}

	@Override
	public List<PaActUbiDesagregacHis> obtenerTodosPaActUbiDesagregacionPorIdPaActividadHis(Long idPaActividad, Long idPlanAperturaAnterior) {
		return iPaActUbiDesagregacHisRepo.obtenerTodosPaActUbiDesagregacionPorIdPaActividadHis(idPaActividad, idPlanAperturaAnterior);
	}
}
