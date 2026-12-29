package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaAfsPlanApertura;
import co.gov.sdp.spdd.data.model.pa.PaAfsPlanificacion;
import co.gov.sdp.spdd.data.model.view.VPlanificacionesEntidad;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Afs Planificacion que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 *
 * @author Nicolas Zuluaga
 * @version 1.0 15/10/20
 */
@Transactional
@Repository
public interface IPaAfsPlanificacionRepo extends PagingAndSortingRepository<PaAfsPlanificacion, Long>, Serializable {

    /**
     * Metodo que permite consultar las planificaciones por idPlanDesarrollo
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return una lista de tipo PaAfsPlanificacion que contiene la informacion filtrada
     */
    @Query("SELECT pl FROM PaAfsPlanificacion pl WHERE pl.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo")
    public List<PaAfsPlanificacion> obtenerPlanificacionesPorIdPdd(@Param("idPlanDesarrollo") Long idPlanDesarrollo);

    /**
     * Metodo que permite obtener una lista de PaAfsPlanificacion por idPdd y idLsProceso
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param idLsProceso      Long que contiene el  id ls del proceso para filtrar la consulta
     * @return una lista de tipo PaAfsPlanificacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pap FROM PaAfsPlanificacion pap WHERE pap.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo AND pap.idLsProceso.idArgumento = :idLsProceso " +
            "ORDER BY pap.fechaReporte DESC")
    public List<PaAfsPlanificacion> obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(
            @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("idLsProceso") Long idLsProceso)
            throws SpddExceptions;

    /**
     * Metodo que me ayuda a obtener PaAfsPlanificacion ordenando por conseutivo de forma descendente
     *
     * @return una lista de tipo PaAfsPlanificacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pl FROM PaAfsPlanificacion pl ORDER BY pl.consecutivo DESC")
    public List<PaAfsPlanificacion> obtenerTodasLasPlanificacionesOrdenadasConsecutivoDesc() throws SpddExceptions;

    /**
     * Metodo que permite obtener una lista de PaAfsPlanificacion por idPdd, idLsTipoPlan y idLsProceso
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param idLsTipoPlan     Long que contiene el id del tipo de plan para realizar la consulta
     * @param idLsProceso      Long que contiene el  id ls del proceso para filtrar la consulta
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaAfsPlanificacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pap FROM PaAfsPlanificacion pap WHERE pap.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo " +
            "AND pap.idLsTipoPlan.idArgumento = :idLsTipoPlan AND pap.idLsProceso.idArgumento = :idLsProceso " +
            "AND pap.vigencia = :vigencia " +
            "ORDER BY pap.consecutivo DESC")
    public List<PaAfsPlanificacion> obtenerPaAfsPlanificacionPorIdPddIdLsTipoPlanYIdLsProceso(
            @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("idLsTipoPlan") Long idLsTipoPlan,
            @Param("idLsProceso") Long idLsProceso, @Param("vigencia") Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener una lista de PaAfsPlanificacion por idPdd, idLsTipoPlan y idLsProceso
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param idLsTipoPlan     Long que contiene el id del tipo de plan para realizar la consulta
     * @param idLsProceso      Long que contiene el  id ls del proceso para filtrar la consulta
     * @return una lista de tipo PaAfsPlanificacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pap FROM PaAfsPlanificacion pap WHERE pap.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo " +
            "AND pap.idLsTipoPlan.idArgumento = :idLsTipoPlan AND pap.idLsProceso.idArgumento = :idLsProceso " +
            "ORDER BY pap.consecutivo DESC")
    public List<PaAfsPlanificacion> obtenerPaAfsPlanificacionPorIdPddIdLsTipoPlanYIdLsProcesoSinVigencia(
            @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("idLsTipoPlan") Long idLsTipoPlan,
            @Param("idLsProceso") Long idLsProceso) throws SpddExceptions;

    /**
     * Metodo que permite obtener una lista de PaAfsPlanificacion por idPdd y idLsTipoPlan
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param idLsTipoPlan     Long qye contiene el id del tipo de plan para realizar la consulta
     * @return una lista de tipo PaAfsPlanificacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pap FROM PaAfsPlanificacion pap WHERE pap.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo AND pap.idLsTipoPlan.idArgumento = :idLsTipoPlan")
    public List<PaAfsPlanificacion> obtenerPaAfsPlanificacionPorIdPddYIdLsTipoPlan(
            @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("idLsTipoPlan") Long idLsTipoPlan)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener una lista PaAfsPlanificacion de acuerdo con su plan de desarrollo y vigencia
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idLsProceso      Long que contiene el  id ls del proceso para filtrar la consulta
     * @return una lista de tipo PaAfsPlanificacion que contiene la informacion filtrada
     */
    @Query("SELECT pl FROM PaAfsPlanificacion pl WHERE pl.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo  AND pl.idLsProceso.idArgumento = :idLsProceso AND pl.vigencia = :vigencia ORDER BY pl.fechaReporte DESC")
    public List<PaAfsPlanificacion> obtenerPlanificacionesPorIdPddYVigencia(
            @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("vigencia") Long vigencia,
            @Param("idLsProceso") Long idLsProceso);

