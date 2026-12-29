package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiDesagAnuaSegDTO;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiDesagAnuaSeg;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiDesagregacSeg;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaActUbiDesagregacionServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaActUbiDesagregacionRepo;
import co.gov.sdp.spdd.data.model.pa.PaActUbiDesagregacion;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.Tuple;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaActUbiDesagregacion
 *
 * @author Nicolas Zuluaga
 * @version 1.0 13/08/2020
 */
@Service
public class PaActUbiDesagregacionRepo extends OperacionesBasicasFacade<PaActUbiDesagregacion, Long>
		implements IPaActUbiDesagregacionServiceRepo, Serializable {

	@Autowired
	IPaActUbiDesagregacionRepo paActUbiDesagregacionRepository;

	@PersistenceContext
	transient EntityManager em;

	@Override
	public CrudRepository<PaActUbiDesagregacion, Long> getRepo() {
		return paActUbiDesagregacionRepository;
	}

	@Override
	public BigDecimal consultarSumatoriaDeMagnitudPorVigenciaOrigenYVigenciaYIdMetaProdInd(Long vigOrigen,
			Long vigencia, Long idMetaProdInd) {
		return paActUbiDesagregacionRepository.consultarSumatoriaDeMagnitudPorVigenciaOrigenYVigenciaYIdMetaProdInd(
				vigencia, idMetaProdInd);
	}

	@Override
	public List<PaActUbiDesagregacion> obtenerTodosPaActUbiDesagregacionPorIdPaUbicacionYVigencia(Long idPaUbicacion,
			Long vigencia) throws SpddExceptions {

		return paActUbiDesagregacionRepository.obtenerTodosPaActUbiDesagregacionPorIdPaUbicacionYVigencia(idPaUbicacion,
				vigencia);
	}

	@Override
	public List<PaActUbiDesagregacion> obtenerTodosPaActUbiDesagregacionPorIdProyInversionYVigencia(
			Long idProyInversion, Long vigencia) throws SpddExceptions {

		return paActUbiDesagregacionRepository
				.obtenerTodosPaActUbiDesagregacionPorIdProyInversionYVigencia(idProyInversion, vigencia);
	}

	@Override
	public List<PaActUbiDesagregacion> obtenerTodosPaActUbiDesagregacionPorIdDesagrega(Long idDesagrega)
			throws SpddExceptions {

		return paActUbiDesagregacionRepository.obtenerTodosPaActUbiDesagregacionPorIdDesagrega(idDesagrega);
	}

	@Override
	public BigDecimal consultarSumatoriaDeMagnitudSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacion(Long vigOrigen,
																									  Long vigencia, Long idPaUbicacion) {
		return paActUbiDesagregacionRepository.consultarSumatoriaDeMagnitudSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacion(vigOrigen, vigencia, idPaUbicacion);
	}

	@Override
	public BigDecimal consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionConsolidado(
			Long vigOrigen, Long vigencia, List<Long> idsUbicacionesSeguimiento) {
		return paActUbiDesagregacionRepository.consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionConsolidado(
				vigencia, idsUbicacionesSeguimiento);
	}

	@Override
	public BigDecimal consultarSumatoriaDeMagnitudPorVigenciaYIdMetaProdInd(Long vigencia, Long idMetaProdInd) {
		return paActUbiDesagregacionRepository.consultarSumatoriaDeMagnitudPorVigenciaYIdMetaProdInd(
				vigencia, idMetaProdInd);
	}

	@Override
	public List<PaActUbiDesagregacion> obtenerPorVigenciaMenorIgualYPaActividad(Long idPaActividad, Long vigenciaActual) {
		return paActUbiDesagregacionRepository.obtenerPorVigenciaMenorIgualYPaActividad(idPaActividad, vigenciaActual);
	}

	@Override
	public void eliminarVigenciasPosterioresPorActividadYVigencia(Long idPaActividad, long vigencia) {
		paActUbiDesagregacionRepository.eliminarVigenciasPosterioresDesagregacionPorActividadYVigencia(idPaActividad, vigencia);
	}

	@Override
	public BigDecimal consultarRecursosSeguimientoPorIdPaUbicacionYVigenciaOrigenYVigencia(Long vigOrigen, Long vigencia,
																						   Long idPaUbicacion) {
		return paActUbiDesagregacionRepository.consultarRecursosSeguimientoPorIdPaUbicacionYVigenciaOrigenYVigencia(vigOrigen, vigencia, idPaUbicacion);
	}

	@Override
	public List<PaActUbiDesagregacion> obtenerTodosPaActUbiDesagregacionPorIdPaActividad(Long idPaActividad)
			throws SpddExceptions {

		return paActUbiDesagregacionRepository.obtenerTodosPaActUbiDesagregacionPorIdPaActividad(idPaActividad);
	}

	@Override
	public List<PaActUbiDesagregacion> obtenerTodosPaActUbiDesagregacionPorIdProyInversion(Long idProyInversion, Long anioFiltro)
			throws SpddExceptions {
		return paActUbiDesagregacionRepository.obtenerTodosPaActUbiDesagregacionPorIdProyInversion(idProyInversion,anioFiltro);
	}

	@Override
	public BigDecimal obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigActividad(Long idActividad) {
		return paActUbiDesagregacionRepository.obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigActividad(idActividad);
	}

	@Override
	public List<PaActUbiDesagregacSeg> obtenerDesagregacionPorIdUbicacionYPorVigenciaOrigen(Long idPaUbicacion, Long vigOrigen) {
		return paActUbiDesagregacionRepository.obtenerDesagregaAnuaSegPorIdUbicacionYPorVigenciaOrigen(idPaUbicacion);
	}

	@Override
	public List<PaActUbiDesagAnuaSeg> obtenerDesagAnuaSegPorUbicacion(Long idPaUbicacion) {
		return paActUbiDesagregacionRepository.obtenerDesagAnuaSegPorUbicacion(idPaUbicacion);
	}

	@Override
	public void eliminarPaActUbiDesagregacionSegPorDesagAnuaSeg(Long idDesagrega) {
		paActUbiDesagregacionRepository.eliminarPaActUbiDesagregacionSegPorDesagAnuaSeg(idDesagrega);
	}

	@Override
	public void eliminarPaActUbiDesagAnuaSegDTO(PaActUbiDesagAnuaSegDTO obj) {
		paActUbiDesagregacionRepository.eliminarPaActUbiDesagAnuaSegDTO(obj.getIdDesagrega());
	}

	@Override
	public BigDecimal consultarSumatoriaDeMagnitudDesagregacionPorPaActividad(Long idPaActividad) {
		return paActUbiDesagregacionRepository.consultarSumatoriaDeMagnitudDesagregacionPorPaActividad(idPaActividad);
	}

	@Override
	public List<BigDecimal> consultarPromedioProgramadoPorPaActividad(Long idPaActividad) {
		Query query = em.createNativeQuery("SELECT sum(tabla.suma)/count(tabla.vigencia) AS TOTAL , count(tabla.vigencia) AS CANTIDAD_PROGRAMADO " +
				"FROM (SELECT sum(des.MAGNITUD) AS suma, anua.VIGENCIA  FROM SPDD_PA_ACT_UBI_DESAGREGACION des " +
				"INNER JOIN SPDD_PA_ACT_UBI_DESAGREGA_ANUA anua ON anua.ID_DESAGREGA = des.ID_DESAGREGA  " +
				"INNER JOIN SPDD_PA_ACT_UBICACION ubi ON ubi.ID_PA_UBICACION = anua.ID_PA_UBICACION  " +
				"WHERE ubi.ID_PA_ACTIVIDAD = :idPaActividad " +
				"AND des.MAGNITUD IS NOT null " +
				"GROUP BY anua.VIGENCIA) tabla", Tuple.class);

		query.setParameter("idPaActividad",idPaActividad);
		List<Tuple> results = query.getResultList();
		BigDecimal promedio = new BigDecimal(0);
		BigDecimal cantidadProgramados = new BigDecimal(0);
		for(Tuple resultado: results){
			if(resultado.get("TOTAL") != null){
				promedio = new BigDecimal(resultado.get("TOTAL").toString());
			}
			if(resultado.get("CANTIDAD_PROGRAMADO") != null){
				cantidadProgramados = new BigDecimal(resultado.get("CANTIDAD_PROGRAMADO").toString());;
			}
		}
		List<BigDecimal> resultados = new ArrayList<>();
		resultados.add(promedio);
		resultados.add(cantidadProgramados);
		return resultados;
	}

	@Override
	public BigDecimal consultarPromedioMagEntregadaPorPaActividad(Long idPaActividad, int cantidadProgramados) {
		Query query = em.createNativeQuery("SELECT sum(tabla.suma)/:cantidadProgramados AS TOTAL " +
				"FROM (SELECT sum(VI.MAGNITUD_ENT) AS suma, SEG.YEAR_FINANCIACION AS VIGENCIA FROM SPDD_PA_ACT_UBI_SEG_MAG_VIG VI " +
				"INNER JOIN SPDD_PA_ACT_UBI_SEG_MAG SEG ON SEG.ID_UBI_SEG  = VI.ID_UBI_SEG  " +
				"INNER JOIN SPDD_PA_ACT_UBICACION ubi ON ubi.ID_PA_UBICACION = SEG.ID_PA_UBICACION  " +
				"WHERE ubi.ID_PA_ACTIVIDAD = :idPaActividad " +
				"AND VI.MAGNITUD_ENT IS NOT null " +
				"GROUP BY SEG.YEAR_FINANCIACION) tabla", Tuple.class);

		query.setParameter("idPaActividad",idPaActividad);
		query.setParameter("cantidadProgramados",cantidadProgramados);
		List<Tuple> results = query.getResultList();
		BigDecimal promedio = null;
		for(Tuple resultado: results){
			if(resultado.get("TOTAL") != null){
				promedio = new BigDecimal(resultado.get("TOTAL").toString());
			}
		}
		return promedio;
	}

	@Override
	public void eliminarVigenciasPosterioresDesagregaAnuaPorActividadYVigencia(Long idPaActividad, long vigencia) {
		paActUbiDesagregacionRepository.eliminarVigenciasPosterioresDesagregaAnuaPorActividadYVigencia(idPaActividad, vigencia);
	}

	@Override
	public BigDecimal consultarUltimaMagnitudProgramadaPorPaActividad(Long idPaActividad) throws SpddExceptions {
		return paActUbiDesagregacionRepository.consultarUltimaMagnitudProgramadaPorPaActividad(idPaActividad);
	}

	@Override
	public List<PaActUbiDesagregacion> obtenerDesagregacionPorUbicacionVigenciaSoloReservas(Long idPaUbicacion, Long vigencia) throws SpddExceptions {
		return paActUbiDesagregacionRepository.obtenerDesagregacionPorUbicacionVigenciaSoloReservas(idPaUbicacion, vigencia);
	}
}
