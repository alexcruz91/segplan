package co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.LineaDeInversionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import com.fasterxml.jackson.core.JsonProcessingException;

/**
 * Interface que maneja todos los metodos de modificar asociados con linea de
 * inversion
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
public interface ILineaDeInversionModificar {

    /**
     * Metodo que modifica una linea de inversion de la bd
     *
     * @param lineaDeInversionDTO tipo LineaDeInversionDTO del objeto que se desea modificar el estado
     * @return un objeto tipo dto con un codigo y mnesaje de respuesta
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    LineaDeInversionDTO modificarLineaInversion(LineaDeInversionDTO lineaDeInversionDTO) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que modifica estado de linea de inversion en la bd
     *
     * @param id ID a modificar
     * @return un objeto tipo dto con un codigo y mnesaje de respuesta
     * @throws SpddExceptions excepcion general
     */
    LineaDeInversionDTO modificarEstadoLineaInversion(Long id) throws SpddExceptions;
}
