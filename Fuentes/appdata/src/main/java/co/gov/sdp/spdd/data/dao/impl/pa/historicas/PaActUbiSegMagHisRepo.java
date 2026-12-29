package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IPaActUbiSegMagHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaActUbiSegMagHisRepo;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiSegMagHis;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad ActUbiSegMagHis
 *
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
@Service
public class PaActUbiSegMagHisRepo extends OperacionesBasicasFacade<PaActUbiSegMagHis, Long>
        implements IPaActUbiSegMagHisServiceRepo, Serializable {


    @Autowired
    IPaActUbiSegMagHisRepo paActUbiSegMagRepository;

    @Override
    public CrudRepository<PaActUbiSegMagHis, Long> getRepo() {

        return paActUbiSegMagRepository;
    }

    @Override
    public List<PaActUbiSegMagHis> obtenerPaActUbiSegMagPorIdPaUbicacionHis(Long idPaUbicacion, Long idPlanValidacionAnterior) {

        return paActUbiSegMagRepository.obtenerPaActUbiSegMagPorIdPaUbicacionHis(idPaUbicacion, idPlanValidacionAnterior);
    }

    @Override
    public List<PaActUbiSegMagHis> obtenerSeguimientoPorIdPaUbicacionyVigenciaHis(Long idPaUbicacion, Long vigencia) {
        return paActUbiSegMagRepository.obtenerPaActUbiSegMagPorIdPaUbicacionyVigenciaHis(idPaUbicacion, vigencia);
    }

    @Override
    public PaActUbiSegMagHis obtenerPorIdPaUbicacionYPlanificacionHis(Long idPaUbicacion, Long idPlanificacion) {
        return paActUbiSegMagRepository.obtenerPorIdPaUbicacionYPlanificacionHis(idPaUbicacion, idPlanificacion);
    }

    @Override
    public List<PaActUbiSegMagHis> obtenerTodosPorIdPaUbicacionYYearFinanciacionHis(Long idPaUbicacion, Long yearFinanciacion, Long idPlanValidacionAnterior) {
        return paActUbiSegMagRepository.obtenerTodosPorIdPaUbicacionYYearFinanciacionHis(idPaUbicacion, yearFinanciacion, idPlanValidacionAnterior);
    }

    @Override
    public List<BigDecimal> consultarConsolidadoDeCompromisosYGirosPorIdProyInversionHis(Long idProyInversion) {
        return paActUbiSegMagRepository.consultarConsolidadoDeCompromisosYGirosPorIdProyInversionHis(idProyInversion);
    }

    @Override
    public List<BigDecimal> consultarConsolidadoDeCompromisosYGirosPorIdPaActividadHis(Long idPaActividad) {
        return paActUbiSegMagRepository.consultarConsolidadoDeCompromisosYGirosPorIdPaActividadHis(idPaActividad);
    }

    @Override
    public BigDecimal consultarConsolidadoDeMagnitudContratadaDeUltimaFechaCortePorIdActividadYYearFinanciacionHis(Long idPaActividad, Long yearFinanciacion, Long idPlanificacion, List<Long> ubicacionesSeguimiento, Long idPlanValidacionAnterior) {
        return paActUbiSegMagRepository.consultarConsolidadoDeMagnitudContratadaDeUltimaFechaCortePorIdActividadYYearFinanciacionHis(idPaActividad, yearFinanciacion, ubicacionesSeguimiento, idPlanValidacionAnterior);
    }

    @Override
    public BigDecimal consultarConsolidadoDeMagnitudEntregadaPaActUbiSegMagPorIdActividadYYearFinanciacionYUbicacionesSeguimientoAlcaldiaHis(Long idPaActividad, Long vigencia, Long idPlanificacion, List<Long> idsUbicacionesSeguimiento, Long idPlanValidacionAnterior) {
        return paActUbiSegMagRepository.consultarConsolidadoDeMagnitudEntregadaPaActUbiSegMagPorIdActividadYYearFinanciacionYUbicacionesSeguimientoAlcaldiaHis(idPaActividad, vigencia, idsUbicacionesSeguimiento, idPlanValidacionAnterior);
    }

    @Override
    public PaActUbiSegMagHis obtenerPorIdYValidacion(Long idUbiSeg, Long idPlanValidacionAnterior) {
        return paActUbiSegMagRepository.obtenerPorIdYValidacion(idUbiSeg, idPlanValidacionAnterior);
    }
}
