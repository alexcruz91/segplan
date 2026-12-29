package co.gov.sdp.spdd.data.irepositorio.pa;

import java.util.List;

import co.gov.sdp.spdd.data.model.pa.PaIndSeguimiento;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaIndicadorAnualizaSeg;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaIndicadorAnualiza;

/**
 * Interface repo que esta relacionado al Pa Indicador Anualiza que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Nicolas Zuluaga
 * @version 1.0 15/10/20
 */
@Repository
public interface IPaIndicadorAnualizaRepo extends CrudRepository<PaIndicadorAnualiza, Long> {

    /**
     * Metodo que permite obtener todos los PaIndicadorAnualiza por idPaIndicador
     * @param idPaIndicador Long que contiene el id Pa Indicador que sirve para filtrar la consulta
     * @return una lista de tipo PaIndicadorAnualiza que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT pia FROM PaIndicadorAnualiza pia WHERE pia.idPaIndicador.idPaIndicador = :idPaIndicador ORDER BY pia.vigencia ASC")
    public List<PaIndicadorAnualiza> obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(
            @Param("idPaIndicador") Long idPaIndicador) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los PaIndicadorAnualizaSeg por idPaIndicador con base en la nueva tabla para Seguimiento
     * @param idPaIndicador Long que contiene el id del pa del inficador para filtrar la consulta
     * @return una lista de tipo PaIndicadorAnualizaSeg que contiene la informacion filtrada
     */
    @Query("SELECT pia FROM PaIndicadorAnualizaSeg pia WHERE pia.idPaIndicador.idPaIndicador.idPaIndicador = :idPaIndicador " +
            "AND pia.idAnualizaInd.version = (SELECT MAX(m.idPaIndicador.version) FROM PaIndicadorSeg m WHERE m.idPaIndicador.idPaIndicador = :idPaIndicador) " +
            "ORDER BY pia.vigencia")
    List<PaIndicadorAnualizaSeg> obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimiento(
            @Param("idPaIndicador") Long idPaIndicador);

    /**
     * Metodo que permite obtener la anualizacion del indicador por año e indicador
     * @param idPaIndicador Long que contiene el id Pa Indicador que sirve para filtrar la consulta
     * @param vigencia      Long que representa el año o vigencia por la cual se quiere filtrar
     * @return un objeto de tipo PaIndicadorAnualiza con el unico registro encontrado
     */
    @Query("SELECT pia FROM PaIndicadorAnualiza pia WHERE pia.idPaIndicador.idPaIndicador = :idPaIndicador AND pia.vigencia = :vigencia")
    PaIndicadorAnualiza obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigencia(
            @Param("idPaIndicador") Long idPaIndicador, @Param("vigencia") Long vigencia);

    /**
     * Metodo que permite obtener la anualizacion del indicador por año e indicador
     *
     * @param idPaIndicador Long que contiene el id del pa del inficador para filtrar la consulta
     * @return un objeto de tipo PaIndicadorAnualizaSeg que contiene la informacion filtrada
     */
    @Query("SELECT pia FROM PaIndicadorAnualizaSeg pia WHERE pia.idPaIndicador.idPaIndicador.idPaIndicador = :idPaIndicador " +
            "AND pia.idPaIndicador.idPaIndicador.version = (SELECT MAX(m.idPaIndicador.version) FROM PaIndicadorSeg m WHERE m.idPaIndicador.idPaIndicador = :idPaIndicador)")
    List<PaIndicadorAnualizaSeg> obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigenciaList(
            @Param("idPaIndicador") Long idPaIndicador);

    /**
     * Metodo que permite obtener Pa Ind Seguimiento Por Id Indicador Y Fecha Reporte
     * @param idPaIndicador Long que contiene el id del pa del inficador para filtrar la consulta
     * @param version  Long que contiene el ID plan validacion a filtrar para la consulta
     * @return una lista de tipo PaIndSeguimiento que contiene la informacion filtrada
     */
    @Query("SELECT pia FROM PaIndSeguimiento pia WHERE pia.idPaIndicador.idPaIndicador.idPaIndicador = :idPaIndicador " +
            "AND pia.idPaIndicador.idPaIndicador.version = (SELECT MAX(m.idPaIndicador.version) FROM PaIndicadorSeg m WHERE m.idPaIndicador.idPaIndicador = :idPaIndicador) " +
            "AND pia.version.idValidacion = :version")
    List<PaIndSeguimiento> obtenerPaIndSeguimientoPorIdIndicadorYVersion(
            @Param("idPaIndicador") Long idPaIndicador, @Param("version") Long version);
}
