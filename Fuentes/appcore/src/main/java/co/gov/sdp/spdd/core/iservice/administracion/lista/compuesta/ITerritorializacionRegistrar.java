package co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.TerritorializacionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que maneja los meotodos de registrar asociados a territorializacion
 *
 * @author Bryan Munoz
 * @version 1.0 23/05/2020
 */
public interface ITerritorializacionRegistrar {

    /**
     * Metodo que permite registrar una territorializacion en la bd
     *
     * @param territorializacionDTO campos a ingresar en la bd
     * @return un objeto tipo dto con un codigo y mensaje de respuesta
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    TerritorializacionDTO registrarTerritorializacion(TerritorializacionDTO territorializacionDTO)
            throws SpddExceptions, JsonProcessingException;
}
