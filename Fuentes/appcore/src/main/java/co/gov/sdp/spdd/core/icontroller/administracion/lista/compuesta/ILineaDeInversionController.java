package co.gov.sdp.spdd.core.icontroller.administracion.lista.compuesta;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.LineaDeInversionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que maneja los metodos que utilizara el controlador de linea de
 * inversion
 *
 * @author Bryan Munoz
 * @version 1.0 23/05/2020
 */
public interface ILineaDeInversionController {

    /**
     * Metodo que permite registrar una linea de inversion
     *
     * @param lineaDeInversionDTO campos para lograr el registro en la bd
     * @return un objeto tipo dto con un codigo y mensaje de respuesta
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    LineaDeInversionDTO registrarLineaDeInversion(LineaDeInversionDTO lineaDeInversionDTO) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que obtiene todas las lineas de inversion
     *
     * @param peticion dto que contiene la linea de inversion para realizar la consulta
     * @return una lista tipo genericoDTO que contiene las lineas de inversion
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    GenericoDTO obtenerTodos(LineaDeInversionDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite modificar una linea de inversion
     *
     * @param lineaDeInversionDTO campos necesarios para modificar la linea de
     *                            inversion
     * @return un objeto tipo dto con un codigo y mensaje de respuesta
     * @throws SpddExceptions excepcion general de Segplan
     */
    LineaDeInversionDTO modificarLineaDeInversion(LineaDeInversionDTO lineaDeInversionDTO) throws SpddExceptions;

    /**
     * Metodo que permite modificar un estado de linea de inversion
     *
     * @param id tipo Long del objeto que se desea activar o desactivar
     * @return un objeto tipo dto con un codigo y mensaje de respuesta
     * @throws SpddExceptions excepcion general de Segplan
     */
    LineaDeInversionDTO modificarEstadoLineaDeInversion(Long id) throws SpddExceptions;

    /**
     * Metodo que sirve para obtener la linea por sector
     *
     * @param sector String sector el cual sirve para filtrar la consulta
     * @return un dto que contiene la linea filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerLineaPorSector(String sector) throws SpddExceptions;

}
