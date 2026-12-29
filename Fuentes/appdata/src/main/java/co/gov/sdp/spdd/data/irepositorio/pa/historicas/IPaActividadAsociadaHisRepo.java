package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActividadAsociadaHis;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Actividad Asociada His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author eleal@sumset.com
 * @version 1.0 15/01/21
 */
@Repository
public interface IPaActividadAsociadaHisRepo extends CrudRepository<PaActividadAsociadaHis, Long>, Serializable {

    /**
     * Metodo que permite ejecutar el procedimiento de almacenado de copiar poai
     * @param idProyInversion Long que contiene el id del Proyecto Inversion
     * @param idLsEtapa       Long que contiene el id Ls de la Etapa
     * @param idPlanApertura  Long que contiene el id del Plan de Apertura
     * @param vigencia        Long que contiene la vigencia
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Procedure(name = "sp_spdd_copia_poai")
    void copiarPOAI(@Param("p_idproyinversion") Long idProyInversion, @Param("p_idlsetapa") Long idLsEtapa,
                    @Param("p_idplanapertura") Long idPlanApertura, @Param("p_vigencia") Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite ejecutar el procedimiento de almacenado de copiar al histórico de tablas de PA
     * @param idLsEtapa           Long que representa el ID de la etapa (programacion,reprogramacion.actualizacion)
     * @param idPlanificacion     Long que representa el ID del plan apertura
     * @param listIdProyInversion Long que representa el ID del proyecto de inversión
     * @param idPlanDesarrollo    Long que representa el ID plan de desarrollo para los indicadores
     * @param codigoEntidad       String que representa el Codigo entidad para los indicadores
     * @param vigencia            Long que representa a la Vigencia para los indicadores
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Procedure(name = "SP_SPDD_HISTORICO_TABLAS_PA")
    void copiarHistoricoTablasPA(@Param("p_idlsetapa") Long idLsEtapa, @Param("p_idplanificacion") Long idPlanificacion,
                                 @Param("p_idproy_inversion") Long listIdProyInversion, @Param("p_idPlanDesarrollo") Long idPlanDesarrollo,
                                 @Param("p_codigoEntidad") String codigoEntidad, @Param("p_vigencia") Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaActividadAsociadaHis por su version
     * @param version Long que contiene la version para filtrar la consulta
     * @return un listado de tipo PaActividadAsociadaHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT paah FROM PaActividadAsociadaHis paah WHERE paah.idPaActividad.version = :version")
    public List<PaActividadAsociadaHis> obtenerTodosPaActividadAsociadaHisPorVersion(@Param("version") Long version)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaActividadAsociadaHis por idProyInversion y version
     * @param idProyInversion Long que contiene el id del Proyecto Inversion para filtrar la consulta
     * @param version         Long que contiene la version para filtrar la consulta
     * @return un listado de tipo PaActividadAsociadaHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT paah FROM PaActividadAsociadaHis paah WHERE paah.idPaActividad.version = :version AND paah.idActividad.idActividad IN (SELECT paa.idActividad.idActividad FROM PaActividadAsociada paa WHERE paa.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion)")
    public List<PaActividadAsociadaHis> obtenerTodosPaActividadAsociadaHisPorIdProyInversionYVersion(
            @Param("idProyInversion") Long idProyInversion, @Param("version") Long version) throws SpddExceptions;

    /**
     * Metodo que permite obtener Por Id Actividad Y Plan Apertura
     * @param idActividad            Long que representa el identificador de la actividad para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo PaActividadAsociadaHis que contiene la informacion filtrada
     */
    @Query("SELECT paaa FROM PaActividadAsociadaHis paaa WHERE paaa.idActividad.idActividad = :idActividad " +
            "AND paaa.idPaActividad.version = :idPlanAperturaAnterior " +
            "AND paaa.idPaActividad.idPaActividad = (SELECT MAX(w.idPaActividad.idPaActividad) FROM PaActividadAsociadaHis w " +
            "WHERE w.idActividad.idActividad = paaa.idActividad.idActividad AND w.idPaActividad.version = :idPlanAperturaAnterior)")
    public PaActividadAsociadaHis obtenerPorIdActividadYPlanApertura(
            @Param("idActividad") Long idActividad, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);

    /**
     * Metodo que permite obtener Por Id Pa Actividad Y Version
     * @param idPaActividad          Long que representa el identificador Pa de la actividad para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo PaActividadAsociadaHis que contiene la informacion filtrada
     */
    @Query("SELECT paaa FROM PaActividadAsociadaHis paaa WHERE paaa.idPaActividad.idPaActividad = :idPaActividad AND paaa.idPaActividad.version = :idPlanAperturaAnterior")
    PaActividadAsociadaHis obtenerPorIdPaActividadYVersion(
            @Param("idPaActividad") Long idPaActividad, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);

