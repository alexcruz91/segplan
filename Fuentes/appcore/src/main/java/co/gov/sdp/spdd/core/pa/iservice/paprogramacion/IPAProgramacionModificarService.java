package co.gov.sdp.spdd.core.pa.iservice.paprogramacion;

import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * Iterface que contiene la declaracion de metodos de modificar del servicio de
 * PA
 *
 * @author Juan David Trujillo Jaramillo
 * @version 1.0 18/08/2020
 */

public interface IPAProgramacionModificarService {

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para
     * actualizar la version del proyecto de inversion asociado a PA
     *
     * @param peticion objeto de tipo PaProyInvAsociadoDTO que contiene la
     *                 informacion del proyecto de inversion asociado para
     *                 actualizar
     * @return un objeto de tipo PaProyInvAsociadoDTO
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    PaProyInvAsociadoDTO actualizarVersionPaProyInvAsociado(PaProyInvAsociadoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite modificar un registro por medio del id
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    PaActUbiEtarioDTO modificarGrupoEtarioAnualizacion(PaActUbiEtarioDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite modificar Pa Act Ubi Etario Grupo Y Anualizaciones Magnitud
     *
     * @param peticion objeto de tipo PaActUbiEtarioGrupoDTO que contiene los campos a modificar
     * @return objeto de tipo PaActUbiEtarioGrupoDTO que contiene los campos modificados
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PaActUbiEtarioGrupoDTO modificarPaActUbiEtarioGrupoYAnualizacionesMagnitud(
            @RequestBody PaActUbiEtarioGrupoDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite modificar el estado de un plan de desarrollo
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */

    PaAfsPlanAperturaDTO modificarEstadoDeUnPlanDeDesarrollo(PaAfsPlanAperturaDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para la
     * modificación de un paIndicador
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    PaIndicadorDTO modificarPaIndicador(PaIndicadorDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para la
     * modificación de la anualización de un PaActUbiEtario
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    PaActUbiEtarioAnualDTO modificarPaActUbiEtarioAnual(PaActUbiEtarioAnualDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para la
     * modificación de la anualización de GSCS
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    PaActUbiEtarioGrupoDTO modificarPaActUbiEtarioGrupo(PaActUbiEtarioGrupoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    // ------------------ Programacion - Cronograma ----------------------------//

    /**
     * Metodo que permite la comunicación entre el appData y el appCorea para
     * moficar en BD la informacion de un PaCronogramaPrograma
     *
     * @param peticion Objeto de tipo PaCronogramaProgramaDTO que contiene la
     *                 informacion a modificar
     * @return un objeto de tipo PaCronogramaProgramaDTO con la informacion
     * modificada
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    PaCronogramaProgramaDTO modificarPaCronogramaPrograma(PaCronogramaProgramaDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    // ------------------ Programacion - Cronograma ----------------------------//

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para agregar
     * la modificación de una inconsistencia
     *
     * @param peticion un objeto de tipo PaInconsistenciaDTO con la información a
     *                 modificar
     * @return un objeto de tipo PaInconsistenciaDTO con la información
     * correspondiente
     * @throws SpddExceptions excepcion general
     */
    PaInconsistenciaDTO modificarJustificacionInconsistencia(PaInconsistenciaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * modificar un PaActUbiDesagregacion
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    PaActUbiDesagregacionDTO modificarPaActUbiDesagregacion(PaActUbiDesagregacionDTO peticion)
            throws SpddExceptions, JsonProcessingException;
}