    /**
     * Metodo que permite obtener la planificacion mas reciente por entidad consultando la tabla historica de Desagregacion
     *
     * @param codigoEntidad String que representa el codigo de la entidad para filtrar la consulta
     * @return un objeto de tipo PaAfsPlanificacion que contiene la informacion filtrada
     */
    @Query("SELECT plan FROM PaAfsPlanificacion plan, PaActUbiDesagregacHis desac, PaAfsPlanApertura aper " +
            "WHERE desac.idDesagregaAnua.version = aper.idApertura " +
            "AND aper.idPlanificacion.idPlanificacion = plan.idPlanificacion AND aper.codigoEntidad.codigoEntidad = :codigoEntidad " +
            "AND plan.idPlanificacion = (" +
            "SELECT MAX(plan.idPlanificacion) FROM PaAfsPlanificacion plan, PaActUbiDesagregacHis desac, PaAfsPlanApertura aper " +
            "WHERE desac.idDesagregaAnua.version = aper.idApertura " +
            "AND aper.idPlanificacion.idPlanificacion = plan.idPlanificacion AND aper.codigoEntidad.codigoEntidad = :codigoEntidad " +
            ")")
    PaAfsPlanificacion obtenerPlanificacionRecientePorEntidadYDesagregacion(@Param("codigoEntidad") String codigoEntidad);

    /**
     * Metodo que permite obtener V Planificacion Entidad Por Codigo PlanVersion
     *
     * @param codigoEntidad    String que representa el codigo de la entidad para filtrar la consulta
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo VPlanificacionesEntidad que contiene la informacion filtrada
     */
    /* @Query("SELECT vplan FROM VPlanificacionesEntidad vplan WHERE vplan.codigoEntidad = :codigoEntidad AND vplan.idPlanDesarrollo = :idPlanDesarrollo AND vplan.vigencia = :vigencia AND vplan.fecha = (SELECT MAX(planEnt.fecha) FROM VPlanificacionesEntidad planEnt WHERE planEnt.codigoEntidad = :codigoEntidad AND planEnt.idPlanDesarrollo = :idPlanDesarrollo AND planEnt.vigencia = :vigencia) ORDER BY vplan.tipo ASC") */
    @Query(" SELECT vplan " +
           " FROM   VPlanificacionesEntidad vplan " +
           " WHERE  vplan.codigoEntidad = :codigoEntidad " +
           " AND    vplan.idPlanDesarrollo = :idPlanDesarrollo " +
           " AND    vplan.vigencia = :vigencia " +
           " AND    vplan.fecha = (SELECT MAX(planEnt.fecha) " +
                                   " FROM VPlanificacionesEntidad planEnt " +
                                   " WHERE planEnt.codigoEntidad = :codigoEntidad " +
                                   " AND planEnt.idPlanDesarrollo = :idPlanDesarrollo " +
                                   " AND planEnt.vigencia = :vigencia) " +
           " OR  vplan.idValidacion IN ( SELECT  MAX(vplan1.idValidacion) " +
                                        " FROM  VPlanificacionesEntidad vplan1 " +
                                        " WHERE vplan1.tipo = 'VALIDACION' " +
                                        " AND vplan1.codigoEntidad = :codigoEntidad " +
                                        " AND vplan1.vigencia < :vigencia " +
                                        " GROUP BY vplan1.vigencia) " +
            " ORDER BY vplan.tipo ASC" )
    public List<VPlanificacionesEntidad> obtnerVPlanificacionEntidadPorCodigoPlanVersion(@Param("codigoEntidad") String codigoEntidad, @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("vigencia") Long vigencia);


