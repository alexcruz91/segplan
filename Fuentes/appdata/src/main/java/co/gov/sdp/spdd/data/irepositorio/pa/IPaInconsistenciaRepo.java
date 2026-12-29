package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.IPaInconsistencia;
import co.gov.sdp.spdd.data.model.pa.IPaInconsistenciaSeg;
import co.gov.sdp.spdd.data.model.pa.PaInconsistencia;
import co.gov.sdp.spdd.data.model.pa.historicas.PaInconsistenciaHis;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Geo Tematic Tx que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 *
 * @author Daniel Trujillo
 * @version 1.0 18/08/20
 */
@Transactional
@Repository
public interface IPaInconsistenciaRepo extends PagingAndSortingRepository<PaInconsistencia, Long>, Serializable {

    /**
     * Metodo que permite obtener todos PaInconsistencia por idProyInversion y idLsEstadoInc
     *
     * @param idProyInversion Long que representa el identiricador del proyecto de inversion por el cual se va filtrar
     * @param idLsEstadoInc   Long que contiene el id ls del estado inc para filtrar la consulta
     * @param anio            Long que contiene el anio que  para filtrar la consulta
     * @param momentos        lista que contiene los momentos para filtrar la consulta
     * @return una lista de tipo PaInconsistencia que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pi FROM PaInconsistencia pi WHERE pi.idProyInversion.idProyInversion =:idProyInversion AND pi.idLsEstadoInc.idArgumento <> :idLsEstadoInc AND pi.vigencia = :anio AND pi.momento IN (:momentos)")
    public List<PaInconsistencia> obtenerTodosPaInconsistenciaPorIdProyInversionYDiferenteIdLsEstadoInc(
            @Param("idProyInversion") Long idProyInversion, @Param("idLsEstadoInc") Long idLsEstadoInc,
            @Param("anio") Long anio, @Param("momentos") List<Long> momentos)
            throws SpddExceptions;

    /**
     * Metodo que consulta las inconsistencias que van a cambiar en solicitud de cierre
     *
     * @param vigencia        Long que representa la vigencia a consultar
     * @param codigoEntidad   String que represneta el codigo entidad a consultar
     * @param idProyInversion Long que representa el id proyecto inversion a consultar - cero si no hay filtro por proyecto
     * @param modulo          String que represneta el modulo a consultar
     * @param consecutivo     String que represneta el consecutivo a consultar
     * @param estadoActiva    Long que representa el estado de inconsistencia activa
     * @return una lista de IDs de inconsistencias que se van a actualizar
     */
    @Query("SELECT DISTINCT inc.idInconsistencia FROM PaInconsistencia inc LEFT JOIN inc.idProyInversion proy LEFT JOIN inc.codigoEntidad entidad " +
            "WHERE inc.vigencia = :vigencia " +
            "AND (proy.codigoEntidad.codigoEntidad = :codigoEntidad OR entidad.codigoEntidad = :codigoEntidad)  " +
            "AND inc.consecutivo = :consecutivo AND inc.modulo = :modulo AND " +
            "(CASE WHEN :idProyInversion = 0L AND inc.idLsEstadoInc.idArgumento = :estadoActiva THEN 1 " +
            "WHEN :idProyInversion <> 0L AND proy.idProyInversion = :idProyInversion THEN 1 " +
            "ELSE 0 END = 1)")
    List<Long> consultarInconsistenciasAActualizar(
            @Param("vigencia") Long vigencia, @Param("codigoEntidad") String codigoEntidad,
            @Param("idProyInversion") Long idProyInversion, @Param("modulo") String modulo, @Param("consecutivo") Long consecutivo,
            @Param("estadoActiva") Long estadoActiva);

    /**
     * Metodo que abre las inconsistencias que se cerraron a traves del funcionario de la SDP
     *
     * @param idPlanDesarrollo      Long que representa el ID plan desarrollo a filtrar
     * @param codigoEntidad         tring que represneta el codigo de entidad a filtrar
     * @param vigenciaPlanificacion Long que representa la vigencia inconsistencia a filtrar
     */
    @Transactional
    @Modifying
    @Query("DELETE FROM PaInconsistencia i WHERE i.idInconsistencia IN (SELECT distinct inc.idInconsistencia FROM PaInconsistencia inc LEFT JOIN inc.idProyInversion proy LEFT JOIN inc.codigoEntidad entidad " +
            "LEFT JOIN inc.idPdd pdd " +
            "WHERE inc.vigencia = :vigencia " +
            "AND (proy.codigoEntidad.codigoEntidad = :codigoEntidad OR entidad.codigoEntidad = :codigoEntidad) " +
            "AND (proy.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo OR pdd.idPlanDesarrollo = :idPlanDesarrollo))")
    void restaurarInconsistenciasPorPDDYEntidad(@Param("idPlanDesarrollo") Long idPlanDesarrollo,
                                                @Param("codigoEntidad") String codigoEntidad,
                                                @Param("vigencia") Long vigenciaPlanificacion);

