package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaIndSeguimiento;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaIndicadorAnualizaSeg;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Indicador Anualiza Seg que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 *
 * @author Freddy Sabogal
 * @version 1.0 18/03/22
 */
@Repository
public interface IPaIndicadorAnualizaSegRepo extends CrudRepository<PaIndicadorAnualizaSeg, Long> {

    /**
     * Metodo que permite obtener todos los PaIndicadorAnualizaSeg por idPaIndicador
     *
     * @param idPaIndicador Long que contiene el id del pa del inficador para filtrar la consulta
     * @return una lista de tipo PaIndicadorAnualizaSeg que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pia FROM PaIndicadorAnualizaSeg pia WHERE pia.idPaIndicador.idPaIndicador = :idPaIndicador ORDER BY pia.vigencia ASC")
    public List<PaIndicadorAnualizaSeg> obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(
            @Param("idPaIndicador") Long idPaIndicador) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los PaIndicadorAnualizaSeg por idPaIndicador con base en la nueva tabla para Seguimiento
     *
     * @param idPaIndicador Long que contiene el id del pa del inficador para filtrar la consulta
     * @return una lista de tipo PaIndicadorAnualizaSeg que contiene la informacion filtrada
     */
    @Query("SELECT pia FROM PaIndicadorAnualizaSeg pia WHERE pia.idPaIndicador.idPaIndicador.idPaIndicador = :idPaIndicador " +
            "AND pia.idPaIndicador.idPaIndicador.version = (SELECT MAX(m.idPaIndicador.version) FROM PaIndicadorSeg m WHERE m.idPaIndicador.idPaIndicador = :idPaIndicador)")
    List<PaIndicadorAnualizaSeg> obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimiento(
            @Param("idPaIndicador") Long idPaIndicador);

    /**
     * Metodo que permite obtener la anualizacion del indicador por año e indicador
     *
     * @param idPaIndicador Long que contiene el id del pa del inficador para filtrar la consulta
     * @param vigencia      Long que representa el año o vigencia por la cual se quiere filtrar
     * @return un objeto de tipo PaIndicadorAnualizaSeg con el unico registro encontrado
     */
    @Query("SELECT pia FROM PaIndicadorAnualizaSeg pia WHERE pia.idPaIndicador.idPaIndicador = :idPaIndicador AND pia.vigencia = :vigencia")
    PaIndicadorAnualizaSeg obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigencia(
            @Param("idPaIndicador") Long idPaIndicador, @Param("vigencia") Long vigencia);

    /**
     * Metodo que permite obtener la anualizacion del indicador por año e indicador
     *
     * @param idPaIndicador Long que contiene el id del pa del inficador para filtrar la consulta
     * @param vigencia      Long que representa el año o vigencia por la cual se quiere filtrar
     * @return un objeto de tipo PaIndicadorAnualizaSeg que contiene la informacion filtrada
     */
    @Query("SELECT pia FROM PaIndicadorAnualizaSeg pia WHERE pia.idPaIndicador.idPaIndicador.idPaIndicador = :idPaIndicador " +
            "AND pia.vigencia = :vigencia " +
            "AND pia.idPaIndicador.idPaIndicador.version = (SELECT MAX(m.idPaIndicador.version) FROM PaIndicadorSeg m WHERE m.idPaIndicador.idPaIndicador = :idPaIndicador)")
    List<PaIndicadorAnualizaSeg> obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigenciaList(
            @Param("idPaIndicador") Long idPaIndicador, @Param("vigencia") Long vigencia);

    /**
     * Metodo que permite obtener Pa Ind Seguimiento Por Id Indicador Y Fecha Reporte
     *
     * @param idPaIndicador Long que contiene el id del pa del inficador para filtrar la consulta
     * @param fechaReporte  String que contiene la fecha del reporte es necesaria para fltrar la consulta
     * @return una lista de tipo PaIndSeguimiento que contiene la informacion filtrada
     */
    @Query("SELECT pia FROM PaIndSeguimiento pia WHERE pia.idPaIndicador.idPaIndicador.idPaIndicador = :idPaIndicador " +
            "AND pia.idPaIndicador.idPaIndicador.version = (SELECT MAX(m.idPaIndicador.version) FROM PaIndicadorSeg m WHERE m.idPaIndicador.idPaIndicador = :idPaIndicador) " +
            "AND TO_CHAR(pia.fechaReporte,'DD/MM/YYYY') = :fechaReporte")
    List<PaIndSeguimiento> obtenerPaIndSeguimientoPorIdIndicadorYFechaReporte(
            @Param("idPaIndicador") Long idPaIndicador, @Param("fechaReporte") String fechaReporte);

    /**
     * Metodo que elimina la anualizacion de indicador para seguimiento por su ID y version
     *
     * @param idAnualizaInd Long que representa el ID anualizacion a eliminar
     * @param version       Long que representa el ID version a eliminar
     */
    @Transactional
    @Modifying
    @Query("DELETE FROM PaIndicadorAnualizaSeg seg WHERE seg.idAnualizaInd.idAnualizaInd = :idAnualizaInd AND seg.idAnualizaInd.version = :version")
    void eliminarPorIdYVersion(@Param("idAnualizaInd") Long idAnualizaInd, @Param("version") Long version);

    /**
     * Método que consulta una anualización de seguimiento especifica por su ID
     *
     * @param idAnualizaInd ID a consultar
     * @return Registro obtenido
     */
    @Query("SELECT anua FROM PaIndicadorAnualizaSeg anua WHERE anua.idAnualizaInd.idAnualizaInd = :idAnualizaInd " +
            "AND anua.idAnualizaInd.version = (SELECT MAX(w.idAnualizaInd.version) FROM PaIndicadorAnualizaSeg w WHERE w.idAnualizaInd.idAnualizaInd = :idAnualizaInd)")
    PaIndicadorAnualizaSeg obtenerTodosPaIndicadorAnualizaPorId(@Param("idAnualizaInd") Long idAnualizaInd);
}
