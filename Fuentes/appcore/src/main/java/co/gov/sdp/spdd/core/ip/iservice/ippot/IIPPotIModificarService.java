package co.gov.sdp.spdd.core.ip.iservice.ippot;

import co.gov.sdp.nhspdd.common.dto.ip.PotDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotNivelDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotRamaDTO;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.PotInstrumentoDTO;
import co.gov.sdp.nhspdd.common.dto.PotObraDTO;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que tiene todos los metodos a implementar para modificar IIPPotI
 *
 * @author Bryan Muños
 * @version 1.0 24/04/2020
 */
public interface IIPPotIModificarService {

    /**
     * Metodo que permite la comunicación entre el appcore y el data
     * para modificar un plan de ordenamiento territorial
     *
     * @param peticion objeto de potDto:RespuestaDTO que contiene la información
     *                 para modificar
     * @return un objeto de tipo potDto:RespuestaDTO con la información modificada
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PotDTO modificarPot(PotDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para modificar una
     * PotObra
     *
     * @param peticion objeto de tipo PotObraDTO con la informacion a modificar
     * @return un objeto de tipo PotObraDTO con la informacion modificada
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PotObraDTO modificarPotObra(PotObraDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para modificar una
     * potInstrumento
     *
     * @param peticion objeto de tipo PotInstrumentoDTO con la informacion
     *                 a modificar.
     * @return un objeto de tipo PotInstrumentoDTO con la informacion modificada
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PotInstrumentoDTO modificarPotInstrumento(PotInstrumentoDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Modifica un nivel POT
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PotNivelDTO modificarPotNivel(PotNivelDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Cierra un nivel POT
     *
     * @param idNivel ID nivel
     * @param cerrado estado cerrado
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    PotNivelDTO cerrarNIvel(Long idNivel, Long cerrado) throws SpddExceptions;

    /**
     * @param idRama  ID rama a cerrar
     * @param cerrado estado de cierre
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    PotRamaDTO cerrarRama(Long idRama, Long cerrado) throws SpddExceptions;

    /**
     * Metodo que permite modificar Pot Rama
     *
     * @param idRama Long que contiene el id de la rama a modificar
     * @param nombre String que contiene el nombre de la rama a modificar
     * @return objeto de tipo PotRamaDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions excepcion general de Segplan
     */
    PotRamaDTO modificarPotRama(Long idRama, String nombre) throws SpddExceptions;

}