    /**
     * Metodo que obtiene las planificaciones por entidad, plan de desarrollo y vigencia
     *
     * @param codigoEntidad    String que representa el codigo de entidad a filtrar, si no se filtra se envia 0
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo a filtrar
     * @param vigencia         Long que representa el anio de vigencia para filtrar
     * @return una lista de planificaciones obtenidas con la informacion filtrada
     */
    @Query("SELECT vplan FROM VPlanificacionesEntidad vplan WHERE vplan.codigoEntidad = :codigoEntidad AND vplan.idPlanDesarrollo = :idPlanDesarrollo AND vplan.vigencia = :vigencia AND vplan.fecha = (SELECT MAX(planEnt.fecha) FROM VPlanificacionesEntidad planEnt WHERE planEnt.codigoEntidad = :codigoEntidad AND planEnt.idPlanDesarrollo = :idPlanDesarrollo AND planEnt.vigencia = :vigencia) ORDER BY vplan.tipo ASC")
    public List<VPlanificacionesEntidad> obtenerVTipoValidacionPorCodigoPlanVersion(@Param("codigoEntidad") String codigoEntidad, @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("vigencia") Long vigencia);

    /**
     * Metodo que obtiene las planificaciones por entidad, plan de desarrollo, tipo y vigencia
     *
     * @param codigoEntidad    String que representa el codigo de entidad a filtrar, si no se filtra se envia 0
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo a filtrar
     * @param tipo             String que representa el tipo de planificacion a filtrar
     * @param vigencia         Long que representa el anio de vigencia para filtrar
     * @return una lista de planificaciones obtenidas con la informacion filtrada
     */
    @Query("SELECT vplan FROM VPlanificacionesEntidad vplan WHERE vplan.codigoEntidad = :codigoEntidad AND vplan.idPlanDesarrollo = :idPlanDesarrollo AND vplan.tipo = :tipo AND vplan.vigencia = :vigencia AND vplan.fecha <= (SELECT MAX(planEnt.fecha) FROM VPlanificacionesEntidad planEnt WHERE planEnt.codigoEntidad = :codigoEntidad AND planEnt.idPlanDesarrollo = :idPlanDesarrollo AND planEnt.tipo = :tipo AND planEnt.vigencia = :vigencia) ORDER BY vplan.tipo ASC")
    public List<VPlanificacionesEntidad> obtenerVPlanificacionAperturaPorEntidadPDDAnio(@Param("codigoEntidad") String codigoEntidad, @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("tipo") String tipo, @Param("vigencia") Long vigencia);

    /**
     * Metodo que obtiene las planificaciones por codigo entidad y plan de desarrollo
     *
     * @param codigoEntidad    String que representa el codigo de entidad a filtrar, si no se filtra se envia 0
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo a filtrar
     * @return una lista de planificaciones obtenidas con la informacion filtrada
     */
    @Query(value = "SELECT vplan.* FROM V_PLANIFICACIONES_ENTIDAD vplan INNER JOIN (SELECT planEnt.TIPO, planEnt.VIGENCIA, MAX(planEnt.fecha) AS FECHA " +
            "FROM V_PLANIFICACIONES_ENTIDAD planEnt WHERE planEnt.CODIGO_ENTIDAD  = :codigoEntidad " +
            "AND planEnt.ID_PLAN_DESARROLLO = :idPlanDesarrollo GROUP BY  TIPO, VIGENCIA) maxima " +
            "ON vplan.FECHA = maxima.FECHA AND maxima.TIPO = vplan.TIPO AND maxima.VIGENCIA = vplan.VIGENCIA " +
            "WHERE vplan.CODIGO_ENTIDAD  = :codigoEntidad AND vplan.ID_PLAN_DESARROLLO = :idPlanDesarrollo " +
            "ORDER BY vplan.VIGENCIA DESC, vplan.TIPO", nativeQuery = true)
    public List<Object[]> obtenerVPlanificacionAperturaPorEntidadPDD(@Param("codigoEntidad") String codigoEntidad, @Param("idPlanDesarrollo") Long idPlanDesarrollo);


