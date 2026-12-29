package co.gov.sdp.spdd.core.pa.iservice.pareprogramacion;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiDesagregacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEquipamentoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEtarioAnualDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEtarioDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEtarioGrupoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPoliticaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPotObraDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPotObraInstrDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiTransvDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActividadAsociadaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaTareaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Iterface que contiene la declaracion de metodos de eliminar del servicio de
 * PA - reprogramacion
 *
 * @author eleal@sumset.com
 * @version 1.0 13/01/2020
 */
public interface IPAReprogramacionEliminarService {

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * eliminar un PaActUbiEtario por su id en el cap de reprogramacion
     *
     * @param idUbiEtario    Long que representa el identificador del registro a eliminar
     * @param idProyInv      Long que contiene el id del proyecto inversion para filtrar la consulta
     * @param tipoPlanAccion String que contiene el tipo de plan de accion para filtrar la consulta
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiEtarioDTO eliminarPaActUbiEtarioReprogramacion(Long idUbiEtario, Long idProyInv, String tipoPlanAccion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para eliminar
     * un PaIndicadorAnualiza por su id en el cap de reprogramacion
     *
     * @param idPaIndicador    ID indicador a eliminar
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param codEntidad       String que contiene el codigo de la entidad para filtrar la consulta
     * @param tipoPlanAccion   String que contiene el tipo de plan de accion para filtrar la consulta
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    RespuestaDTO eliminarPaIndicadorAnualizarReprogramacion(Long idPaIndicador, Long idPlanDesarrollo, String codEntidad, String tipoPlanAccion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para eliminar la
     * una PaActividadAsocidad en reprogramacion
     *
     * @param idPaActividad Long que representa el identificador de la actividad asociada a PA
     * @return respuesta obtenida un objeto de tipo PaActividadAsociadaDTO con la información correspondiente
     * @throws SpddExceptions excepcion general
     */
    PaActividadAsociadaDTO eliminarPaActividadAsociadaReprogramacion(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * eliminar un PaActUbiDesagregacion en reprogramción
     *
     * @param idDesagrega   ID a eliminar
     * @param idPaUbicacion ubicacion a filtrar
     * @return respuesta obtenida un objeto de tipo PaActUbiDesagregacionDTO con la información correspondiente
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiDesagregacionDTO eliminarPaActUbiDesagregacionReprogramacion(Long idDesagrega, Long idPaUbicacion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para eliminar las anualizaciones de un grupo
     * Etario en reprogramación
     *
     * @param peticion DTO con datos necesarios a eliminar
     * @return respuesta obtenida un objeto de tipo PaActUbiEtarioDTO con la información necesaria
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiEtarioAnualDTO eliminarAnualizacionGrupoEtarioReprogramacion(PaActUbiEtarioAnualDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y appCore para eliminar un grupo/condición o sector
     * asociado a una ubicación en reprogramación
     *
     * @param peticion un PaActUbiEtarioGrupoDTO con los datos necesarios
     * @return respuesta obtenida un objeto de tipo PaActUbiEtarioGrupoDTO con la información correspondiente
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiEtarioGrupoDTO eliminarGSCSPoblacionReprogramacion(PaActUbiEtarioGrupoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y appCore para eliminar un tema transversal
     * asociado a una ubicación en reprogramación
     *
     * @param idUbiTransv         Long que que representa el identificador del tema
     * @param idPaUbicacion       Long que representa el identificador de la ubicación
     * @param idProyInv           ID proyecto inversion a filtrar
     * @param idPlanAccion        modulo plan de accion
     * @param planificacionActual ID planificación actual para detectar si el registro se creó en dicha planificación
     * @return respuesta obtenida un objeto PaActUbiTransvDTO con la información correspondiente
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiTransvDTO eliminarPaActUbiTransv(Long idUbiTransv, Long idPaUbicacion, Long idProyInv, String idPlanAccion, Long planificacionActual) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para eliminar una obra pot
     * asociado a una ubicación
     *
     * @param idUbiObra           Long que representa el identificador de la obra POT asociada
     * @param idPaUbicacion       Long que representa el identificador de la ubicación
     * @param idProyInv           ID proyecto inversion a filtrar
     * @param idPlanAccion        modulo plan de accion
     * @param planificacionActual ID planificación actual para detectar si el registro se creó en dicha planificación
     * @return respuesta obtenida un objeto de tipo PaActUbiPotObraDTO con la información necesaria
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiPotObraDTO eliminarPaActUbiPotObraRepo(
            Long idUbiObra, Long idPaUbicacion, Long idProyInv, String idPlanAccion,
            Long planificacionActual) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appDAta y el appCore para eliminar un instrumento pot
     * asociado a una ubicación
     *
     * @param idPotInstr          Long que representa el identificador del instrumento a eliminar
     * @param idPaUbicacion       Long que representa el identificador de la ubicación
     * @param idProyInv           ID proyecto inversion a filtrar
     * @param idPlanAccion        modulo plan de accion
     * @param planificacionActual ID planificación actual para detectar si el registro se creó en dicha planificación
     * @return respuesta obtenida un objeto de tipo PaActUbiPotObraInstrDTO con la información correspondiente
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiPotObraInstrDTO eliminarPaActUbiPotObraInstr(
            Long idPotInstr, Long idPaUbicacion, Long idProyInv, String idPlanAccion, Long planificacionActual)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appDAta y el appCore para eliminar una
     * politica pública asociada a una ubicación
     *
     * @param idPaActUbiPolitica  Long que representa el identificador de la politica pública
     * @param idPaUbicacion       Long que representa el identificador de la ubicación
     * @param idProyInv           ID proyecto inversion a filtrar
     * @param idTipoPlanAccion    modulo plan de accion
     * @param planificacionActual ID planificación actual para detectar si el registro se creó en dicha planificación
     * @return respuesta obtenida un objeto de tipo PaActUbiPoliticaDTO con la información correspondiente
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiPoliticaDTO eliminarPaActUbiPolitica(Long idPaActUbiPolitica, Long idPaUbicacion, Long idProyInv, String idTipoPlanAccion, Long planificacionActual)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para eliminar un instrumento
     * asociado a una ubicación
     *
     * @param idUbiEquip          Long que representa el identificador del equipamento
     * @param idPaUbicacion       Long que representa el identificador de la ubicación
     * @param idProyInv           ID proyecto inversion a filtrar
     * @param idPlanAccion        modulo plan de accion
     * @param planificacionActual ID planificación actual para detectar si el registro se creó en dicha planificación
     * @return respuesta obtenida un objeto de tipo
     * @throws SpddExceptions          excepcion general PaActUbiEquipamentoDTO con la información necesaria
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiEquipamentoDTO eliminarPaActUbiEquipamento(Long idUbiEquip, Long idPaUbicacion, Long idProyInv, String idPlanAccion, Long planificacionActual) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo para eliminar un cronograma tarea
     *
     * @param id           ID a eliminar
     * @param idPlanaccion modulo plan de accion
     * @param idProyInv    ID proyecto inversion a filtrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaCronogramaTareaDTO eliminarCronogramaTarea(Long id, Long idProyInv, String idPlanaccion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * eliminar todos los temas transversales por ubicación
     *
     * @param idUbicacion  Long que representa el identificador de la ubicación
     * @param idPlanAccion modulo plan de accion
     * @param idProyInv    ID proyecto inversion a filtrar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    PaActUbiTransvDTO eliminarTodosTemasTransversalesPorUbicacion(Long idUbicacion, Long idProyInv, String idPlanAccion) throws SpddExceptions;
}