    /**
     *
     * @param momento               Momento (fase de PA) donde se generó la inconsistencia
     * @param idPlanDesarrollo      Modulo de PA filtrado
     * @param vigencia              Modulo de PA filtrado
     * @param codigoEntidad         Modulo de PA filtrado
     * @param idProyInversion       Modulo de PA filtrado
     * @param modUbicacion          Modulo de PA filtrado
     * @param modIndicadores        Modulo de PA filtrado
     * @param modCronograma         Modulo de PA filtrado
     * @param tipoIncosistencia     Modulo de PA filtrado
     * @param tipoAlerta            Modulo de PA filtrado
     * @return                      Retorno de inconsistencias
     */
    @Query(value = "SELECT DISTINCT " +
            "               null as idInconsistencia," +
            "               INCO.MODULO as modulo," +
            "               INCO.SUBMODULO as subModulo," +
            "               INCO.TIPO as tipo," +
            "               INCO.BLOQUEANTE as bloqueante," +
            "               INCO.CONSECUTIVO as consecutivo," +
            "               INCO.DESCRIPCION as descripcion," +
            "               ARG.ID_ARGUMENTO as idLsEstadoInc," +
            "               ARG.RESULTADO as stringLsEstadoInc," +
            "               INCO.JUSTIFICACION as justificacion," +
            "               INCO.VIGENCIA as vigencia," +
            "               INCO.ID_PROY_INVERSION as idProyInversion," +
            "               INCO.MOMENTO as momento" +
            "                       FROM spdd_pa_inconsistencia INCO" +
            "                       JOIN SPDD_BP_PROYECTO_INVERSION PROY ON PROY.ID_PROY_INVERSION = INCO.ID_PROY_INVERSION " +
            "                       JOIN SPDD_PDD PDD ON PDD.ID_PLAN_DESARROLLO = PROY.ID_PLAN_DESARROLLO" +
            "                       JOIN SPDD_REPORTE_ENTIDAD ENT ON ENT.CODIGO_DISTRITAL = PROY.CODIGO_ENTIDAD" +
            "                       JOIN SPDD_ARGUMENTO_LISTA_SIMPLE ARG ON ARG.ID_ARGUMENTO = INCO.ID_LS_ESTADO_INC" +
            "                       WHERE INCO.MOMENTO = :MOMENTO" +
            "                       AND PDD.ID_PLAN_DESARROLLO = :IDPLANDESARROLLO" +
            "                       AND INCO.vigencia = :VIGENCIA" +
            "                       AND PROY.CODIGO_ENTIDAD = :CODIGOENTIDAD" +
            "                       AND (PROY.ID_PROY_INVERSION = :IDPROYINVERSION OR :IDPROYINVERSION = 0) " +
            "                       AND ((NVL(:MODUBICACION,0) = 1 AND INCO.MODULO = 'Ubicación de la inversión') OR (NVL(:MODCRONOGRAMA,0) = 1 AND INCO.MODULO = 'Cronograma de Tareas') OR (NVL(:MODINDICADORES,0) = 1 AND INCO.MODULO = 'Indicadores')) " +
            "                       AND ((:TIPOINCONSISTENCIA = 1 AND INCO.TIPO = 0) OR (:TIPOALERTA = 1 AND INCO.TIPO = 1)) " +
            "                       AND INCO.ID_LS_ESTADO_INC IN (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_ACTIVA' OR LLAVE  = 'PA_INCONSISTENCIA_SOLICITUD')", nativeQuery = true)
    List<IPaInconsistencia> consultarInconsistenciasPAGeneradas(
            @Param("MOMENTO") Long momento,
            @Param("IDPLANDESARROLLO") Long idPlanDesarrollo,
            @Param("VIGENCIA") Long vigencia,
            @Param("CODIGOENTIDAD") String codigoEntidad,
            @Param("IDPROYINVERSION") Long idProyInversion,
            @Param("MODUBICACION") String modUbicacion,
            @Param("MODINDICADORES") String modIndicadores,
            @Param("MODCRONOGRAMA") String modCronograma,
            @Param("TIPOINCONSISTENCIA") Integer tipoIncosistencia,
            @Param("TIPOALERTA") Integer tipoAlerta);