    /**
     * Metodo que permite obtner V Planificacion Apertura
     *
     * @param codigoEntidad    String que representa el codigo de entidad a filtrar, si no se filtra se envia 0
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param fecha            Date que contiene la fecha para filtrar la consulta
     * @param tipo             String que contiene el tipo para filtrar la consulta
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo VPlanificacionesEntidad que contiene la informacion filtrada
     */
    @Query("SELECT vplan FROM VPlanificacionesEntidad vplan WHERE vplan.codigoEntidad = :codigoEntidad AND vplan.idPlanDesarrollo = :idPlanDesarrollo AND vplan.fecha <= :fecha AND vplan.tipo = :tipo AND vplan.vigencia <= :vigencia AND vplan.fecha = (SELECT MAX(planEnt.fecha) FROM VPlanificacionesEntidad planEnt WHERE planEnt.codigoEntidad = :codigoEntidad AND planEnt.idPlanDesarrollo = :idPlanDesarrollo AND planEnt.fecha <= :fecha AND planEnt.tipo = :tipo AND planEnt.vigencia = vplan.vigencia) ORDER BY vplan.tipo ASC")
    public List<VPlanificacionesEntidad> obtnerVPlanificacionApertura(
            @Param("codigoEntidad") String codigoEntidad, @Param("idPlanDesarrollo") Long idPlanDesarrollo,
            @Param("fecha") Date fecha, @Param("tipo") String tipo, @Param("vigencia") Long vigencia);

    /**
     * Metodo que obtiene las planificaciones de seguimiento por planificacion, PDD y entidad para version reprogramacion
     *
     * @param codigoEntidad    String que representa el codigo de entidad a filtrar, si no se filtra se envia 0
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo a filtrar
     * @param idLsProceso      Long que representa el ID regla planificación Local o distrital
     * @param vigencia         Long que representa la vigencia de planificacion a filtrar
     * @return una lista de planificaciones obtenidas
     */
    @Query("SELECT vplan FROM VPlanificacionesEntidad vplan WHERE vplan.codigoEntidad = :codigoEntidad " +
            "AND vplan.idPlanDesarrollo = :idPlanDesarrollo AND vplan.idLsProceso = :idLsProceso " +
            "AND vplan.vigencia <= :vigencia " +
            "AND vplan.fecha = (SELECT MAX(planEnt.fecha) FROM VPlanificacionesEntidad planEnt " +
            "WHERE planEnt.codigoEntidad = :codigoEntidad AND planEnt.idPlanDesarrollo = :idPlanDesarrollo " +
            "AND planEnt.idLsProceso = :idLsProceso AND planEnt.vigencia = vplan.vigencia) ORDER BY vplan.tipo ASC")
    public List<VPlanificacionesEntidad> obtenerVPlanificacionVersionValidacion(
            @Param("codigoEntidad") String codigoEntidad, @Param("idPlanDesarrollo") Long idPlanDesarrollo,
            @Param("idLsProceso") Long idLsProceso, @Param("vigencia") Long vigencia);

    /**
     * /**
     * Metodo que obtiene las planificaciones de seguimiento por planificacion, PDD y entidad
     *
     * @param codigoEntidad    String que representa el codigo de entidad a filtrar, si no se filtra se envia 0
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo a filtrar
     * @param idPlanificacion  Long que representa el ID regla planificación Local o distrital
     * @return una lista de planificaciones obtenidas
     */

    /** @Query("SELECT vpe2 FROM VPlanificacionesEntidad vpe2 WHERE vpe2.idPlanDesarrollo=:idPlanDesarrollo " +
    "AND vpe2.codigoEntidad =:codigoEntidad AND vpe2.tipo = 'VALIDACION' " +
    "AND vpe2.fecha >= (SELECT w.fecha FROM VPlanificacionesEntidad w WHERE w.idPlanificacion  = :idPlanificacion " +
    "AND w.codigoEntidad =:codigoEntidad)" +
    "AND vpe2.vigencia <= (SELECT w.vigencia FROM VPlanificacionesEntidad w WHERE w.idPlanificacion  = :idPlanificacion " +
    "AND w.codigoEntidad =:codigoEntidad)") */

