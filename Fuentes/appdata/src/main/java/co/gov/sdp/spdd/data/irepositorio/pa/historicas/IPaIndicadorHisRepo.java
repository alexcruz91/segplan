package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaIndicadorHis;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaIndicadorSeg;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Indicador His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 *
 * @author Freddy Sabogal
 * @version 1.0 03/01/21
 */
@Repository
public interface IPaIndicadorHisRepo extends CrudRepository<PaIndicadorHis, Long> {

    /**
     * Metodo que permite obtener todos los paindicador por IdMpIndEntidad
     *
     * @param IdMpIndEntidad Long que representa el identificador el MpIndEntidad para filtrar la consulta
     * @return una lista de tipo PaIndicadorHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pi FROM PaIndicadorHis pi WHERE pi.idMpIndEntidad.idMpIndEntidad= :IdMpIndEntidad")
    public List<PaIndicadorHis> obtenerTodosPaIndicadorPorIdMpIndEntidadHis(@Param("IdMpIndEntidad") Long IdMpIndEntidad)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaIndicadorHis por idPdd, vigencia y codigoEntidad
     *
     * @param idPlanDesarrollo       Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param vigencia               Long que representa el año o vigencia por la cual se quiere filtrar
     * @param codigoEntidad          string que representa el codigo de la entidad para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaIndicadorHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pi FROM PaIndicadorHis pi WHERE pi.vigencia= :vigencia " +
            "AND pi.idMpIndEntidad.codigoEntidad.codigoEntidad= :codigoEntidad " +
            "AND pi.idMpIndEntidad.idMetaProdInd.idMetaProducto.idMetaResultado.idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo =:idPlanDesarrollo " +
            "AND pi.idPaIndicador.version = :idPlanAperturaAnterior")
    public List<PaIndicadorHis> obtenerTodosPaIndicadorPorIdPddVigenciaYEntidadHis(
            @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("vigencia") Long vigencia,
            @Param("codigoEntidad") String codigoEntidad, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaIndicadorHis por idPdd, vigencia y codigoEntidad con la nueva tabla para Seguimiento
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @param codigoEntidad    string que representa el codigo de la entidad para filtrar la consulta
     * @return una lista de tipo PaIndicadorSeg que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pi FROM PaIndicadorSeg pi WHERE pi.vigencia= :vigencia " +
            "AND pi.idMpIndEntidad.codigoEntidad.codigoEntidad= :codigoEntidad " +
            "AND pi.idMpIndEntidad.idMetaProdInd.idMetaProducto.idMetaResultado.idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo =:idPlanDesarrollo " +
            "AND pi.idPaIndicador.version = (SELECT MAX(m.idPaIndicador.version) FROM PaIndicadorSeg m WHERE m.idPaIndicador.idPaIndicador = pi.idPaIndicador.idPaIndicador)")
    List<PaIndicadorSeg> obtenerTodosPaIndicadorPorIdPddVigenciaYEntidadSeguimientoHis(
            @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("vigencia") Long vigencia,
            @Param("codigoEntidad") String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener un PaIndicadorHis por su unicidad (idMpIndicadorEntidad y vigencia)
     *
     * @param IdMpIndEntidad Long que representa el identificador el MpIndEntidad
     * @param vigencia       Long que representa la vigencia o año
     * @return un objeto de tipo PaIndicadorHis
     */
    @Query("SELECT pi FROM PaIndicadorHis pi WHERE pi.idMpIndEntidad.idMpIndEntidad= :IdMpIndEntidad AND pi.vigencia = :vigencia")
    public PaIndicadorHis obtenerPorIdMpIndEntidadYVigenciaHis(@Param("IdMpIndEntidad") Long IdMpIndEntidad, @Param("vigencia") Long vigencia);

    /**
     * Metodo que permite obtener Por Id Y Validacion
     *
     * @param idPaIndicador            Long que contiene el id del pa del inficador para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un objeto de tipo PaIndicadorHis que contiene la informacion filtrada
     */
    @Query("SELECT his FROM PaIndicadorHis his WHERE his.idPaIndicador.idPaIndicador = :idPaIndicador " +
            "AND his.idValidacion = :idPlanValidacionAnterior " +
            "AND his.idPaIndicador.version = (" +
            "SELECT MAX(his.idPaIndicador.version) FROM PaIndicadorHis his WHERE his.idPaIndicador.idPaIndicador = :idPaIndicador " +
            "AND his.idValidacion = :idPlanValidacionAnterior " +
            ")")
    PaIndicadorHis obtenerPorIdYValidacion(
            @Param("idPaIndicador") Long idPaIndicador, @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener todos los PaIndicadorHis por idPdd, vigencia y codigoEntidad con la nueva tabla para Seguimiento
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @param codigoEntidad    string que representa el codigo de la entidad para filtrar la consulta
     * @param idValidacion     Long que representa el ID plan validacion a filtrar
     * @return una lista de tipo PaIndicadorSeg que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT distinct pi FROM PaIndicadorHis pi WHERE pi.vigencia= :vigencia " +
            "AND pi.idMpIndEntidad.codigoEntidad.codigoEntidad= :codigoEntidad " +
            "AND pi.idMpIndEntidad.idMetaProdInd.idMetaProducto.idMetaResultado.idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo =:idPlanDesarrollo " +
            "AND pi.idValidacion = :idValidacion " +
            "AND pi.idPaIndicador.version =  (SELECT MAX(pi2.idPaIndicador.version) FROM PaIndicadorHis pi2 " +
            "WHERE pi.idMpIndEntidad.idMpIndEntidad = pi2.idMpIndEntidad.idMpIndEntidad AND pi2.vigencia = pi.vigencia " +
            "AND pi.idValidacion = pi2.idValidacion)")
    List<PaIndicadorHis> obtenerTodosPaIndicadorHIsPorIdPddYVigenciaYEntidadYIdValidacion(
            @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("vigencia") Long vigencia,
            @Param("codigoEntidad") String codigoEntidad, @Param("idValidacion") Long idValidacion) throws SpddExceptions;
}
