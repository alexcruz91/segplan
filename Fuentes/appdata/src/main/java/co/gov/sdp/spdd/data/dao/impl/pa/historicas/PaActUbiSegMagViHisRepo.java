package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IPaActUbiSegMagViHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaActUbiSegMagViHisRepo;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiSegMagViHis;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad ActUbiSegMagViHis
 *
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
@Service
public class PaActUbiSegMagViHisRepo extends OperacionesBasicasFacade<PaActUbiSegMagViHis, Long>
        implements IPaActUbiSegMagViHisServiceRepo, Serializable {

    @Autowired
    IPaActUbiSegMagViHisRepo paActUbiSegMagVigRepository;

    @Override
    public CrudRepository<PaActUbiSegMagViHis, Long> getRepo() {
        return paActUbiSegMagVigRepository;
    }

    @Override
    public List<PaActUbiSegMagViHis> obtenerTodosPorIdUbiSegHis(Long idUbiSeg, Long idPlanValidacionAnterior) {
        return paActUbiSegMagVigRepository.obtenerTodosPorIdUbiSegHis(idUbiSeg, idPlanValidacionAnterior);
    }

    @Override
    public PaActUbiSegMagViHis obtenerPorIdUbiSegYVigenciaHis(Long idUbiSeg, Long vigencia, Long idValidacion) {
        return paActUbiSegMagVigRepository.obtenerPorIdUbiSegYVigenciaHis(idUbiSeg, vigencia, idValidacion);
    }

    @Override
    public List<PaActUbiSegMagViHis> obtenerTodosPorIdPaUbicacionYAnioFinanciacionHis(Long idPaUbicacion, Long yearFinanciacion, Long idPlanValidacionAnterior) {
        return paActUbiSegMagVigRepository.obtenerTodosPorIdPaUbicacionYAnioFinanciacionHis(idPaUbicacion, yearFinanciacion, idPlanValidacionAnterior);
    }

    @Override
    public List<String> obtenerConsolidadoDeMagnitudContratadaYMagnitudEntregadaPorYearFinanciacionYIdPaActividadYVigenciaHis(
            Long yearFinanciacion, Long idPaActividad, Long vigencia, Long idPlanValidacionAnterior) {
        return paActUbiSegMagVigRepository.obtenerConsolidadoDeMagnitudContratadaYMagnitudEntregadaPorYearFinanciacionYIdPaActividadYVigenciaHis(yearFinanciacion, idPaActividad, vigencia, idPlanValidacionAnterior);
    }

    @Override
    public BigDecimal obtenerConsolidadoDeRecursosEjecutadosPorYearFinanciacionYIdPaActividadYVigenciaHis(
            Long yearFinanciacion, Long idPaActividad, Long vigencia, Long idPlanValidacionAnterior) {
        return paActUbiSegMagVigRepository.obtenerConsolidadoDeRecursosEjecutadosPorYearFinanciacionYIdPaActividadYVigenciaHis(yearFinanciacion, idPaActividad, vigencia, idPlanValidacionAnterior);
    }

    @Override
    public BigDecimal obtenerConsolidadoDeGirosPorYearFinanciacionYIdPaActividadYVigenciaHis(Long yearFinanciacion,
                                                                                             Long idPaActividad, Long vigencia, Long idPlanValidacionAnterior) {
        return paActUbiSegMagVigRepository.obtenerConsolidadoDeGirosPorYearFinanciacionYIdPaActividadYVigenciaHis(yearFinanciacion, idPaActividad, vigencia, idPlanValidacionAnterior);
    }

    @Override
    public BigDecimal obtenerConsolidadoDeRecursosEjecutadosPorYearFinanciacionYIdProyInversionYVigenciaHis(
            Long yearFinanciacion, Long idProyInversion, Long vigencia, Long idPlanValidacionAnterior) {
        return paActUbiSegMagVigRepository.obtenerConsolidadoDeRecursosEjecutadosPorYearFinanciacionYIdProyInversionYVigenciaHis(yearFinanciacion, idProyInversion, vigencia, idPlanValidacionAnterior);
    }

    @Override
    public BigDecimal obtenerConsolidadoDeGirosPorYearFinanciacionYIdProyInversionYVigenciaHis(Long yearFinanciacion,
                                                                                               Long idProyInversion, Long vigencia, Long idPlanValidacionAnterior) {
        return paActUbiSegMagVigRepository.obtenerConsolidadoDeGirosPorYearFinanciacionYIdProyInversionYVigenciaHis(yearFinanciacion, idProyInversion, vigencia, idPlanValidacionAnterior);
    }

    @Override
    public List<PaActUbiSegMagViHis> obtenerSeguimientoUbicacionMagnitugEntregadaHis(Long idMetaPlan, Long vigencia) {
        return paActUbiSegMagVigRepository.obtenerSeguimientoUbicacionMagnitugEntregadaHis(idMetaPlan, vigencia);
    }

    @Override
    public List<PaActUbiSegMagViHis> obtenerTodosPorIdPaUbicacionYPlanificacionHis(Long idUbicacion, Long idPlanificacion) {
        return paActUbiSegMagVigRepository.obtenerTodosPorIdPaUbicacionYPlanificacionHis(idUbicacion, idPlanificacion);
    }
}
