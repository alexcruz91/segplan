package co.gov.sdp.spdd.core.pa.icontroller.pareprogramacion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import com.fasterxml.jackson.core.JsonProcessingException;

/**
 * Interface del controlador que expone los servicios al cliente del módulo PA -
 * reprogramacion
 *
 * @author Freddy sabogal
 * @version 1.0 22/02/2020
 */
public interface IPAReprogramacionController {

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * eliminar un PaActUbiEtario por su id en el cap de reprogramacion
     *
     * @param idUbiEtario    Long que representa el identificador del registro a eliminar
     * @param idProyInv      Long que contiene el od del royecto inversion para filtrar la eliminacion
     * @param tipoPlanAccion String que contiene el tipo de plan de accion para filtrar la eliminacion
     * @return resultado eliminacion
     */
    PaActUbiEtarioDTO eliminarPaActUbiEtarioReprogramacion(Long idUbiEtario, Long idProyInv, String tipoPlanAccion);

    /**
     * Metodo que permite comunicacin entre el appData y appCore para obrener
     * PaActUbiDesagregacionDTO por su idDesagreag y vigencai
     *
     * @param idDesagrega Long que representa el identificador del registro a buscar
     * @param vigencia    Long vigencia que es seleccionada
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPaActUbiDesagregacionPorId(Long idDesagrega, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite almacenar un PaIndicadorAnualiza en la base de datos
     *
     * @param peticion DTO con datos a registrar
     * @return Respuesta obtenida
     */
    GenericoDTO guardarPaIndicadorAnualizaReprogramacion(PaIndicadorAnualizaDTO peticion);

    /**
     * Metodo que permite consultar los indicadores de la estructura de un pdd
     *
     * @param peticion DTO con datos a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerIndicadorPDDReprogramacion(PaIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite eliminar un PaIndicadorAnualiza de la base de datos
     *
     * @param idPaIndicador    ID indicador a filtrar
     * @param tipoPlanAccion   tipo plan accion donde se ejecuta el metodo
     * @param idPlanDesarrollo ID plan a filtrar
     * @param codEntidad       codigo de entidad a filtrar
     * @return respuesta obtenida
     */
    RespuestaDTO eliminarPAIndicadorAnualizaReprogramacion(Long idPaIndicador, Long idPlanDesarrollo, String codEntidad, String tipoPlanAccion);

    /**
     * Metodo que permite obtener las actividades asociadas a pa por medio del
     * proyecto de inversión
     *
     * @param idProyInv              Long que representa el identificador del proyecto de
     *                               inversión
     * @param idPlanAperturaAnterior ID historico planificacion a filtrar
     * @return un objeto de tipo GenericoDTO con las actividades asociadas a pa
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarActividadesAsociadasPorProyInversionSeguimiento(Long idProyInv, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite modificar un paIndicador
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaIndicadorDTO modificarPaIndicadorReprogramacion(PaIndicadorDTO peticion) throws JsonProcessingException;

    /**
     * Metodo que permite eliminar PaActUbiDesagregacion
     *
     * @param idDesagrega   ID a eliminar
     * @param idPaUbicacion ID ubicacion a filtrar
     * @return un objeto de tipo PaActUbiDesagregacionDTO con la información
     * correspondiente
     * @throws SpddExceptions excepcion general
     */
    PaActUbiDesagregacionDTO eliminarPaActUbiDesagregacionReprogramacion(Long idDesagrega, Long idPaUbicacion)
            throws SpddExceptions;

    /**
     * Metodo que permite copiar un PddMpIndicadorEntidad a un PaIndicador en el
     * modulo de reprogramacion
     *
     * @param peticion DTO con datos a copiar
     * @return respuesta obtenida
     */
    GenericoDTO copiarPddMpIndicadorEntidadToPaIndicadorReprogramacion(PaIndicadorDTO peticion);

    /**
     * Metodo que permite consultar los PaIndicador por los filtros de un campo
     *
     * @param peticion ID indicador a filtrar
     * @return resultados obtenidos
     */
    GenericoDTO consultarPaIndicadorfiltradoPorCampoReprogramacion(PaIndicadorDTO peticion);

    /**
     * Metodo que permite consultar la sumatoria de las magnitudes de un indicador
     * AL por el id de PaIndicador
     *
     * @param peticion DTO con datos para consulta
     * @return resultados obtenidos
     */
    GenericoDTO consultarSumatoriaDeMagnitudesDeIndicadorALPorIdPaIndicadorReprogramacion(
            PaIndicadorDTO peticion);