    @Query(" SELECT vpe, afspla.fechaReporte " +
    " FROM VPlanificacionesEntidad vpe " +
    " JOIN PaAfsPlanificacion afspla ON afspla.idPlanificacion = vpe.idPlanificacion " +
    " WHERE vpe.codigoEntidad = :codigoEntidad " +
    " AND vpe.tipo = 'VALIDACION' " +
    " AND vpe.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo " +
    " AND ((afspla.fechaReporte = (SELECT MAX(afspla1.fechaReporte) " +
                                   "  FROM VPlanificacionesEntidad vpe1 " +
    " JOIN PaAfsPlanificacion afspla1 ON afspla1.idPlanificacion = vpe1.idPlanificacion " +
    " WHERE afspla1.idPlanificacion = :idPlanificacion) " +
    " AND vpe.vigencia = (SELECT MAX(v2.vigencia) " +
                         " FROM VPlanificacionesEntidad v2 " +
                         " WHERE v2.idPlanificacion = :idPlanificacion)) " +
    "  OR vpe.idPlanificacion IN (SELECT MAX(vpeAnt.idPlanificacion) " +
                                  "  FROM VPlanificacionesEntidad vpeAnt " +
                                  "  WHERE vpeAnt.codigoEntidad = vpe.codigoEntidad " +
                                  "  AND vpeAnt.tipo = 'VALIDACION' " +
    " AND vpeAnt.idPlanDesarrollo.idPlanDesarrollo = vpe.idPlanDesarrollo.idPlanDesarrollo " +
    " AND vpeAnt.vigencia < (SELECT vCur.vigencia " +
    " FROM VPlanificacionesEntidad vCur " +
    " WHERE vCur.idPlanificacion = :idPlanificacion " +
    " AND vCur.codigoEntidad = :codigoEntidad) " +
    " GROUP BY vpeAnt.vigencia)) " +
    " ORDER BY vpe.vigencia DESC")
    public List<VPlanificacionesEntidad> obtenerVPlanificacionVersionValidacionEntidadPdd(@Param("codigoEntidad") String codigoEntidad, @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("idPlanificacion") Long idPlanificacion);

    /**
     * Metodo que obtiene las planificaciones de seguimiento por planificacion, PDD y entidad para version reprogramacion
     *
     * @param codigoEntidad    String que representa el codigo de entidad a filtrar, si no se filtra se envia 0
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo a filtrar
     * @param idPlanificacion  Long que representa el ID regla planificación Local o distrital
     * @return una lista de planificaciones obtenidas
     */
    @Query("SELECT vpe FROM VPlanificacionesEntidad vpe WHERE vpe.idPlanDesarrollo=:idPlanDesarrollo AND vpe.codigoEntidad =:codigoEntidad AND vpe.tipo = 'VALIDACION' AND vpe.fecha <= (SELECT w.fecha FROM VPlanificacionesEntidad w WHERE w.idPlanificacion  = :idPlanificacion AND w.codigoEntidad =:codigoEntidad) ORDER BY vpe.fecha desc")
    public List<VPlanificacionesEntidad> obtenerVPlanificacionVersionValidacionEntidadPddReprogramacion(@Param("codigoEntidad") String codigoEntidad, @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("idPlanificacion") Long idPlanificacion);

    /**
     * Metodo que permite obtener V Planificaciones Version Validacion Seguimiento
     *
     * @param codigoEntidad    String que representa el codigo de la entidad para filtrar la consulta
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param idLsProceso      Long que contiene el  id ls del proceso para filtrar la consulta
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo VPlanificacionesEntidad que contiene la informacion filtrada
     */
    @Query("SELECT vplan FROM VPlanificacionesEntidad vplan WHERE vplan.codigoEntidad = :codigoEntidad AND vplan.idPlanDesarrollo = :idPlanDesarrollo AND vplan.idLsProceso <> :idLsProceso AND vplan.vigencia = :vigencia AND vplan.fecha = (SELECT MAX(planEnt.fecha) FROM VPlanificacionesEntidad planEnt WHERE planEnt.codigoEntidad = :codigoEntidad AND planEnt.idPlanDesarrollo = :idPlanDesarrollo AND planEnt.idLsProceso <> :idLsProceso AND planEnt.vigencia = :vigencia) ORDER BY vplan.tipo ASC")
    public List<VPlanificacionesEntidad> obtenerVPlanificacionesVersionValidacionSeguimiento(@Param("codigoEntidad") String codigoEntidad, @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("idLsProceso") Long idLsProceso, @Param("vigencia") Long vigencia);


