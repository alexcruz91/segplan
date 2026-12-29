package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.PotInstrumentoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PotInstrumento;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado al Pot Instrumento que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
public interface IPotInstrumentoServiceRepo extends IOperacionesBasicasFacade<PotInstrumento, Long>, Serializable {

    /**
     * Metodo que pemite obtener todos los PotIntrumento filtrados y paginados
     * @param potInstrumentoDTO Objeto de tipo PotInstrumentoDTO con la informacion para filtar
     * @param inicio            Long que representa la pagina de inicio para el paginado
     * @param limite            Integer que representa el liminte de registros para el paginado
     * @return un objeto de tipo FiltroDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    FiltroDTO obtenerTodosFiltrado(PotInstrumentoDTO potInstrumentoDTO, Long inicio, Integer limite) throws SpddExceptions;

    /**
     * Metodo que permite obtener un PotInstrumento por el codigo y por identificador del pot
     * @param codigo Long que representa el codigo del PotInstrumento
     * @param idPot  Long que representa el identificador del pot
     * @return un objeto de tipo PotInstrumento con la informacion correspondiente
     */
    PotInstrumento obtenerPorCodigoYIdPot(Long codigo, Long idPot);

    /**
     * Metodo que permite obtener todos los PotInstrumento correspondientes al POT en estado vigente
     * @param estadoPot String que representa el estado del POT
     * @return una lista de PotInstrumento con la informacion correspondiente
     */
    List<PotInstrumento> obtenerTodosDePotPorEstado(String estadoPot);

}
