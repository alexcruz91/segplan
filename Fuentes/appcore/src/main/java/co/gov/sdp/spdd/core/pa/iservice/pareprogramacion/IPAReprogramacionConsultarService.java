package co.gov.sdp.spdd.core.pa.iservice.pareprogramacion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiDesagregacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaProgramaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Iterface que contiene la declaracion de metodos de consultar del servicio de
 * PA - reprogramacion
 *
 * @author eleal@sumset.com
 * @version 1.0 13/01/2020
 */
public interface IPAReprogramacionConsultarService {

    GenericoDTO obtenerPaActUbiDesagregacionPorId(Long idDesagrega, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite consultar los indicadores de la estructura de un pdd
     *
     * @param peticion objeto de tipo PaIndicadorDTO que contiene informacion necesaria para realizar la consutla
     * @return un dto que contiene una lista con los indicadores PDD Reprogramacion filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarIndicadorPDDReprogramacion(PaIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * consultar las actividades asociadas de Pa por medio del proyecto de inversión
     *
     * @param idProyInv              Long que representa el identificador del proyecto de
     *                               inversión
     * @param idPlanAperturaAnterior id del plan de apertuta anterior que sirve para filtrar la consulta
     * @return un genericoDTO con la lista de las actividades Asociadas
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarActividadesAsociadasSeguimientoPorProyecto(Long idProyInv, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Permite obtener un PaIndicador por su id
     *
     * @param idPaIndicador Long que contiene el id Pa Indicador que sirve para filtrar la consulta
     * @return un dto que contiene un listado de PA Indicadores filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaIndicadorDTO obtenerPaIndicadorPorId(Long idPaIndicador) throws SpddExceptions;

    /**
     * Metodo que permite la consulta de un PaIndicador por unos filtros especificos
     *
     * @param peticion un dto que contiene informacion necesaria para filtrar la consulta (Reprogramacion)
     * @return un dto que contiene un listado de los PaIndicadores filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarPaIndicadorFiltradoPorCampoReprogramacion(PaIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la consulta de las magnitudes de un indicador AL
     *
     * @param peticion un dto que contiene informacion necesaria para filtrar la consulta (IdPaIndicadorReprogramacion)
     * @return un dto que contiene un listado de las sumatorias de magnitudes de los indicadores filtradas
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarSumatoriaDeMagnitudesDeIndicadorALPorIdPaIndicadorReprogramacion(PaIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Método que consulta los programas cronograma por idtarea
     *
     * @param idTarea                Long que contiene el id de la tarea para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del plan de apertura anterior que sirve para filtrar la consulta
     * @return un dto que contiene un listado con todos los PA Cronograma de Programa filtrado
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaCronogramaProgramaDTO consultarTodosPaCronogramaProgramaPorIdTarea(Long idTarea, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * @param idProyInversion        long que contiene el id de proyecto inversion para filtrar la consulta
     * @param vigencia               Long que contiene la vigencia para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del plan de apertura anterior para filtrar la consulta
     * @return un dto que contiene la informacion de la ponderacion de tareas filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionVigencia(Long idProyInversion, Long vigencia, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * @param idProyInversion long que contiene el id de proyecto inversion para filtrar la consulta
     * @param vigencia        Long que contiene la vigencia para filtrar la consulta
     * @param idTipoTarea     Long que contiene el id del tipo de tarea para filtrar la consulta
     * @param idLsEstadoTarea Long que contiene el id Ls del estado de la tarea para filtrar la consulta
     * @return un dto que contiene la informacion de la ponderacion de tareas filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPonderacionDeTareasDesagregar(Long idProyInversion, Long vigencia, Long idTipoTarea, Long idLsEstadoTarea) throws SpddExceptions;

    /**
     * Método que me ayuda a consultar el cronograma de tareas por id de tarea padre
     *
     * @param idTareaPadre           Long que contiene el id de la tarea padre para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del plan de apertura anterior para filtrar la consulta
     * @return un dto que contiene la informacion de la tarea
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTareaPorTareaPadre(Long idTareaPadre, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para obtener
     * el total de recursos distribuidos por proyecto. Reservas
     *
     * @param idProyInversion Long que contiene el id del proyecto inversion para filtrar la consulta
     * @param vigencia        Long que contiene la vigencia para filtrar vigencias anteriores
     * @return dto que contiene la informacion del total de recuersos distribuidos en las reservas
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActUbiDesagregacionDTO obtenerTotalRecursosDistribuidoReservas(Long idProyInversion, Long vigencia) throws SpddExceptions;

}
