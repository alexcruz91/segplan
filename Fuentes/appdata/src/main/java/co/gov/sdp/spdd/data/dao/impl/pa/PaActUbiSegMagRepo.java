package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaActUbiSegMagServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaActUbiSegMagRepo;
import co.gov.sdp.spdd.data.model.pa.PaActUbiSegMag;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaActUbiSegMag
 *
 * @author Nicolas Zuluaga
 * @version 1.0 19/01/2021
 */
@Service
public class PaActUbiSegMagRepo extends OperacionesBasicasFacade<PaActUbiSegMag, Long> implements IPaActUbiSegMagServiceRepo, Serializable {


    @Autowired
    IPaActUbiSegMagRepo paActUbiSegMagRepository;

    @Override
    public CrudRepository<PaActUbiSegMag, Long> getRepo() {

        return paActUbiSegMagRepository;
    }

    @Override
    public List<PaActUbiSegMag> obtenerPaActUbiSegMagPorIdPaUbicacion(Long idPaUbicacion, Long vigencia) {

        if(vigencia == null)
            return paActUbiSegMagRepository.obtenerPaActUbiSegMagPorIdPaUbicacionSinVigencia(idPaUbicacion);
        return paActUbiSegMagRepository.obtenerPaActUbiSegMagPorIdPaUbicacion(idPaUbicacion, vigencia);
    }

    @Override
    public List<PaActUbiSegMag> obtenerPaActUbiSegMagPorIdPaUbicacionYPlanificacion(Long idPaUbicacion, Long idPlanificacion) {
        return paActUbiSegMagRepository.obtenerPaActUbiSegMagPorIdPaUbicacionYIdPlanificacionSinVigencia(idPaUbicacion, idPlanificacion);
    }

    @Override
    public List<PaActUbiSegMag> obtenerSeguimientoPorIdPaUbicacionyVigencia(Long idPaUbicacion, Long vigencia) {
        return paActUbiSegMagRepository.obtenerPaActUbiSegMagPorIdPaUbicacionyVigencia(idPaUbicacion, vigencia);
    }

    @Override
    public PaActUbiSegMag obtenerPorIdPaUbicacionYPlanificacion(Long idPaUbicacion, Long idPlanificacion) {
        return paActUbiSegMagRepository.obtenerPorIdPaUbicacionYPlanificacion(idPaUbicacion, idPlanificacion);
    }

    @Override
    public List<PaActUbiSegMag> obtenerTodosPorIdPaUbicacionYYearFinanciacion(Long idPaUbicacion,
                                                                              Long yearFinanciacion) {
        return paActUbiSegMagRepository.obtenerTodosPorIdPaUbicacionYYearFinanciacion(idPaUbicacion, yearFinanciacion);
    }

    @Override
    public List<BigDecimal> consultarConsolidadoDeCompromisosYGirosPorIdProyInversion(Long idProyInversion) {
        return paActUbiSegMagRepository.consultarConsolidadoDeCompromisosYGirosPorIdProyInversion(idProyInversion);
    }

    @Override
    public List<BigDecimal> consultarConsolidadoDeCompromisosYGirosPorIdPaActividad(Long idPaActividad) {
        return paActUbiSegMagRepository.consultarConsolidadoDeCompromisosYGirosPorIdPaActividad(idPaActividad);
    }

    @Override
    public BigDecimal consultarConsolidadoDeMagnitudContratadaDeUltimaFechaCortePorIdActividadYYearFinanciacion(
            Long idPaActividad, Long yearFinanciacion, Long idPlanificacion, List<Long> ubicacionesSeguimiento) {
        return paActUbiSegMagRepository.consultarConsolidadoDeMagnitudContratadaDeUltimaFechaCortePorIdActividadYYearFinanciacion(
                idPaActividad, yearFinanciacion, idPlanificacion, ubicacionesSeguimiento);
    }

    @Override
    public void eliminarPorIdUbicacionYPlanificacion(Long idUbicacion, Long idPlanificacion) {
        paActUbiSegMagRepository.eliminarPorIdUbicacionYPlanificacion(idUbicacion, idPlanificacion);
    }

    @Override
    public List<PaActUbiSegMag> obtenerPorIdUbicacionYPlanificacion(Long idUbicacion, Long idPlanificacion) {
        return paActUbiSegMagRepository.obtenerPorIdUbicacionYPlanificacion(idUbicacion, idPlanificacion);
    }

    @Override
    public BigDecimal consultarConsolidadoDeMagnitudEntregadaPaActUbiSegMagPorIdActividadYYearFinanciacionYUbicacionesSeguimientoAlcaldia(
            Long idPaActividad, Long vigencia, Long idPlanificacion, List<Long> idsUbicacionesSeguimiento) {
        return paActUbiSegMagRepository.consultarConsolidadoDeMagnitudEntregadaPaActUbiSegMagPorIdActividadYYearFinanciacionYUbicacionesSeguimientoAlcaldia(
                idPaActividad, vigencia, idPlanificacion, idsUbicacionesSeguimiento);
    }

    @Override
    public BigDecimal consultarConsolidadoDeMagnitudEntregadaPorIdPaActividadYMenorIgualYearFinanciacion(Long idPaActividad, Long vigencia) {
        return paActUbiSegMagRepository.consultarConsolidadoDeMagnitudEntregadaPorIdPaActividadYMenorIgualYearFinanciacion(idPaActividad, vigencia);
    }

    @Override
    public BigDecimal consultarConsolidadoDeMagnitudEntregadaPorIdPaActividadYMenorYearFinanciacion(Long idPaActividad, Long vigencia) {
        return paActUbiSegMagRepository.consultarConsolidadoDeMagnitudEntregadaPorIdPaActividadYMenorYearFinanciacion(idPaActividad, vigencia);
    }

    @Override
    public BigDecimal consultarUltimaMagnitudEntregadaPorPaActividad(Long idPaActividad) {
        return paActUbiSegMagRepository.consultarUltimaMagnitudEntregadaPorPaActividad(idPaActividad);
    }

    @Override
    public Integer actividadBPTieneSeguimiento(Long idActividad) {
        return paActUbiSegMagRepository.actividadBPTieneSeguimiento(idActividad);
    }
}