    /**
     *
     * @param momento               Momento (fase de PA) donde se generó la inconsistencia
     * @param idPlanDesarrollo      Modulo de PA filtrado
     * @param vigencia              Modulo de PA filtrado
     * @param codigoEntidad         Modulo de PA filtrado
     * @param idProyInversion       Modulo de PA filtrado
     * @param modUbicacion          Modulo de PA filtrado
     * @param modIndicadores        Modulo de PA filtrado
     * @param modCronograma         Modulo de PA filtrado
     * @param tipoIncosistencia     Modulo de PA filtrado
     * @param tipoAlerta            Modulo de PA filtrado
     * @return                      Retorno de inconsistencias
     */
    @Query(value = "  SELECT DISTINCT" +
            "         NULL as idInconsistencia," +
            "         INCO.MODULO as modulo," +
            "         INCO.SUBMODULO as subModulo," +
            "         INCO.TIPO as tipo," +
            "         INCO.BLOQUEANTE as bloqueante," +
            "         INCO.CONSECUTIVO as consecutivo," +
            "         INCO.DESCRIPCION as descripcion," +
            "         ARG.ID_ARGUMENTO as idLsEstadoInc," +
            "         ARG.RESULTADO as stringLsEstadoInc," +
            "         INCO.JUSTIFICACION as justificacion," +
            "         INCO.VIGENCIA as vigencia," +
            "         INCO.ID_PROY_INVERSION as idProyInversion," +
            "         INCO.MOMENTO as momento" +
            "     FROM spdd_pa_inconsistencia_his INCO" +
            "     JOIN SPDD_BP_PROYECTO_INVERSION PROY ON PROY.ID_PROY_INVERSION = INCO.ID_PROY_INVERSION" +
            "     JOIN SPDD_ARGUMENTO_LISTA_SIMPLE ARG ON ARG.ID_ARGUMENTO = INCO.ID_LS_ESTADO_INC" +
            "     WHERE INCO.MOMENTO = :MOMENTO" +
            "         AND PROY.ID_PLAN_DESARROLLO = :IDPLANDESARROLLO" +
            "         AND INCO.vigencia = :VIGENCIA" +
            "         AND PROY.CODIGO_ENTIDAD = :CODIGOENTIDAD" +
            "         AND PROY.ID_PROY_INVERSION IN (                                     " +
            "                SELECT sbpi.ID_PROY_INVERSION" +
            "                FROM SPDD_BP_PROYECTO_INVERSION sbpi" +
            "                INNER JOIN SPDD_PA_VERSION_PROYECTO spvp ON spvp.ID_PROY_INVERSION = sbpi.ID_PROY_INVERSION" +
            "                WHERE spvp.ID_APERTURA = (" +
            "                    SELECT max(spapa.ID_APERTURA) FROM SPDD_PA_AFS_PLAN_APERTURA spapa" +
            "                    WHERE spapa.CODIGO_ENTIDAD IN (:CODIGOENTIDAD)" +
            "                    AND EXTRACT(YEAR FROM spapa.FECHA) = :VIGENCIA" +
            "                )" +
            "            AND sbpi.CODIGO = (" +
            "                    SELECT sbpi2.CODIGO" +
            "                    FROM SPDD_BP_PROYECTO_INVERSION sbpi2" +
            "                    WHERE sbpi2.ID_PROY_INVERSION = :IDPROYINVERSION" +
            "                )" +
            "            )" +
            "          AND ((NVL(:MODUBICACION,0) = 1 AND INCO.MODULO = 'Ubicación de la inversión') OR (NVL(:MODCRONOGRAMA,0) = 1 AND INCO.MODULO = 'Cronograma de Tareas') OR (NVL(:MODINDICADORES,0) = 1 AND INCO.MODULO = 'Indicadores')) " +
            "          AND ((:TIPOINCONSISTENCIA = 1 AND INCO.TIPO = 0) OR (:TIPOALERTA = 1 AND INCO.TIPO = 1))", nativeQuery = true)
    List<IPaInconsistencia> consultarInconsistenciasHisPAGeneradas(
            @Param("MOMENTO") Integer momento,
            @Param("IDPLANDESARROLLO")Integer idPlanDesarrollo, @Param("VIGENCIA") Long vigencia,
            @Param("CODIGOENTIDAD") String codigoEntidad, @Param("IDPROYINVERSION") Long idProyInversion,
            @Param("MODUBICACION") String modUbicacion,
            @Param("MODINDICADORES") String modIndicadores,
            @Param("MODCRONOGRAMA") String modCronograma,
            @Param("TIPOINCONSISTENCIA") Integer tipoIncosistencia,
            @Param("TIPOALERTA") Integer tipoAlerta);

