package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.spdd.data.model.pa.seguimiento.PaIndicadorSeg;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Interface repo que esta relacionado al Pa Indicador Seg que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 *
 * @author Freddy Sabogal
 * @version 1.0 15/10/21
 */
@Repository
public interface IPaIndicadorSegRepo extends CrudRepository<PaIndicadorSeg, Long> {

    /**
     * Metodo que obtiene el max(version)
     *
     * @param idPaIndicador Long que representa el ID indicador a buscar
     * @return Long con el maximo obtenido
     */
    @Query("SELECT MAX(m.idPaIndicador.version) FROM PaIndicadorSeg m WHERE m.idPaIndicador.idPaIndicador = :idPaIndicador")
    Long obtenerMaxVersionPorId(@Param("idPaIndicador") Long idPaIndicador);

    /**
     * Metodo que permite obtener el indicador por ID y maxima versión
     *
     * @param idPaIndicador Long que contiene el id del pa del inficador para filtrar la consulta
     * @return un objeto de tipo indicador PaIndicadorSeg con el seg encontrado
     */
    @Query("SELECT ind FROM PaIndicadorSeg ind WHERE ind.idPaIndicador.idPaIndicador = :idPaIndicador " +
            "AND ind.idPaIndicador.version = (SELECT MAX(m.idPaIndicador.version) FROM PaIndicadorSeg m WHERE m.idPaIndicador.idPaIndicador = :idPaIndicador)")
    PaIndicadorSeg obtenerPorId(@Param("idPaIndicador") Long idPaIndicador);
}