    /**
     * Metodo que permite eliminar las anualizaciones del grupo etario en
     * repgromacion
     *
     * @param peticion DTO con datos necesarios para eliminar
     * @return un objeto PaActUbiEtarioDTO con la información correspondiente
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiEtarioAnualDTO eliminarAnualizacionGrupoEtarioReprogramacion(PaActUbiEtarioAnualDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite eliminar las condiciones grupos o sectores asociados en
     * plan de acción reprogramación
     *
     * @param peticion un objeto de tipo PaActUbiEtarioGrupoDTO con la información
     *                 necesaria
     * @return un objeto de tipo PaActUbiEtarioGrupoDTO con la información
     * correspondiente
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiEtarioGrupoDTO eliminarGSCSPoblacionReprogramacion(PaActUbiEtarioGrupoDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite eliminar un tema transversal asociado a una ubicación
     *
     * @param idUbiTransv         Long que representa el identificador del tema
     *                            transversal
     * @param idPaUbicacion       Long que representa el identificador de la ubicación
     * @param idProyInv           ID proyecto inversion a filtrar
     * @param idPlanAccion        Modulo de plan de accion donde se ejecuta el metodo
     * @param planificacionActual ID planificación actual para detectar si el registro se creó en dicha planificación
     * @return un objeto de tipo PaActUbiTransvDTO con información correspondiente
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiTransvDTO eliminarPaActUbiTransv(Long idUbiTransv, Long idPaUbicacion, Long idProyInv, String idPlanAccion, Long planificacionActual)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite consultar un PaIndicador por su id
     *
     * @param idPaIndicador Long que contiene el id del pa del inficador para filtrar la consulta
     * @return objeto de tipo PaIndicadorDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general
     */
    PaIndicadorDTO obtenerPaIndicadorPorIdReprogramacion(Long idPaIndicador) throws SpddExceptions;

    /**
     * Metodo para eliminar una obra pot asociado a una ubicación
     *
     * @param idUbiObra           Long que representa el identificador de la obra POT
     *                            asociada
     * @param idPaUbicacion       Long que representa el identificador de la ubicación
     * @param idProyInv           ID proyecto inversion a filtrar
     * @param idPlanAccion        Modulo de plan de accion donde se ejecuta el metodo
     * @param planificacionActual ID planificación actual para detectar si el registro se creó en dicha planificación
     * @return un objeto de tipo PaActUbiPotObraDTO con la información necesaria
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiPotObraDTO eliminarPaActUbiPotObraRepo(
            Long idUbiObra, Long idPaUbicacion, Long idProyInv, String idPlanAccion, Long planificacionActual)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite eliminar un instrumento pot asociado a una ubicación
     *
     * @param idPotInstr          Long que representa el identificador del instrumento a
     *                            eliminar
     * @param idPaUbicacion       Long que representa el identificador de la ubicación
     * @param idProyInv           ID proyecto inversion a filtrar
     * @param idPlanAccion        Modulo de plan de accion donde se ejecuta el metodo
     * @param planificacionActual ID planificación actual para detectar si el registro se creó en dicha planificación
     * @return un objeto de tipo PaActUbiPotObraInstrDTO con la información
     * correspondiente
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiPotObraInstrDTO eliminarPaActUbiPotObraInstr(
            Long idPotInstr, Long idPaUbicacion, Long idProyInv, String idPlanAccion, Long planificacionActual)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite eliminar una politica pública asociada a una ubicación
     *
     * @param idPaActUbiPolitica  Long que representa el identificador de la politica
     *                            pública
     * @param idPaUbicacion       Long que representa el identificador de la
     *                            ubicación
     * @param idProyInv           ID proyecto inversion a filtrar
     * @param tipoPlanAccion      Modulo de plan de accion donde se ejecuta el metodo
     * @param planificacionActual ID planificación actual para detectar si el registro se creó en dicha planificación
     * @return un objeto de tipo PaActUbiPoliticaDTO con la información
     * correspondiente
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiPoliticaDTO eliminarPaActUbiPolitica(
            Long idPaActUbiPolitica, Long idPaUbicacion, Long idProyInv, String tipoPlanAccion, Long planificacionActual)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permit
     *
     * @param idUbiEquip          ID equipamiento a eliminar
     * @param idPaUbicacion       ID ubicacion a filtrar
     * @param idPoryInv           ID proyecto inversion a filtrar
     * @param idPlanAccion        Modulo de plan de accion donde se ejecuta el metodo
     * @param planificacionActual ID planificación actual para detectar si el registro se creó en dicha planificación
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PaActUbiEquipamentoDTO eliminarPaActUbiEquipamento(Long idUbiEquip, Long idPaUbicacion, Long idPoryInv, String idPlanAccion, Long planificacionActual)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que registra un cronograma
     *
     * @param peticion DTO con datos a registrar
     * @return respuesta obtenida
     */
    PaCronogramaTareaDTO registrarCronogramaTarea(PaCronogramaTareaDTO peticion);

