package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaIndSeguimientoHis;
import co.gov.sdp.spdd.data.model.pa.historicas.PaIndicadorAnualizaHis;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Indicador Anualiza His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Freddy Sabogal
 * @version 1.0 28/12/21
 */
@Repository
public interface IPaIndicadorAnualizaHisRepo extends CrudRepository<PaIndicadorAnualizaHis, Long> {

    /**
     * Metodo que permite obtener todos los PaIndicadorAnualizaHis por idPaIndicador
     * @param idPaIndicador          Long que contiene el id del pa del inficador para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaIndicadorAnualizaHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pia FROM PaIndicadorAnualizaHis pia WHERE pia.idPaIndicador.idPaIndicador.idPaIndicador = :idPaIndicador " +
            "AND pia.idAnualizaInd.version = :idPlanAperturaAnterior ORDER BY pia.vigencia ASC")
    public List<PaIndicadorAnualizaHis> obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorHis(
            @Param("idPaIndicador") Long idPaIndicador, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los PaIndicadorAnualizaHis por idPaIndicador con base en la nueva tabla para Seguimiento
     * @param idPaIndicador            Long que contiene el id del pa del inficador para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaIndicadorAnualizaHis que contiene la informacion filtrada
     */
    @Query("SELECT pia FROM PaIndicadorAnualizaHis pia WHERE pia.idPaIndicador.idPaIndicador.idPaIndicador = :idPaIndicador " +
            "AND pia.idValidacion = :idPlanValidacionAnterior " +
            "AND pia.idAnualizaInd.version = (" +
            "SELECT MAX(pia.idAnualizaInd.version) FROM PaIndicadorAnualizaHis pia WHERE pia.idPaIndicador.idPaIndicador.idPaIndicador = :idPaIndicador " +
            "AND pia.idValidacion = :idPlanValidacionAnterior " +
            ") ORDER BY pia.vigencia")
    List<PaIndicadorAnualizaHis> obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoHis(
            @Param("idPaIndicador") Long idPaIndicador,
            @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener la anualizacion del indicador por año e indicador
     * @param idPaIndicador Long que contiene el id del pa del inficador para filtrar la consulta
     * @param vigencia      Long que representa el año o vigencia por la cual se quiere filtrar
     * @return un objeto de tipo PaIndicadorAnualizaHis que contiene la informacion filtrada
     */
    @Query("SELECT pia FROM PaIndicadorAnualizaHis pia WHERE pia.idPaIndicador.idPaIndicador.idPaIndicador = :idPaIndicador AND pia.vigencia = :vigencia")
    PaIndicadorAnualizaHis obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigenciaHis(
            @Param("idPaIndicador") Long idPaIndicador, @Param("vigencia") Long vigencia);

    /**
     * Metodo que permite obtener la anualizacion del indicador por año e indicador
     * @param idPaIndicador            Long que contiene el id del pa del inficador para filtrar la consulta
     * @param vigencia                 Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPlanValidacionAnterior Long que contiene el id del Plan de Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo PaIndicadorAnualizaHis que contiene la informacion filtrada
     */
    @Query("SELECT pia FROM PaIndicadorAnualizaHis pia WHERE pia.idPaIndicador.idPaIndicador.idPaIndicador = :idPaIndicador " +
            "AND pia.vigencia = :vigencia AND pia.idValidacion = :idPlanValidacionAnterior")
    List<PaIndicadorAnualizaHis> obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigenciaListHis(
            @Param("idPaIndicador") Long idPaIndicador, @Param("vigencia") Long vigencia,
            @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener Pa Ind Seguimiento Por Id Indicador Y Fecha Reporte His
     * @param idPaIndicador            Long que contiene el id del pa del inficador para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return una lista de tipo PaIndSeguimientoHis que contiene la informacion filtrada
     */
    @Query("SELECT pia FROM PaIndSeguimientoHis pia WHERE pia.idPaIndicador.idPaIndicador.idPaIndicador = :idPaIndicador " +
            "AND pia.idSegInd.version = :idPlanValidacionAnterior ORDER BY pia.idSegInd.idSegInd DESC, pia.idSegInd.version desc " )
    List<PaIndSeguimientoHis> obtenerPaIndSeguimientoPorIdIndicadorYFechaReporteHis(
            @Param("idPaIndicador") Long idPaIndicador,
            @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);
}
