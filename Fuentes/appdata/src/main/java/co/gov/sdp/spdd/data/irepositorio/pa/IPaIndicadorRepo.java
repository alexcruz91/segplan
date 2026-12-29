package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaIndicador;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaIndicadorSeg;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Indicador que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 *
 * @author Nicolas Zuluaga
 * @version 1.0 20/10/20
 */
@Repository
public interface IPaIndicadorRepo extends CrudRepository<PaIndicador, Long> {

    /**
     * Metodo que permite obtener todos los paindicador por IdMpIndEntidad
     *
     * @param IdMpIndEntidad Long que representa el identificador el MpIndEntidad para filtrar la consulta
     * @return una lista de tipo PaIndicador que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pi FROM PaIndicador pi WHERE pi.idMpIndEntidad.idMpIndEntidad= :IdMpIndEntidad")
    public List<PaIndicador> obtenerTodosPaIndicadorPorIdMpIndEntidad(@Param("IdMpIndEntidad") Long IdMpIndEntidad)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaIndicador por idPdd, vigencia y codigoEntidad
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @param codigoEntidad    string que representa el codigo de la entidad para filtrar la consulta
     * @return una lista de tipo PaIndicador que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pi FROM PaIndicador pi WHERE pi.vigencia= :vigencia AND pi.idMpIndEntidad.codigoEntidad.codigoEntidad= :codigoEntidad AND pi.idMpIndEntidad.idMetaProdInd.idMetaProducto.idMetaResultado.idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo =:idPlanDesarrollo")
    public List<PaIndicador> obtenerTodosPaIndicadorPorIdPddVigenciaYEntidad(@Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("vigencia") Long vigencia,
                                                                             @Param("codigoEntidad") String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener todos los PaIndicador por idPdd,
     * vigencia y codigoEntidad con la nueva tabla para Seguimiento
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
    List<PaIndicadorSeg> obtenerTodosPaIndicadorPorIdPddVigenciaYEntidadSeguimiento(
            @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("vigencia") Long vigencia,
            @Param("codigoEntidad") String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener un PaIndicador por su unicidad (idMpIndicadorEntidad y vigencia)
     *
     * @param IdMpIndEntidad Long que representa el identificador el MpIndEntidad
     * @param vigencia       Long que representa la vigencia o año
     * @return un objeto de tipo PaIndicador
     */
    @Query("SELECT pi FROM PaIndicador pi WHERE pi.idMpIndEntidad.idMpIndEntidad= :IdMpIndEntidad AND pi.vigencia = :vigencia")
    public PaIndicador obtenerPorIdMpIndEntidadYVigencia(@Param("IdMpIndEntidad") Long IdMpIndEntidad, @Param("vigencia") Long vigencia);

    /**
     * Metodo que ejecuta procedimiento almacenado que hace el paso de la ejecución de un indicador a lo programado para la vigencia solicitada
     *
     * @param vigencia Long que contiene la Vigencia solicitada
     */
    @Procedure(name = "SP_TRASPASO_INDICADORES_REPRO")
    void copiarSeguimientoIndicadores(@Param("p_vigencia") Long vigencia);

    /**
     * Obtiene el registro PA_INDICADOR por entidad y vigencia
     *
     * @param idMpIndEntidad ID mp indicador entidad a filtrar
     * @param vigencia       vigencia a filtrar
     * @return generico con lista de resultados obtenidos
     */
    @Query("SELECT pi FROM PaIndicador pi WHERE pi.idMpIndEntidad.idMpIndEntidad= :idMpIndEntidad AND pi.vigencia = :vigencia")
    List<PaIndicador> obtenerTodosPaIndicadorPorIdMpIndEntidadYVigencia(
            @Param("idMpIndEntidad") Long idMpIndEntidad, @Param("vigencia") Long vigencia);
}
