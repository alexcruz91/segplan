package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaActUbiSegMagVigServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaActUbiSegMagVigRepo;
import co.gov.sdp.spdd.data.model.pa.PaActUbiSegMagVig;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaActUbiSegMagVig
 *
 * @author Nicolas Zuluaga
 * @version 1.0 04/02/2021
 */
@Service
public class PaActUbiSegMagVigRepo extends OperacionesBasicasFacade<PaActUbiSegMagVig, Long> implements IPaActUbiSegMagVigServiceRepo,Serializable {

	@Autowired
	IPaActUbiSegMagVigRepo paActUbiSegMagVigRepository;
	
	@Override
	public CrudRepository<PaActUbiSegMagVig, Long> getRepo() {
		return paActUbiSegMagVigRepository;
	}

	@Override
	public List<PaActUbiSegMagVig> obtenerTodosPorIdUbiSeg(Long idUbiSeg) {
		return paActUbiSegMagVigRepository.obtenerTodosPorIdUbiSeg(idUbiSeg);
	}

	@Override
	public PaActUbiSegMagVig obtenerPorIdUbiSegYVigencia(Long idUbiSeg, Long vigencia) {
		return paActUbiSegMagVigRepository.obtenerPorIdUbiSegYVigencia(idUbiSeg, vigencia);
	}

	@Override
	public List<PaActUbiSegMagVig> obtenerTodosPorIdPaUbicacionYAnioFinanciacion(Long idPaUbicacion, Long yearFinanciacion) {
		return paActUbiSegMagVigRepository.obtenerTodosPorIdPaUbicacionYAnioFinanciacion(idPaUbicacion, yearFinanciacion);
	}

	@Override
	public List<String> obtenerConsolidadoDeMagnitudContratadaYMagnitudEntregadaPorYearFinanciacionYIdPaActividadYVigencia(
			Long yearFinanciacion, Long idPaActividad, Long vigencia) {
		return paActUbiSegMagVigRepository.obtenerConsolidadoDeMagnitudContratadaYMagnitudEntregadaPorYearFinanciacionYIdPaActividadYVigencia(yearFinanciacion, idPaActividad, vigencia);
	}

	@Override
	public BigDecimal obtenerConsolidadoDeRecursosEjecutadosPorYearFinanciacionYIdPaActividadYVigencia(
			Long yearFinanciacion, Long idPaActividad, Long vigencia) {
		return paActUbiSegMagVigRepository.obtenerConsolidadoDeRecursosEjecutadosPorYearFinanciacionYIdPaActividadYVigencia(yearFinanciacion, idPaActividad, vigencia);
	}

	@Override
	public BigDecimal obtenerConsolidadoDeGirosPorYearFinanciacionYIdPaActividadYVigencia(Long yearFinanciacion,
			Long idPaActividad, Long vigencia) {
		return paActUbiSegMagVigRepository.obtenerConsolidadoDeGirosPorYearFinanciacionYIdPaActividadYVigencia(yearFinanciacion, idPaActividad, vigencia);
	}

	@Override
	public BigDecimal obtenerConsolidadoDeRecursosEjecutadosPorYearFinanciacionYIdProyInversionYVigencia(
			Long yearFinanciacion, Long idProyInversion, Long vigencia) {
		List<String> llavesEstados = new ArrayList<>(Arrays.asList(NHSPDDConstantes.REGLA_LS_PA_ACTIVIDAD_ESTADO_EJECUCION,
				NHSPDDConstantes.REGLA_LS_INDICADOR_ESTADO_PA_ACT_FINALIZADO_CUMPLIMIENTO));
		return paActUbiSegMagVigRepository.obtenerConsolidadoDeRecursosEjecutadosPorYearFinanciacionYIdProyInversionYVigencia(
				yearFinanciacion, idProyInversion, vigencia, llavesEstados);
	}

	@Override
	public BigDecimal obtenerConsolidadoDeGirosPorYearFinanciacionYIdProyInversionYVigencia(Long yearFinanciacion,
			Long idProyInversion, Long vigencia) {
		List<String> llavesEstados = new ArrayList<>(Arrays.asList(NHSPDDConstantes.REGLA_LS_PA_ACTIVIDAD_ESTADO_EJECUCION,
				NHSPDDConstantes.REGLA_LS_INDICADOR_ESTADO_PA_ACT_FINALIZADO_CUMPLIMIENTO));
		return paActUbiSegMagVigRepository.obtenerConsolidadoDeGirosPorYearFinanciacionYIdProyInversionYVigencia(
				yearFinanciacion, idProyInversion, vigencia, llavesEstados);
	}