    /**
     * Metodo que permite obtener V Planificaciones Entidad Por Codigo Plan
     *
     * @param codigoEntidad    String que representa el codigo de la entidad para filtrar la consulta
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return una lista de tipo VPlanificacionesEntidad que contiene la informacion filtrada
     */
    @Query("SELECT vplan FROM VPlanificacionesEntidad vplan WHERE vplan.codigoEntidad = :codigoEntidad AND vplan.idPlanDesarrollo = :idPlanDesarrollo AND vplan.fecha = " +
            "(SELECT MAX(planEnt.fecha) FROM VPlanificacionesEntidad planEnt WHERE planEnt.codigoEntidad = :codigoEntidad " +
            "AND planEnt.idPlanDesarrollo = :idPlanDesarrollo AND vplan.vigencia = planEnt.vigencia)  ORDER BY vplan.fecha ASC")
    public List<VPlanificacionesEntidad> obtenerVPlanificacionesEntidadPorCodigoPlan(@Param("codigoEntidad") String codigoEntidad, @Param("idPlanDesarrollo") Long idPlanDesarrollo);

    /**
     * Metodo que permite actualizar el campo "TRASPASO_SUMA_REPRO" en la planificación indicada
     *
     * @param idPlanificacion   Long que representa el ID planificacion
     * @param traspasoSumaRepro Boolean con el valor a actualizar
     */
    @Transactional
    @Modifying
    @Query("UPDATE PaAfsPlanificacion pa SET pa.traspasoSumaRepro = :traspasoSumaRepro WHERE pa.idPlanificacion = :idPlanificacion")
    void actualizarPaAfsPaAfsPlanificacionTraspasoSumaRepro(
            @Param("idPlanificacion") Long idPlanificacion, @Param("traspasoSumaRepro") boolean traspasoSumaRepro);

    /**
     * Metodo que consulta las planificaciones por PDD, año y que sean diferente a una planificacion en especifico.
     * Ordenadas de la mas reciente a la mas antigua
     *
     * @param idPlanDesarrollo Long que representa el ID PDD a filtrar
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPlanificacion  Long que representa el ID regla planificación Local o distrital
     * @param idLsTipoPlan     Long que contiene el  id ls del proceso para filtrar la consulta
     * @return una lista de planificaciones encontradas
     */
    @Query("SELECT plan FROM PaAfsPlanificacion plan WHERE plan.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo AND plan.vigencia = :vigencia " +
            "AND plan.idPlanificacion <> :idPlanificacion AND plan.idLsTipoPlan.idArgumento = :idLsTipoPlan ORDER BY plan.idPlanificacion DESC")
    List<PaAfsPlanificacion> obtenerPaAfsPlanificacionPorIdPddYVigenciaDiferenteIDDesc(
            @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("vigencia") Long vigencia,
            @Param("idPlanificacion") Long idPlanificacion, @Param("idLsTipoPlan") Long idLsTipoPlan);

    /**
     * Metodo que consulta las planificaciones por PDD, año y que sean seguimiento distrital.
     *
     * @param idPlanDesarrollo Long que contien el id del plan de desarrollo para filtrar la consulta
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idLsProceso      Long que contiene el  id ls del proceso para filtrar la consulta
     * @param idSegDistrital   Long que contiene el id del seguimiento distrital para filtrar la consulta
     * @return una lista de tipo PaAfsPlanificacion que contiene la informacion filtrada
     */
    @Query("SELECT plan FROM PaAfsPlanificacion plan WHERE plan.idLsProceso.idArgumento = :idLsProceso AND plan.idLsTipoPlan.idArgumento = :idSegDistrital AND plan.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo AND plan.vigencia = :vigencia")
    List<PaAfsPlanificacion> obtenerFechaCorteSeguimientoDistrital(
            @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("vigencia") Long vigencia, @Param("idLsProceso") Long idLsProceso, @Param("idSegDistrital") Long idSegDistrital);

    /**
     * Metodo que obtiene el plan apertura por entidad, vigencia del plan y estado del plan por entidad
     *
     * @param idPdd               Long que representa e Id PDD a filtrar
     * @param codigoEntidad       String que representa el Codigo de entidad a filtrar
     * @param vigencia            Long que representa el año o vigencia por la cual se quiere filtrar
     * @param estado              Long que representa el estado del plan a filtrar
     * @param planificacionActual ID planificación ligada, en BD solo se llena con ACTUALIZACION
     * @return una lista de resultados obtenidos
     */
    @Query("SELECT ape FROM PaAfsPlanApertura ape WHERE ape.codigoEntidad.codigoEntidad = :codigoEntidad AND ape.estado = :estado " +
            "AND ape.idPlanificacion.vigencia = :vigencia AND ape.idPlanificacion.idPlanDesarrollo.idPlanDesarrollo = :idPdd " +
            "AND EXISTS (SELECT r FROM PaPOAIVProyecto r WHERE r.idProyInversion.codigoEntidad = :codigoEntidad " +
            "             AND r.idProyInversion.idPlanDesarrollo.idPlanDesarrollo = :idPdd " +
            "               AND r.versionActualizacion.idPlanificacion = :planificacionActual)")
    List<PaAfsPlanApertura> obtenerPaAfsPlanAperturaPorCodigoEntidadVigenciaYEstado(
            @Param("idPdd") Long idPdd, @Param("codigoEntidad") String codigoEntidad, @Param("vigencia") Long vigencia,
            @Param("estado") Long estado, @Param("planificacionActual") Long planificacionActual);

