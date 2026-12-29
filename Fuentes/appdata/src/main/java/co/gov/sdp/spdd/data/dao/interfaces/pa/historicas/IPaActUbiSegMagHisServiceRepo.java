package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiSegMagHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * Interface de service repo que esta relacionado al Pa Act Ubi Seg Mag His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
public interface IPaActUbiSegMagHisServiceRepo extends IOperacionesBasicasFacade<PaActUbiSegMagHis, Long>, Serializable {

    /**
     * Metodo que permite consultar todos los PaActUbiSegMagHis por medio de la ubicacion
     * @param idPaUbicacion            Long que representa el identificador de la ubicacion
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return una lista de tipo PaActUbiSegMagHis que contiene la informacion filtrada
     */
    List<PaActUbiSegMagHis> obtenerPaActUbiSegMagPorIdPaUbicacionHis(Long idPaUbicacion, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener Seguimiento Por Id Pa Ubicacion y VigenciaHis
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para realizar la consulta
     * @param vigencia      Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaActUbiSegMagHis que contiene la informacion filtrada
     */
    List<PaActUbiSegMagHis> obtenerSeguimientoPorIdPaUbicacionyVigenciaHis(Long idPaUbicacion, Long vigencia);

    /**
     * Metodo que permite obtente un registro de PaActUbiSegMagHis por su llave de unicidad.
     * @param idPaUbicacion   Long que representa el identificador de la ubicacion
     * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
     * @return un objeto de tipo PaActUbiSegMagHis que contiene la informacion filtrada
     */
    PaActUbiSegMagHis obtenerPorIdPaUbicacionYPlanificacionHis(Long idPaUbicacion, Long idPlanificacion);

    /**
     * Metodo que permite obtener todos los registros por medio del identificador de la ubicacion y el año de finanaciacion
     * @param idPaUbicacion            Long que representa el identificador de la ubicacion
     * @param yearFinanciacion         Long que representa el año de financiacion
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return una lista de PaActUbiSegMagHis que contiene la informacion filtrada
     */
    List<PaActUbiSegMagHis> obtenerTodosPorIdPaUbicacionYYearFinanciacionHis(Long idPaUbicacion, Long yearFinanciacion, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener el consolidado de compromiso y giro segun el proyecto de inversion especificado
     * @param idProyInversion Long que representa el identificador del proyecto de inversion
     * @return una lista de BigDecimal, en la posicion 0 esta el consolidado de compromiso y el la posicion 1 el consolidado de giro
     */
    List<BigDecimal> consultarConsolidadoDeCompromisosYGirosPorIdProyInversionHis(Long idProyInversion);

    /**
     * Metodo que permite obtener el consolidado de compromiso y giro segun la actividad de pa indicada
     * @param idPaActividad Long que representa el identificador de la actividad de pa
     * @return una lista de BigDecimal, en la posicion 0 esta el consolidado de compromiso y el la posicion 1 el consolidado de giro
     */
    List<BigDecimal> consultarConsolidadoDeCompromisosYGirosPorIdPaActividadHis(Long idPaActividad);

    /**
     * Metodo que permite obtener el consolidado o suma de todas las magnitudes contratadas por todas las ubicaciones de la
     * actividad pasada como parametro y por el yearFinanciacion especificado
     * @param idPaActividad            Long que representa el identificador de la actividad
     * @param yearFinanciacion         Long que representa el year de financiacion
     * @param idPlanificacion          Long que contiene el id de la planificacion para filtrar la consulta
     * @param ubicacionesSeguimiento   lista tipo Long de identificadores de seguimiento  de ubicaciones para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un BigDecimal que representa el valor de la sumatoria
     */
    BigDecimal consultarConsolidadoDeMagnitudContratadaDeUltimaFechaCortePorIdActividadYYearFinanciacionHis(Long idPaActividad, Long yearFinanciacion, Long idPlanificacion, List<Long> ubicacionesSeguimiento, Long idPlanValidacionAnterior);


    /**
     * Metodo que permite obtener el consolidado o suma de todas las magnitudes entrgadas por todas las ubicaciones de la actividad
     * pasada como parametro y por el yearFinanciacion especificado para ALCALDIAS
     * @param idPaActividad             Long que representa el identificador de la actividad de PA
     * @param vigencia                  Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPlanificacion           Long que contiene el id de la planificacion para filtrar la consulta
     * @param idsUbicacionesSeguimiento lista tipo Long que representa lista de identificadores de ubicación a consultar
     * @param idPlanValidacionAnterior  Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un BigDecimal que representa el valor de la sumatoria
     */
    BigDecimal consultarConsolidadoDeMagnitudEntregadaPaActUbiSegMagPorIdActividadYYearFinanciacionYUbicacionesSeguimientoAlcaldiaHis(Long idPaActividad, Long vigencia, Long idPlanificacion, List<Long> idsUbicacionesSeguimiento, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener Por Id Y Validacion
     * @param idUbiSeg                 Long que contiene el id de la ubicacion seguimiento para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un objeto de tipo PaActUbiSegMagHis que contiene la informacion filtrada
     */
    PaActUbiSegMagHis obtenerPorIdYValidacion(Long idUbiSeg, Long idPlanValidacionAnterior);
}