	@Override
	public List<PaActUbiSegMagVig> obtenerSeguimientoUbicacionMagnitugEntregada(Long idMetaPlan, Long vigencia) {
		return paActUbiSegMagVigRepository.obtenerSeguimientoUbicacionMagnitugEntregada(idMetaPlan, vigencia);
	}

	@Override
	public List<PaActUbiSegMagVig> obtenerTodosPorIdPaUbicacionYPlanificacion(Long idUbicacion, Long idPlanificacion) {
		return paActUbiSegMagVigRepository.obtenerTodosPorIdPaUbicacionYPlanificacion(idUbicacion, idPlanificacion);
	}

	@Override
	public BigDecimal obtenerUltimaMagnitudContratadaPorUbicacionYYearFinanciacionEnt(Long idPaUbicacion, Long yearFinanciacionAux, Long idUbiSeg) {
		Page<BigDecimal> page = paActUbiSegMagVigRepository.obtenerUltimaMagnitudContratadaPorUbicacionYYearFinanciacionEnt(
				idPaUbicacion, yearFinanciacionAux, idUbiSeg, PageRequest.of(0, 1));
		if(page.isEmpty()){
			return null;
		}else{
			return page.toList().get(0);
		}
	}

	@Override
	public BigDecimal obtenerUltimaMagnitudEntregadaPorUbicacionYYearFinanciacionEnt(Long idPaUbicacion, Long yearFinanciacionAux, Long idUbiSeg) {
		Page<BigDecimal> page = paActUbiSegMagVigRepository.obtenerUltimaMagnitudEntregadaPorUbicacionYYearFinanciacionEnt(
				idPaUbicacion, yearFinanciacionAux, idUbiSeg, PageRequest.of(0, 1));
		if(page.isEmpty()){
			return null;
		}else{
			return page.toList().get(0);
		}
	}

	@Override
	public BigDecimal obtenerUltimaMagnitudContratadaPorUbicacionYYearFinanciacionYVigenciaEnt(Long idPaUbicacion, Long yearFinanciacionAux, Long vigencia, Long idUbiSeg) {
		Page<BigDecimal> page = paActUbiSegMagVigRepository.obtenerUltimaMagnitudContratadaPorUbicacionYYearFinanciacionYVigenciaEnt(
				idPaUbicacion, vigencia, yearFinanciacionAux, idUbiSeg, PageRequest.of(0, 1));
		if(page.isEmpty()){
			return null;
		}else{
			return page.toList().get(0);
		}
	}

	@Override
	public BigDecimal obtenerUltimaMagnitudEntregadaPorUbicacionYYearFinanciacionYVigenciaEnt(Long idPaUbicacion, Long yearFinanciacionAux, Long vigencia, Long idUbiSeg) {
		Page<BigDecimal> page = paActUbiSegMagVigRepository.obtenerUltimaMagnitudEntregadaPorUbicacionYYearFinanciacionYVigenciaEnt(
				idPaUbicacion, vigencia, yearFinanciacionAux, idUbiSeg, PageRequest.of(0, 1));
		if(page.isEmpty()){
			return null;
		}else{
			return page.toList().get(0);
		}
	}

	@Override
	public BigDecimal obtenerUltimosRecursosEjecutadosPorUbicacionYYearFinanciacionYVigenciaEnt(Long idPaUbicacion, Long yearFinanciacionAux, Long vigencia, Long idUbiSeg) {
		Page<BigDecimal> page = paActUbiSegMagVigRepository.obtenerUltimosRecursosEjecutadosPorUbicacionYYearFinanciacionYVigenciaEnt(
				idPaUbicacion, vigencia, yearFinanciacionAux, idUbiSeg, PageRequest.of(0, 1));
		if(page.isEmpty()){
			return null;
		}else{
			return page.toList().get(0);
		}
	}

	@Override
	public BigDecimal obtenerUltimosGirosPorUbicacionYYearFinanciacionYVigenciaEnt(Long idPaUbicacion, Long yearFinanciacionAux, Long vigencia, Long idUbiSeg) {
		Page<BigDecimal> page = paActUbiSegMagVigRepository.obtenerUltimosGirosPorUbicacionYYearFinanciacionYVigenciaEnt(
				idPaUbicacion, vigencia, yearFinanciacionAux, idUbiSeg, PageRequest.of(0, 1));
		if(page.isEmpty()){
			return null;
		}else{
			return page.toList().get(0);
		}
	}
}
