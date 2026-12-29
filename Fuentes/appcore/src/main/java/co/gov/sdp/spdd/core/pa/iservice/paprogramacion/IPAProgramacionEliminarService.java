package co.gov.sdp.spdd.core.pa.iservice.paprogramacion;

import co.gov.sdp.nhspdd.common.dto.pa.*;
import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz que contiene los metodos y servicios para eliminar la Programacion IPa
 *
 * @author Nicolas Zuluaga
 * @version 1.0 14/08/2020
 */

public interface IPAProgramacionEliminarService {

    /**
     * Elimina una desagregacion
     *
     * @param vigenciaOrigen      Vigencia a filtrar
     * @param idProyInv           id proyecto inversion a filtrar
     * @param tipoPlanAccion      tipo plan de accion donde se ejecuta el metodo
     * @param idPlanLocal         ID plan local a filtrar
     * @param planificacionActual ID planificación actual para validar si hay POAI asociado a la misma (Se llena solo con ACTUALIZACION)
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    PaActUbiDesagregaAnuaDTO eliminarPaActUbiDesagregacion(Long vigenciaOrigen, Long idProyInv, String tipoPlanAccion, Long idPlanLocal, Long planificacionActual)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Eliminar grupo etario por id
     *
     * @param idUbiEtario ID grupo etario a eliminar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    PaActUbiEtarioDTO eliminarGrupoEtarioUbicacion(Long idUbiEtario)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para
     * eliminar una actividad asociada
     *
     * @param peticion un objetodo de tipo PaActividadAsociadaDTO con la información
     *                 a eliminar
     * @return un objeto de tipo PaActividadAsociadaDTO con la información
     * correspondiente
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    PaActividadAsociadaDTO eliminarPaActividadaAsociada(PaActividadAsociadaDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Elimina una anualizacion de grupo etario por id
     *
     * @param id id a eliminar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    PaActUbiEtarioDTO eliminarAnualizacionGrupoEtario(Long id) throws SpddExceptions, JsonProcessingException;

    /**
     * Elimina un tema transversal asociado a ubicacion
     *
     * @param idUtransv ID a eliminar
     * @param idProyInv ID proyecto a filtrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    PaActUbiTransvDTO eliminarPaActUbiTransv(Long idUtransv, Long idProyInv) throws SpddExceptions, JsonProcessingException;

    /**
     * Elimina una obra POT asociada
     *
     * @param idUbiPotObra ID a eliminar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    PaActUbiPotObraDTO eliminarPaActUbiPotObra(Long idUbiPotObra) throws SpddExceptions, JsonProcessingException;

    /**
     * Elimina un equipamiento asociado
     *
     * @param idUbiEquip ID a eliminar
     * @param idProyInv  ID proyecto a filtrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    RespuestaDTO eliminarPaActUbiEquipamento(Long idUbiEquip, Long idProyInv) throws SpddExceptions, JsonProcessingException;

    /**
     * Elimina una politica asociada
     *
     * @param idPaActUbiPolitica ID a eliminar
     * @param idProyInv          ID proyecto a filtrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    PaActUbiPoliticaDTO eliminarPaActUbiPolitica(Long idPaActUbiPolitica, Long idProyInv)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite eliminar todas las anualizaciones de un paIndicador por su
     * id
     *
     * @param idPaIndicador    Long ID a eliminar
     * @param idPlanDesarrollo Long ID a del plan de desarrollo que sirve para filtrar la consulta
     * @param codigoEntidad    String que contiene el codigo de la entidad y sirve para filtrar la consulta
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    RespuestaDTO eliminarPaIndicadorAnualizaPorIdPaIndicador(Long idPaIndicador, Long idPlanDesarrollo, String codigoEntidad)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * eliminar un PaActUbiEtario por su id
     *
     * @param idUbiEtario  ID a eliminar
     * @param idProyectInv ID proyecto a filtrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    PaActUbiEtarioDTO eliminarPaActUbiEtario(Long idUbiEtario, Long idProyectInv) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para
     * eliminar un PotInstrumento por su id
     *
     * @param idPotInstr ID a eliminar
     * @param idProyInv  ID proyecto a filtrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    PaActUbiPotObraInstrDTO eliminarPaActUbiPotObraInstr(Long idPotInstr, Long idProyInv)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite elominar un PaActUbiPotObraRepo por su id
     *
     * @param idUbiObra      ID a eliminar
     * @param tipoPlanAccion plan accion donde se ejecuta el metodo
     * @param idProyInv      ID proyecto a filtrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    PaActUbiPotObraDTO eliminarPaActUbiPotObraRepo(Long idUbiObra, Long idProyInv, String tipoPlanAccion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * un eliminar un PaActUbiEtarioAnual por su id
     *
     * @param peticion DTO con datos necesarios a eliminar
     * @return Respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    PaActUbiEtarioAnualDTO eliminarPaActUbiEtarioAnual(PaActUbiEtarioAnualDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * eliminar un GSCS poblacion
     *
     * @param peticion DTO con datos necesarios a eliminar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    PaActUbiEtarioGrupoDTO eliminarGSCSPoblacion(PaActUbiEtarioGrupoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    // ------------------ Programacion - Cronograma ----------------------------//

    /**
     * Metodo para eliminar un cronograma tarea
     *
     * @param id        ID a eliminar
     * @param idProyInv ID proyecto a filtrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    PaCronogramaTareaDTO eliminarCronogramaTarea(Long id, Long idProyInv) throws SpddExceptions, JsonProcessingException;

    // ------------------ Programacion - Cronograma ----------------------------//

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * eliminar todos los temas transversales por ubicación
     *
     * @param idUbicacion Long que representa el identificador de la ubicación
     * @param idProyInv   ID proyecto a filtrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    PaActUbiTransvDTO eliminarTodosTemasTransversalesPorUbicacion(Long idUbicacion, Long idProyInv)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para
     * eliminar una actividad asociada
     *
     * @param peticion un objetodo de tipo PaActividadAsociadaDTO con la información
     *                 a eliminar
     * @return un objeto de tipo PaActividadAsociadaDTO con la información
     * correspondiente
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    PaActUbicacionDTO eliminarPaUbicacionAsociada(PaActUbicacionDTO peticion)
            throws SpddExceptions, JsonProcessingException;
}
