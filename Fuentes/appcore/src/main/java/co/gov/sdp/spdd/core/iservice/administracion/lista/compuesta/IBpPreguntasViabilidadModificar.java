package co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.bp.BpPreguntasViabilidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz que contiene los servicios y metodos para Modificar Preguntas Viabilidad IBp
 *
 * @author Nicolas Zuluaga
 * @version 1.0 01/08/2020
 */
public interface IBpPreguntasViabilidadModificar {

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para modficar un BpPreguntaViablidad en la BD
     *
     * @param bpPreguntasViabilidadDTO objeto de tipo BpPreguntasViabilidadDTO con la informacion a modificar
     * @return un objeto de tipo BpPreguntasViabilidadDTO con la informacion modificada
     * @throws SpddExceptions excepcion general
     */
    BpPreguntasViabilidadDTO modificarBpPreguntasViabilidadDTO(BpPreguntasViabilidadDTO bpPreguntasViabilidadDTO) throws SpddExceptions;

}
