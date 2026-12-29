package co.gov.sdp.spdd.core.pa.iservice.paubicacion;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbicacionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Iterface que contiene la declaracion de metodos de consultar del servicio eliminar IPA ubicacion
 *
 * @author Nicolas Zuluaga
 * @version 1.0 04/02/2021
 */
public interface IPAUbicacionEliminarService {

    /**
     * Metodo que permite eliminar una ubicacion sin asociaciones a partir de su id
     *
     * @param id Long que contiene el id de la ubicacion a eliminar
     * @return un dto que contiene un mensaje de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    GenericoDTO eliminarUbicacionDeActividad(Long id) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite eliminar todas las asociaciones a las tablas
     * GEO de una actividad
     *
     * @param paActUbicacionDTO un objeto de tipo PaActUbicacionDTO que contiene la informacion de las asociadas a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void eliminarAsociacionesGEO(PaActUbicacionDTO paActUbicacionDTO) throws SpddExceptions;
}
