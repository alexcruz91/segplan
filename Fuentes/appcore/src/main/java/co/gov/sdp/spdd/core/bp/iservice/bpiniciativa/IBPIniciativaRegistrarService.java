package co.gov.sdp.spdd.core.bp.iservice.bpiniciativa;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaCiudadanaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que contiene todos los metodos de registro asociados a una
 * iniciativa
 *
 * @author Pedro Pabon
 * @version 1.0 14/07/2022
 */
public interface IBPIniciativaRegistrarService {

    /**
     * Metodo que registra una iniciativa ciudadana con sus tablas intermedias
     * asociadas: grupos estarios y ubicaciones
     *
     * @param peticion contiene informacion de la iniciativa ciudadana y sus tablas
     *                 intermedias
     * @return un dto con una respuesta de exito o fracaso BpIniciativaCiudadanaDTO
     * @throws SpddExceptions          excepcion que se puede dar si el metodo falla a nivel
     *                                 funcional
     * @throws JsonProcessingException excepcion JsonProcessingException
     */
    BpIniciativaCiudadanaDTO guardarIniciativaCiudadana(BpIniciativaCiudadanaDTO peticion)
            throws SpddExceptions, JsonProcessingException;
}
