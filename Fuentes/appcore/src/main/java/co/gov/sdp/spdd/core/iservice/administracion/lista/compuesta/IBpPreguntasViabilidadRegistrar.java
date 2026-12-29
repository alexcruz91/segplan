package co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.bp.BpPreguntasViabilidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz que contiene los servicios y metodos para Registrar Preguntas Viabilidad IBp
 *
 * @author Nicolas Zuluaga
 * @version 1.0 01/08/2020
 */
public interface IBpPreguntasViabilidadRegistrar {

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar un BpPreguntaViablidad en la BD
     *
     * @param peticion objeto de tipo BpPreguntasViabilidadDTO con la informacion a guardar
     * @return un objeto de tipo BpPreguntasViabilidadDTO con la informacion guardada
     * @throws SpddExceptions excepcion general
     */
    BpPreguntasViabilidadDTO registrarBpPreguntasViabilidadDTO(BpPreguntasViabilidadDTO peticion) throws SpddExceptions;
}
