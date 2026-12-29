package co.gov.sdp.spdd.core.pa.iservice.seguimiento;

import co.gov.sdp.nhspdd.common.dto.pa.*;
import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Iterface que contiene la declaracion de metodos de modificaion de Seguimiento IPA
 *
 * @author Nicolas Zuluaga
 * @version 1.0 02/02/2021
 */
public interface IPASeguimientoModificarService {

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * modificar un registro de PaActUbiSegMag
     *
     * @param peticion objeto de tipo PaActUbiSegMagDTO con la informacion a
     *                 modificar
     * @return un objeto de tipo PaActUbiSegMagDTO con la informacion modificada
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiSegMagDTO modificarPaActUbiSegMag(PaActUbiSegMagDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para la
     * modificación de un paIndicador en reprogramacion
     *
     * @param peticion DTO con los datos del indicador a modificar
     * @return Indicador modificado
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaIndicadorDTO modificarPaIndicadorSeguimiento(PaIndicadorDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para editar
     * en BD un PaCrpActividadSeg
     *
     * @param peticion DTO con datos a editar
     * @return Registro modificado
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     * @author Juan David Trujillo
     */
    PaCrpActividadSegDTO editarPaCrpActividadSeg(PaCrpActividadSegDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para editar
     * un PaActUbiSegPob
     *
     * @param peticion un objeto de tipo PaActUbiSegPobDTO con la información a
     *                 editar
     * @return un objeto de tipo PaActUbiSegPobDTO con la información editada
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiSegPobDTO editarPaActUbiSegPob(PaActUbiSegPobDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para editar
     * un PaIndSeguimiento
     *
     * @param peticion un objeto de tipo PaIndSeguimientoDTO con la información a
     *                 modificar
     * @return un objeto de tipo PaIndSeguimientoDTO con la información modificada
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaIndSeguimientoDTO modificarPaIndSeguimiento(PaIndSeguimientoDTO peticion)
            throws SpddExceptions, JsonProcessingException;


    /**
     * Metodo que permite modificar la ejecucion de seguimiento de condicion poblacional
     *
     * @param peticion DTO con datos a modificar
     * @return Registro modificado
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiSegCondDTO editarPaActUbiSegCond(PaActUbiSegCondDTO peticion)
            throws SpddExceptions, JsonProcessingException;
}