    /**
     *
     * @param idPlanDesarrollo      Modulo de PA filtrado
     * @param vigencia              Modulo de PA filtrado
     * @param codigoEntidad         Modulo de PA filtrado
     * @param idProyInversion       Modulo de PA filtrado
     * @param modUbicacion          Modulo de PA filtrado
     * @param modIndicadores        Modulo de PA filtrado
     * @param modCronograma         Modulo de PA filtrado
     * @param tipoIncosistencia     Modulo de PA filtrado
     * @param tipoAlerta            Modulo de PA filtrado
     * @return                      Retorno de inconsistencias
     * @return
     */
    @Query(value = " SELECT DISTINCT " +
            "           null as idInconsistencia," +
            "           INCO.MODULO as modulo," +
            "           INCO.SUBMODULO as subModulo," +
            "           INCO.TIPO as tipo," +
            "           INCO.BLOQUEANTE as bloqueante," +
            "           INCO.CONSECUTIVO as consecutivo," +
            "           INCO.DESCRIPCION as descripcion," +
            "           ARG.ID_ARGUMENTO as idLsEstadoInc," +
            "           ARG.RESULTADO as stringLsEstadoInc," +
            "           INCO.JUSTIFICACION as justificacion," +
            "           INCO.VIGENCIA as vigencia," +
            "           INCO.ID_PROY_INVERSION as idProyInversion" +
            "                   FROM spdd_pa_seg_inconsistencia INCO" +
            "                   JOIN SPDD_BP_PROYECTO_INVERSION PROY ON PROY.ID_PROY_INVERSION = INCO.ID_PROY_INVERSION " +
            "                   JOIN SPDD_PDD PDD ON PDD.ID_PLAN_DESARROLLO = PROY.ID_PLAN_DESARROLLO" +
            "                   JOIN SPDD_REPORTE_ENTIDAD ENT ON ENT.CODIGO_DISTRITAL = PROY.CODIGO_ENTIDAD" +
            "                   JOIN SPDD_ARGUMENTO_LISTA_SIMPLE ARG ON ARG.ID_ARGUMENTO = INCO.ID_LS_ESTADO " +
            "                   AND PDD.ID_PLAN_DESARROLLO = :IDPLANDESARROLLO" +
            "                   AND INCO.vigencia = :VIGENCIA" +
            "                   AND PROY.CODIGO_ENTIDAD = :CODIGOENTIDAD" +
            "                   AND (PROY.ID_PROY_INVERSION = :IDPROYINVERSION OR :IDPROYINVERSION = 0) " +
            "                   AND ((NVL(:MODUBICACION,0) = 1 AND INCO.MODULO = 'Ubicación de la inversión') OR (NVL(:MODCRONOGRAMA,0) = 1 AND INCO.MODULO = 'Cronograma de tareas') OR (NVL(:MODINDICADORES,0) = 1 AND INCO.MODULO = 'Indicadores')) " +
            "                   AND ((:TIPOINCONSISTENCIA = 1 AND INCO.TIPO = 0) OR (:TIPOALERTA = 1 AND INCO.TIPO = 1)) " +
            "                   AND INCO.ID_LS_ESTADO IN (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PA_INCONSISTENCIA_ACTIVA' OR LLAVE  = 'PA_INCONSISTENCIA_SOLICITUD')", nativeQuery = true)
    List<IPaInconsistenciaSeg> consultarInconsistenciasSeguimientoPAGeneradas(
            @Param("IDPLANDESARROLLO")Integer idPlanDesarrollo, @Param("VIGENCIA") Long vigencia,
            @Param("CODIGOENTIDAD") String codigoEntidad, @Param("IDPROYINVERSION") Long idProyInversion,
            @Param("MODUBICACION") String modUbicacion,
            @Param("MODINDICADORES") String modIndicadores,
            @Param("MODCRONOGRAMA") String modCronograma,
            @Param("TIPOINCONSISTENCIA") Integer tipoIncosistencia,
            @Param("TIPOALERTA") Integer tipoAlerta);