    /**
     * Metodo que consulta las planificaciones por PDD, codigoEntidad
     *
     * @param idPlanDesarrollo Long que contien el id del plan de desarrollo para filtrar la consulta
     * @param codigoEntidad    String que representa el codigo de la entidad para filtrar la consulta
     * @return una lista de tipo PaAfsPlanificacion que contiene la informacion filtrada
     */
    @Query("SELECT DISTINCT plan FROM PaAfsPlanificacion plan JOIN PaAfsPlanValidacion val ON val.idPlanificacion.idPlanificacion = plan.idPlanificacion WHERE plan.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo AND val.codigoEntidad.codigoEntidad = :codigoEntidad")
    List<PaAfsPlanificacion> obtenerPlanificacionSeguimientoPorPDDYEntidad(
            @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("codigoEntidad") String codigoEntidad);

    /**
     * Metodo que permite obtener Planificacion Seguimiento Por PDD
     *
     * @param idPlanDesarrollo Long que contien el id del plan de desarrollo para filtrar la consulta
     * @return una lista de tipo PaAfsPlanificacion que contiene la informacion filtrada
     */
    @Query("SELECT DISTINCT plan FROM PaAfsPlanificacion plan JOIN PaAfsPlanValidacion val ON val.idPlanificacion.idPlanificacion = plan.idPlanificacion WHERE plan.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo")
    List<PaAfsPlanificacion> obtenerPlanificacionSeguimientoPorPDD(
            @Param("idPlanDesarrollo") Long idPlanDesarrollo);

    /**
     * Metodo que consulta las planificaciones por PDD y tipo proceso
     *
     * @param idPlanDesarrollo Long que contien el id del plan de desarrollo para filtrar la consulta
     * @param tipoPlan         Long que contiene el tipo de plan
     * @return Lista de planificaciones encontradas
     */
    @Query("SELECT DISTINCT plan FROM PaAfsPlanificacion plan JOIN PaAfsPlanValidacion val ON val.idPlanificacion.idPlanificacion = plan.idPlanificacion " +
            "WHERE plan.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo AND plan.idLsTipoPlan.idArgumento = :tipoPlan")
    List<PaAfsPlanificacion> obtenerPlanificacionSeguimientoPorPDDYTipoPlan(
            @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("tipoPlan") Long tipoPlan);

    /**
     * Método que consulta la planificación asociada a la entidad del PDL por vigencia
     *
     * @param pdd               ID plan distrital a filtrar con base en el PDL previo
     * @param vigencia          Vigencia a filtrar
     * @param reglaSeguimiento  ID proceso seguimiento
     * @param reglaProcesoLocal ID proceso local
     * @param codigoEntidad     Codigo entidad a filtrar
     * @return resultados obtenidos
     */
    @Query("SELECT DISTINCT val.idPlanificacion FROM PaAfsPlanValidacion val WHERE val.idPlanificacion.idLsProceso.idArgumento = :reglaSeguimiento " +
            "AND val.idPlanificacion.idLsTipoPlan.idArgumento = :reglaProcesoLocal AND val.idPlanificacion.idPlanDesarrollo.idPlanDesarrollo = :pdd " +
            "AND val.idPlanificacion.vigencia = :vigencia AND val.codigoEntidad.codigoEntidad = :codigoEntidad")
    List<PaAfsPlanificacion> obtenerFechaCorteSeguimientoLocal(
            @Param("pdd") Long pdd, @Param("vigencia") Long vigencia, @Param("reglaSeguimiento") Long reglaSeguimiento,
            @Param("reglaProcesoLocal") Long reglaProcesoLocal, @Param("codigoEntidad") String codigoEntidad);

}
