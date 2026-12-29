package co.gov.sdp.spdd.core.pa.iservice.paubicacion;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbicacionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Iterface que contiene la declaracion de metodos de consultar del servicio modificar IPA ubicacion
 *
 * @author Nicolas Zuluaga
 * @version 1.0 04/02/2021
 */
public interface IPAUbicacionModificarService {

    /**
     * Metodo que permite modificar un registro PaActUbicacion y sus asociaciones
     * a las tablas GEO
     *
     * @param peticion objeto de tipo PaActUbicacionDTO que contiene la informacion a modificar
     * @return un objeto de tipo PaActUbicacionDTO que contiene una respuesta de exito con la informacion guardada o un mensaje de fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PaActUbicacionDTO modificarPaActUbicacion(PaActUbicacionDTO peticion) throws SpddExceptions, JsonProcessingException;
}
