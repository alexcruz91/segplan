package co.gov.sdp.spdd.core.ip.iservice.ippot;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.PotInstrumentoDTO;
import co.gov.sdp.nhspdd.common.dto.PotObraDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotNivelDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotRamaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz  que se encarga de los metodos y servicios para registrar IIPPotI
 *
 * @author Bryan Muños
 * @version 1.0 11/09/2020
 */
public interface IIPPotIRegistrarService {

    /**
     * registrar POT
     *
     * @param peticion objeto de tipo PotDTO con la informacion a guardar
     * @return un objeto de tipo PotDTO con la informacion guardada
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PotDTO registrarPot(PotDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * registrar rama pot
     *
     * @param peticion objeto de tipo PotRamaDTO con la informacion a guardar
     * @return un objeto de tipo PotRamaDTO con la informacion guardada
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PotRamaDTO registrarRamaPot(PotRamaDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * registrar nivel POT
     *
     * @param peticion objeto de tipo PotNivelDTO con la informacion a guardar
     * @return un objeto de tipo PotNivelDTO con la informacion guardada
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PotNivelDTO registrarPotNivel(PotNivelDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para registrar una PotObra
     *
     * @param peticion objeto de tipo PotObraDTO con la informacion a guardar
     * @return un objeto de tipo PotObraDTO con la informacion guardada
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PotObraDTO registrarPotObra(PotObraDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para guardar una potInstrumento
     *
     * @param peticion objeto de tipo PotInstrumentoDTO con la informacion a guardar.
     * @return un objeto de tipo PotInstrumentoDTO con la informacion guardada
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PotInstrumentoDTO registrarPotInstrumento(PotInstrumentoDTO peticion) throws SpddExceptions, JsonProcessingException;


}
