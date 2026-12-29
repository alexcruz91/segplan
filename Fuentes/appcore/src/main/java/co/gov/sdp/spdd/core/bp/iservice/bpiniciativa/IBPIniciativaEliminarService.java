package co.gov.sdp.spdd.core.bp.iservice.bpiniciativa;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaCiudadanaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz que contiene los metodos y servicios para eliminar iniciativa
 *
 * @author Pedro Pabon
 * @version 1.0 14/07/2022
 */
public interface IBPIniciativaEliminarService {

    /**
     * Elimina la iniciativa ciudadana por ID
     *
     * @param idIniciativa ID de la iniciativa a eliminar
     * @return objeto BpIniciativaCiudadanaDTO
     * @throws SpddExceptions          error SpddExceptions
     * @throws JsonProcessingException error JsonProcessingException
     */
    BpIniciativaCiudadanaDTO eliminarIniciativaCiudadana(Long idIniciativa)
            throws SpddExceptions, JsonProcessingException;
}