    /**
     * Metodo para eliminar un cronograma tarea
     *
     * @param id           ID registro a eliminar
     * @param idProyInv    ID proyecto inversion a filtrar
     * @param idPlanaccion Modulo de plan de accion donde se ejecuta el metodo
     * @return respuesta obtenida
     */
    PaCronogramaTareaDTO eliminarCronogramaTarea(Long id, Long idProyInv, String idPlanaccion);

    /**
     * Registra una programacion de cronograma
     *
     * @param peticion DTO con datos a guardar
     * @return respuesta obtenida
     */
    PaCronogramaProgramaDTO registrarPaCronogramaPrograma(PaCronogramaProgramaDTO peticion);

    /**
     * Consulta las programaciones asociadas a una tarea
     *
     * @param idTarea                ID tarea a filtrar
     * @param idPlanAperturaAnterior ID historico planificacion a filtrar
     * @return resultados obtenidos
     */
    PaCronogramaProgramaDTO consultarTodosPaCronogramaProgramaPorIdTarea(Long idTarea, Long idPlanAperturaAnterior);

    /**
     * Metodo que permite eliminar todos los temas transversales asociados a una
     * ubicación
     *
     * @param idUbicacion  Long que representa el identificador de la ubicación
     * @param idProyInv    ID proyecto inversion a filtrar
     * @param idPlanAccion Modulo de plan de accion donde se ejecuta el metodo
     * @return un objetod de tipo PaActUbiTransvDTO con la información
     * correspondiente
     */
    PaActUbiTransvDTO eliminarTodosTemasTransversalesPorUbicacion(Long idUbicacion, Long idProyInv, String idPlanAccion);

    /**
     * Obtiene el total de ponderacion de las tareas asociadas a un proyecto y vigencia
     *
     * @param idProyInversion        ID proyecto inversion a filtrar
     * @param vigencia               vigencia a filtrar
     * @param idPlanAperturaAnterior ID historico planificacion a filtrar
     * @return resultados obtenidos
     */
    GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionVigencia(
            Long idProyInversion, Long vigencia, Long idPlanAperturaAnterior);

    /**
     * Obtiene las ponderaciones de las tareas desagregadas
     *
     * @param idProyInversion ID proyecto inversion a filtrar
     * @param vigencia        vigencia a filtrar
     * @param idTipoTarea     tipo de tarea a filtrar
     * @param idLsEstadoTarea estado de la tarea a filtrar
     * @return resultados obtenidos
     */
    GenericoDTO obtenerPonderacionDeTareasDesagregar(Long idProyInversion, Long vigencia, Long idTipoTarea,
                                                     Long idLsEstadoTarea);

    /**
     * Método que me permite consultar una tarea de cronograma por id del padre
     *
     * @param idTareaPadre           ID tarea padre a filtrar
     * @param idPlanAperturaAnterior ID historico planificacion a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTareaPorTareaPadre(Long idTareaPadre, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Método que me permite modificar una tarea de un cronograma
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     */
    PaCronogramaTareaDTO modificarCronogramaTarea(PaCronogramaTareaDTO peticion);

    /**
     * Metodo que permite obtener el total de recursos distribuidos por proyecto.
     * Reservas
     *
     * @param idProyInversion ID proyecto inversion a filtrar
     * @param vigencia        Vigencia para obtener recursos de vigencias anteriores
     * @return resultado obtenido
     */
    PaActUbiDesagregacionDTO obtenerTotalRecursosDistribuidoReservas(Long idProyInversion, Long vigencia);


}