    /**
     *
     * @param idPlanDesarrollo      Modulo de PA filtrado
     * @param vigencia              Modulo de PA filtrado
     * @param codigoEntidad         Modulo de PA filtrado
     * @param idProyInversion       Modulo de PA filtrado
     * @param modUbicacion          Modulo de PA filtrado
     * @param modIndicadores        Modulo de PA filtrado
     * @param modCronograma         Modulo de PA filtrado
     * @param tipoIncosistencia     Modulo de PA filtrado
     * @param tipoAlerta            Modulo de PA filtrado
     * @return                      Retorno de inconsistencias
     */
    @Query(value = " SELECT DISTINCT" +
            "                     NULL as idInconsistencia," +
            "                     INCO.MODULO as modulo," +
            "                     INCO.SUBMODULO as subModulo," +
            "                     INCO.TIPO as tipo," +
            "                     INCO.BLOQUEANTE as bloqueante," +
            "                     INCO.CONSECUTIVO as consecutivo," +
            "                     INCO.DESCRIPCION as descripcion," +
            "                     ARG.ID_ARGUMENTO as idLsEstadoInc," +
            "                     ARG.RESULTADO as stringLsEstadoInc," +
            "                     INCO.JUSTIFICACION as justificacion," +
            "                     INCO.VIGENCIA as vigencia," +
            "                     INCO.ID_PROY_INVERSION as idProyInversion" +
            "                 FROM spdd_pa_seg_inconsistencia_his INCO" +
            "                 JOIN SPDD_BP_PROYECTO_INVERSION PROY ON PROY.ID_PROY_INVERSION = INCO.ID_PROY_INVERSION" +
            "                 JOIN SPDD_ARGUMENTO_LISTA_SIMPLE ARG ON ARG.ID_ARGUMENTO = INCO.ID_LS_ESTADO" +
            "                 WHERE PROY.ID_PLAN_DESARROLLO = :IDPLANDESARROLLO" +
            "                     AND INCO.vigencia = :VIGENCIA" +
            "                     AND PROY.CODIGO_ENTIDAD = :CODIGOENTIDAD" +
            "                     AND PROY.ID_PROY_INVERSION IN (                                     " +
            "                            SELECT sbpi.ID_PROY_INVERSION" +
            "                            FROM SPDD_BP_PROYECTO_INVERSION sbpi" +
            "                            INNER JOIN SPDD_PA_VERSION_PROYECTO spvp ON spvp.ID_PROY_INVERSION = sbpi.ID_PROY_INVERSION" +
            "                            WHERE spvp.ID_APERTURA = (" +
            "                                SELECT max(spapa.ID_APERTURA) FROM SPDD_PA_AFS_PLAN_APERTURA spapa" +
            "                                WHERE spapa.CODIGO_ENTIDAD IN (:CODIGOENTIDAD)" +
            "                                AND EXTRACT(YEAR FROM spapa.FECHA) = :VIGENCIA" +
            "                            )" +
            "                        AND sbpi.CODIGO = (" +
            "                                SELECT sbpi2.CODIGO" +
            "                                FROM SPDD_BP_PROYECTO_INVERSION sbpi2" +
            "                                WHERE sbpi2.ID_PROY_INVERSION = :IDPROYINVERSION" +
            "                            )" +
            "                        )" +
            "                      AND ((NVL(:MODUBICACION,0) = 1 AND INCO.MODULO = 'Ubicación de la inversión') OR (NVL(:MODCRONOGRAMA,0) = 1 AND INCO.MODULO = 'Cronograma de Tareas') OR (NVL(:MODINDICADORES,0) = 1 AND INCO.MODULO = 'Indicadores')) " +
            "                      AND ((:TIPOINCONSISTENCIA = 1 AND INCO.TIPO = 0) OR (:TIPOALERTA = 1 AND INCO.TIPO = 1))", nativeQuery = true)
    List<IPaInconsistenciaSeg> consultarInconsistenciasSeguimientoHisPAGeneradas(
            @Param("IDPLANDESARROLLO")Integer idPlanDesarrollo, @Param("VIGENCIA") Long vigencia,
            @Param("CODIGOENTIDAD") String codigoEntidad, @Param("IDPROYINVERSION") Long idProyInversion,
            @Param("MODUBICACION") String modUbicacion,
            @Param("MODINDICADORES") String modIndicadores,
            @Param("MODCRONOGRAMA") String modCronograma,
            @Param("TIPOINCONSISTENCIA") Integer tipoIncosistencia,
            @Param("TIPOALERTA") Integer tipoAlerta);
}
