package co.gov.sdp.spdd.core.pa.iservice.papoai;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPOAIDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPOAIGlobalDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaPOAIProyectoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que contiene la declaración de metodos de registrar del servicio de
 * PA
 *
 * @author Juan David Trujillo
 * @version 1.0 24/11/2020
 */
public interface IPaPOAIRegistrarService {

    /**
     * Metodo que permite registrar un PaAfsPOAI
     *
     * @param peticion DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     */
    PaAfsPOAIDTO registrarPaAfsPOAI(PaAfsPOAIDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite copiar la versión POAI
     *
     * @param peticion DTO con datos a copiar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    RespuestaDTO copiarVersionPOAI(BpProyectoInversionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * registrar un PaPOAIProyecto
     *
     * @param peticion DTO con datos a filtrar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obteneridPaPOAIProyecto(PaPOAIProyectoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener un PaAfsPOAIGlobal por plan de desarrollo,
     * vigencia y codigo entidad
     *
     * @param peticion DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     */
    PaAfsPOAIGlobalDTO registrarPaAfsPOAIGlobal(PaAfsPOAIGlobalDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para cambiar
     * el estado PaPOaiProyecto
     *
     * @param peticion DTO con datos para hacer el cambio
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    PaPOAIProyectoDTO cambiarEstadoPaPOAIProyecto(PaPOAIProyectoDTO peticion) throws SpddExceptions;

}