    /**
     * Metodo que permite obtener Por Id PaActividad Y Validacion
     * @param idPaActividad            Long que contiene el idPa de la actividad para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un objeto de tipo PaActividadAsociadaHis que contiene la informacion filtrada
     */
    @Query("SELECT paaa FROM PaActividadAsociadaHis paaa WHERE paaa.idPaActividad.idPaActividad = :idPaActividad " +
            "AND (EXISTS(SELECT 1 FROM PaActUbiSegMagHis w WHERE w.idPaUbicacion.idPaActividad.idPaActividad.idPaActividad = :idPaActividad " +
            "AND w.idUbiSeg.version = :idPlanValidacionAnterior)" +
            "OR EXISTS (SELECT 1 FROM PaActUbiSegPobHis w WHERE w.idPaUbicacion.idPaActividad.idPaActividad.idPaActividad = :idPaActividad " +
            "AND w.idSegPob.version = :idPlanValidacionAnterior)) " +
            "AND paaa.idPaActividad.version = (" +
            "SELECT MAX(paaa.idPaActividad.version) FROM PaActividadAsociadaHis paaa WHERE paaa.idPaActividad.idPaActividad = :idPaActividad " +
            "AND (EXISTS(SELECT 1 FROM PaActUbiSegMagHis w WHERE w.idPaUbicacion.idPaActividad.idPaActividad.idPaActividad = :idPaActividad " +
            "AND w.idUbiSeg.version = :idPlanValidacionAnterior)" +
            "OR EXISTS (SELECT 1 FROM PaActUbiSegPobHis w WHERE w.idPaUbicacion.idPaActividad.idPaActividad.idPaActividad = :idPaActividad " +
            "AND w.idSegPob.version = :idPlanValidacionAnterior)) " +
            ")")
    PaActividadAsociadaHis obtenerPorIdPaActividadYValidacion(
            @Param("idPaActividad") Long idPaActividad, @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener Programada Por Id Actividad His
     * @param idActividad              Long que representa el identificador de la actividad para filtrar la consulta
     * @param anioVigente              Long que contiene el año Vigente para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo PaActividadAsociadaHis que contiene la informacion filtrada
     */
    @Query("SELECT DISTINCT h.idPaUbicacion.idPaActividad FROM PaActUbiSegMagHis h WHERE h.idUbiSeg.version = :idPlanValidacionAnterior " +
            "AND h.idPaUbicacion.idPaActividad.idActividad.idActividad = :idActividad AND h.yearFinanciacion = :anioVigente " +
            "AND h.idPaUbicacion.idPaActividad.idPaActividad.version = (SELECT MAX(h2.idPaUbicacion.idPaActividad.idPaActividad.version) FROM PaActUbiSegMagHis h2 WHERE h2.idUbiSeg.version = :idPlanValidacionAnterior " +
            "AND h2.idPaUbicacion.idPaActividad.idActividad.idActividad = :idActividad AND h2.yearFinanciacion = :anioVigente)")
    PaActividadAsociadaHis obtenerProgramadaPorIdActividadHis(
            @Param("idActividad") Long idActividad, @Param("anioVigente") Long anioVigente,
            @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener PaActividadAsociadaHis relacionado a una actividad y
     * filtrado por descripcion de acuerdo al filtro de PA Ubicación de la inversion y que esté programada en poblacion
     * @param idActividad              Long que representa el identificador de la actividad para filtrar la consulta
     * @param descripcion              String que contiene la descripcion para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo PaActividadAsociadaHis que contiene la informacion filtrada
     */
    @Query("SELECT paaa FROM PaActUbiSegPobHis paud JOIN paud.idPaUbicacion paau " +
            "JOIN paau.idPaActividad paaa WHERE paaa.idActividad.idActividad = :idActividad and (" +
            "lower(paaa.idActividad.descripcion) LIKE lower(concat('%', :descripcion,'%'))" +
            "OR lower(paaa.idActividad.consecutivo) LIKE lower(concat('%', :descripcion,'%'))" +
            "OR lower(paaa.idActividad.idLsUnidadMedida.resultado) LIKE lower(concat('%', :descripcion,'%'))" +
            "OR lower(paaa.idActividad.magnitud) LIKE lower(concat('%', :descripcion,'%'))" +
            "OR lower(paaa.idActividad.proceso) LIKE lower(concat('%', :descripcion,'%'))) " +
            "AND paud.idSegPob.version = :idPlanValidacionAnterior  " +
            "AND paaa.idPaActividad.version = (" +
            "SELECT MAX(paaa.idPaActividad.version) FROM PaActUbiSegPobHis paud JOIN paud.idPaUbicacion paau " +
            "JOIN paau.idPaActividad paaa WHERE paaa.idActividad.idActividad = :idActividad and (" +
            "lower(paaa.idActividad.descripcion) LIKE lower(concat('%', :descripcion,'%'))" +
            "OR lower(paaa.idActividad.consecutivo) LIKE lower(concat('%', :descripcion,'%'))" +
            "OR lower(paaa.idActividad.idLsUnidadMedida.resultado) LIKE lower(concat('%', :descripcion,'%'))" +
            "OR lower(paaa.idActividad.magnitud) LIKE lower(concat('%', :descripcion,'%'))" +
            "OR lower(paaa.idActividad.proceso) LIKE lower(concat('%', :descripcion,'%'))) " +
            "AND paud.idSegPob.version = :idPlanValidacionAnterior " +
            ")")
    PaActividadAsociadaHis obtenerPorIdActividadFiltroUbicacionInversionProgramadaPoblacionHis(
            @Param("idActividad") Long idActividad, @Param("descripcion") String descripcion,
            @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);

    /**
     * Metodo que permite consultar Pa Actividad Asociada Por Id Proy Inversion His
     * @param idProyInversion          Long que representa el ID del proyecto de inversión
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un listado de tipo PaActividadAsociadaHis que contiene la informacion filtrada
     */
    @Query("SELECT act FROM PaActividadAsociadaHis act WHERE act.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion " +
            "AND act.idValidacion = :idPlanValidacionAnterior " +
            "AND act.idPaActividad.version = (" +
            "SELECT MAX(act.idPaActividad.version) FROM PaActividadAsociadaHis act WHERE act.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion " +
            "AND act.idValidacion = :idPlanValidacionAnterior " +
            ")")
    List<PaActividadAsociadaHis> consultarPaActividadAsociadaPorIdProyInversionHis(
            @Param("idProyInversion") Long idProyInversion, @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener Actividad Asociada Por Ids Proy Ind His Validacion
     * @param idsProyInvInd            Lista Long que contiene los ID del proyecto de inversión
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un listado de tipo PaActividadAsociadaHis que contiene la informacion filtrada
     */
    @Query("SELECT act FROM PaActividadAsociadaHis act WHERE act.idProyInvInd.idProyInvInd IN (:idsProyInvInd) " +
            "AND act.idValidacion = :idPlanValidacionAnterior AND act.idValidacion IS NOT NULL " +
            "AND act.idPaActividad.version = (" +
            "SELECT MAX(act.idPaActividad.version) FROM PaActividadAsociadaHis act WHERE act.idProyInvInd.idProyInvInd IN (:idsProyInvInd) " +
            "AND act.idValidacion = :idPlanValidacionAnterior " +
            ")")
    List<PaActividadAsociadaHis> obtenerActividadAsociadaPorIdsProyIndHisValidacion(
            @Param("idsProyInvInd") List<Long> idsProyInvInd, @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);

    /**
     * Metodo que permite ejecutar el procedimiento de almacenado de copiar al histórico de tablas de Seguimiento
     * @param idValidacion     Long que representa el ID del plan validacion
     * @param idProyInversion  Long que representa el ID del proyecto de inversión
     * @param idPlanDesarrollo Long que representa el ID plan de desarrollo para los indicadores
     * @param codigoEntidad    String que representa el codigo entidad para los indicadores
     * @param vigencia         Long que representa a la Vigencia para los indicadores
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Procedure(name = "SP_SPDD_HIS_SEGUIMIENTO")
    void copiarHistoricoTablasSeguimiento(@Param("P_IDVALIDACION") Long idValidacion, @Param("P_IDPROY_INVERSION") Long idProyInversion,
                                          @Param("P_IDPLANDESARROLLO") Long idPlanDesarrollo, @Param("P_CODIGOENTIDAD") String codigoEntidad,
                                          @Param("P_VIGENCIA") Long vigencia)
            throws SpddExceptions;

    /**
     * Metodo que obtiene todas las actividades historicas por proyecto de inversion y las mas recientes
     * @param idProyInversion Long que representa el ID del proyecto de inversión a filtrar
     * @return un listado de tipo PaActividadAsociadaHis que contiene la informacion filtrada
     */
    @Query("SELECT paa FROM PaActividadAsociadaHis paa " +
            "WHERE paa.idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion " +
            "ORDER BY paa.idActividad.consecutivo ASC")
    List<PaActividadAsociadaHis> obtenerTodosPorIdProyInversionVersionMasReciente(
            @Param("idProyInversion") Long idProyInversion);
}
