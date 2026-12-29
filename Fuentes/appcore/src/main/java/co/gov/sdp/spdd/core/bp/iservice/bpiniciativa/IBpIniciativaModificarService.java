package co.gov.sdp.spdd.core.bp.iservice.bpiniciativa;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaCiudadanaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz que contiene los metodos para modificar la iniciativa
 *
 * @author Pedro Pabon
 * @version 1.0 14/07/2022
 */
public interface IBpIniciativaModificarService {

    /**
     * Modifica una iniciativa ciudadana
     *
     * @param peticion datos a modificar
     * @return iniciativa modificada BpIniciativaCiudadanaDTO
     * @throws SpddExceptions          error SpddExceptions
     * @throws JsonProcessingException error JsonProcessingException
     */
    BpIniciativaCiudadanaDTO modificarIniciativaCiudadana(BpIniciativaCiudadanaDTO peticion)
            throws SpddExceptions, JsonProcessingException;

}
