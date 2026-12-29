package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaIndicador;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaIndicadorSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Indicador Seg que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 15/10/2021
 */
public interface IPaIndicadorSegServiceRepo extends IOperacionesBasicasFacade<PaIndicadorSeg, Long>, Serializable {

    /**
     * Metodo que obtiene el max(version)
     * @param idPaIndicador Long que contiene el id del pa del inficador para filtrar la consulta
     * @return Un Long con el maximo obtenido
     */
    Long obtenerMaxVersionPorId(Long idPaIndicador);

    /**
     * Metodo que permite obtener el indicador por ID y maxima versión
     * @param idPaIndicador Long que contiene el id del pa del inficador para filtrar la consulta
     * @return un objeto de tipo indicador PaIndicadorSeg con el seg encontrado
     */
    PaIndicadorSeg obtenerPorId(Long idPaIndicador);
}
