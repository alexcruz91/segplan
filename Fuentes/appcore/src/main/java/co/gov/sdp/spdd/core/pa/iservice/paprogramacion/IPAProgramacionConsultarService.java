package co.gov.sdp.spdd.core.pa.iservice.paprogramacion;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvActividadDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPmrDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.ParseException;

/**
 * Interfaz que contiene los metodos y servicios para consultar la Programacion IPa
 *
 * @author Nicolas Zuluaga
 * @version 1.0 13/08/2020
 */
public interface IPAProgramacionConsultarService {

    /**
     * Mpetodo que permite consultar todas las anualizaciones de una ubicación
     *
     * @param idPaUbicacion identificador de la ubicación
     * @return resultados obtenidos Una lista con todas las anualizaciones encontradas
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPaActUbiDesagregacionPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los PaActUbiDesagregaAnua por idPaUbicacion y vigOrigen
     *
     * @param peticion DTO con filtros a realizar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionYVigOrigen(PaActUbiDesagregaAnuaDTO peticion)
            throws SpddExceptions;

    /**
     * Método que me permite consultar todas las actividades relacionadas al
     * proyecto de inversión
     *
     * @param idProyInversion ID proyecto inversion a filtrar identificador del proyecto de inversión
     * @return resultados obtenidos Lista con las actividades encontradas
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosBpProyInvActividadPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Método que me permite consultar todas las actividades relacionadas al
     * proyecto de inversión ASOCIADAS A PA
     *
     * @param idProyInversion ID proyecto inversion a filtrar identificador del proyecto de inversión
     * @return resultados obtenidos Lista con las actividades encontradas
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosBpProyInvActividadPorIdProyInversionAsociadasPA(Long idProyInversion) throws SpddExceptions;

    /**
     * Método que me permite consultar todas las actividades asociadas a las
     * actividades que se relacionan con el proyecto de inversión
     *
     * @param idProyInversion        ID proyecto inversion a filtrar identificador del proyecto de inversión
     * @param idPlanAperturaAnterior planificacion historica a filtrar
     * @return resultados obtenidos Lista con las actividades asociadas
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPaActividadAsociadaPorIdProyInversion(Long idProyInversion, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Método que me permite consultar todas las ubicaciones relacionadas a las
     * entidades asociadas
     *
     * @param idPaActividad          identificador de la actividad asociada
     * @param idPlanAperturaAnterior planificacion historica a filtrar
     * @return resultados obtenidos Lista con las ubicaciones
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPaActUbicacionPorIdPaActividad(Long idPaActividad, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Método que me permite consultar la informacion general de la actividad
     * asociada
     *
     * @param peticion DTO con filtros a realizar DTO que me ingresa con los datos necesarios para reealizar la
     *                 consulta(IdPaActividadYIdProyInversion)
     * @return resultados obtenidos Objeto PaActividadAsociadaDTO con la informacion obtenida
     * @throws SpddExceptions excepcion general
     */
    PaActividadAsociadaDTO consultarPaActividadAsociadaInfoGeneralPorIdPaActividadYIdProyInversion(
            PaActividadAsociadaDTO peticion) throws SpddExceptions;

    /**
     * Método que permite consultar todas los grupos etarios de una ubicación
     *
     * @param peticion con el identificador de la ubicación y de la
     *                 actividad
     * @return resultados obtenidos Una lista con todos los grupos etarios encontradas
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerGrupoEtarioPorIdUbicacion(PaActUbiEtarioDTO peticion) throws SpddExceptions;

    /**
     * Método que permite consultar todas las anualizaciones de la piblación de una
     * ubicación
     *
     * @param peticion con el identificador de la ubicación
     * @return resultados obtenidos Una lista con todas las anualizaciones encontradas
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerAnualizacionPoblacionPorUbicacion(PaActUbiEtarioAnualDTO peticion) throws SpddExceptions;

    /**
     * Método que permite consultar todas las anualizaciones por grupo de la
     * piblación de una ubicación
     *
     * @param peticion con el identificador de la ubicación
     * @return resultados obtenidos Una lista con todas las anualizaciones encontradas
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerAnualidadGrupoPorUbicacion(PaActUbiEtGrAnualDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar todas las actividades asociadas a un proyecto de
     * inversión
     *
     * @param idProyInversion ID proyecto inversion a filtrar
     * @return resultados obtenidos Una lista de todas las actividades asociadas a un proyecto de
     * inversión.
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosActividadAsociadaPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Método que permite consultar todos los grupos asociados al proyecto de
     * inversion
     *
     * @param idProyInversion ID proyecto inversion a filtrar identificador del proyecto de inversión
     * @return resultados obtenidos GenericoDTO con la lista obtenida
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosBpProyInvGrupoPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Método que permite consultar todas las lineas de inversion asociadas a un
     * proyecto de inversion.
     *
     * @param idProyInversion ID proyecto inversion a filtrar identificador del proyecto de linea de inversion
     * @return resultados obtenidos GenericoDTO con la lista de las lineaqs de inversion obtenidas
     * @throws SpddExceptions excepcion general
     */

    GenericoDTO obtenerTodosLineaInversionPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Método que permite consultar la linea de inversion PMR
     *
     * @param peticion DTO con filtros a realizar identificar la peticion
     * @return resultados obtenidos GenericoDTO con la lista de lineInversionPorProyInversionPMR
     * @throws SpddExceptions excepcion general
     */
    BpProyInvPmrDTO obtenerLineaInversionPorProyInversionPMR(Long peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para
     * consultar todos los proyectos de inversion que pueden ser asociados al modulo
     * de PA. Tienen que ser todos los proyecto de inversion registrados filtrados
     * por PlanDesarrollo, codigoEntidad y su ultima version siempre y cuando no
     * este asociado ya al proyecto de inversion, en caso tal de estar asociado se
     * muestra la version que ya fue asociada al modulo de PA
     *
     * @param peticion DTO con filtros a realizar objeto de tipo BpProyectoInversionDTO que tiene toda la
     *                 informacion para filtrar
     * @return resultados obtenidos un GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosBpProyectoInversionRegistradosParaAsociarAPA(PaProyInvAsociadoDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para
     * consultar todos los proyectos de inversion que pueden ser asociados al modulo
     * de PA. Tienen que ser todos los proyecto de inversion registrados filtrados
     * por PlanDesarrollo, codigoEntidad y su ultima version siempre y cuando no
     * este asociado ya al proyecto de inversion, en caso tal de estar asociado se
     * muestra la version que ya fue asociada al modulo de PA
     * <p>
     * Nota: este metodo permite buscar por varias entidades al mismo tiempo
     *
     * @param peticion DTO con filtros a realizar objeto de tipo BpProyectoInversionDTO que tiene toda la
     *                 informacion para filtrar
     * @return resultados obtenidos un GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosBpProyectoInversionRegistradosParaAsociarAPOpcionTodasEntidades(
            PaProyInvAsociadoDTO peticion) throws SpddExceptions;

    /**
     * Permite obtener todos los temas por el id de la ubicacion que se ingrese
     *
     * @param idUbicacion identificador de la ubicacion
     * @return resultados obtenidos un GenericoDTO con la informacion
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosTemasPorIdUbicacionDePaActUicacion(Long idUbicacion) throws SpddExceptions;

    /**
     * Permiote obtener la estructura de un pot por ubicacion
     *
     * @param idNivel identificacion de la ubicacion
     * @return resultados obtenidos un GenericoDTO con al informacion requerida
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarEstructuraPotPorNivel(Long idNivel) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para obtener
     * la estructura pot por ubicacion
     *
     * @param idPaUbicacion          identificador de la ubicacion
     * @param idPlanAperturaAnterior planificacion historica a filtrar
     * @return resultados obtenidos un GenericoDtO con la informacion requerida
     * @throws SpddExceptions excepcion general error
     */
    GenericoDTO consultarEstructuraPotPorIdPaUbicacion(Long idPaUbicacion, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacíon entre el appData y el appCore para obtener
     * todos los paActUbiEquipamento por idUbicación
     *
     * @param idUbicacion            id ubicacion a filtrar
     * @param idPlanAperturaAnterior planificacion historica a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPaActUbiEquipamentoPorIdUbicacion(Long idUbicacion, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los paActUbiPolitica por idUbicacion
     *
     * @param idUbicacion            id ubicacion a filtrar
     * @param idPlanAperturaAnterior planificacion historica a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPaActUbiPoliticaPorIdUbicacion(Long idUbicacion, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los Proyecto de inversión por codigoEntidad y idPdd y que esten en
     * estado registrado
     *
     * @param peticion DTO con datos a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosBpProyectoInversionRegistradosPorCodigoEntidadYIdPdd(BpProyectoInversionDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * una lista de equipamento por sector
     *
     * @param sector ID sector a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosEquipamentoPorSector(Long sector) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData que permite
     * obtener los PaActUbiTransvDTO filtrados y ordenados por los campos que se
     * quieren
     *
     * @param peticion DTO con filtros a realizar un objeto de tipo PaActUbiTransvDTO con los datos necesarios
     *                 para el filtrado y ordenado que se requieran
     * @return resultados obtenidos un GenericoDTO que contiene la lista con la información
     * correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarPaUbiTransPorFiltro(PaActUbiTransvDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los PaIndicadorAnualiza por idPaIndicador
     *
     * @param idPaIndicador          ID indicador a filtrar
     * @param idPlanAperturaAnterior planificacion historica a filtrar
     * @param esReprogramacion       indica si el metodo se ejecuto en reprogramacion o actualizacion
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(Long idPaIndicador, Long idPlanAperturaAnterior, Boolean esReprogramacion) throws SpddExceptions;

    /**
     * Metodo consultar desagregacion por vigencia origen
     *
     * @param vigencia vigencia a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarDesagregacionPorVigenciaOrigen(Long vigencia) throws SpddExceptions;

    /**
     * Método que me consulta todos los bp_proy_inv_prm con la informacion de lso
     * indicadores MR
     *
     * @param idProyInversion ID proyecto inversion a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosIndicadoresPMRPorIdProyectoInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite consultar una lista de Equipamentos por sector y
     * categoria.
     *
     * @param peticion DTO con datos a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerEquipamentosPorSectorYCategoria(EquipamientoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener Equipamiento Plan Desarrollo
     * @param idPlanDesarrollo Long que contiene el id del Plan de Desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions  excepcion general de Segplan
     */
    GenericoDTO obtenerEquipamientoPlanDesarrollo(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite obtener Entidad Equipamiento Planificacion
     * @param reportesParamsDTO objeto de tipo ReportesParamsDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions  excepcion general de Segplan
     */
    GenericoDTO obtenerEntidadEquipamientoPlanificacion(ReportesParamsDTO reportesParamsDTO) throws SpddExceptions;

    /**
     *
     * Metodo que permite obtener Entidad Por Id Equipamiento
     * @param reportesParamsDTO objeto de tipo ReportesParamsDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEntidadPorIdEquipamiento(ReportesParamsDTO reportesParamsDTO) throws SpddExceptions;

    /**
     * Método que me permite consultar la lista de indicadore AL de una actividad
     * llendo hacia atras en la cadena de valor
     *
     * @param idProducto ID actividad a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerIndicadoresALPorActividad(Long idProducto) throws SpddExceptions;

    /**
     * Metodo que permite obtener obtenerBpProyInvActividad por su id
     *
     * @param idActividad ID actividad a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    BpProyInvActividadDTO obtenerBpProyInvActividadPorId(Long idActividad) throws SpddExceptions;

    /**
     * Permite consultar la ponderacion de tareas de un proyecto de inversion
     *
     * @param idProyInversion ID proyecto inversion a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerPonderacionDeTareasPorProyectoInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite consulta el indicador de una meta de un pdd
     *
     * @param peticion DTO con datos necesarios a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarIndicadorPDD(PddMpIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los PaActUbiEtarioAnual por idUbiEtario
     *
     * @param idUbiEtario            id grupo etario a filtrar
     * @param idPlanAperturaAnterior planificacion historica a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerPaActUbiEtarioAnualPorIdUbiEtario(Long idUbiEtario, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * el total distribuido
     *
     * @param peticion DTO con datos necesarios a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    PaActUbiEtarioDTO obtenerTotalDistribuidoPorActividadGrupoEtario(PaActUbiEtarioDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * GrupoSituacionesCondicionesSectores por idUbiEtario
     *
     * @param idUbiEtario            ID grupo etario a filtrar
     * @param idPlanAperturaAnterior planificacion historica a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerGrupoSituacionesCondicionesSectoresPorIdUbiEtario(Long idUbiEtario, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodos que permite la comunicación entre el appData y el appCore para
     * obtener todos los PaActUbiPotObraInstr filtrados
     *
     * @param peticion DTO con filtros a realizar PaActUbiPotObraInstrDTO con la informacion a filtrar
     * @return resultados obtenidos GenericoDTO con la información filtrado
     * @throws SpddExceptions excepcion general error
     */

    GenericoDTO obtenerTodosPaActUbiPotObraInstrFiltrado(PaActUbiPotObraInstrDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * las actividades asociadas filtradas por la descripción
     *
     * @param peticion DTO con filtros a realizar un objeto de PaActividadAsociadaDTO con los datos necesarios
     * @return resultados obtenidos una lista de PaActividadAsociadaDTO con una información
     * correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosPaActividadAsociadaPorFiltro(PaActividadAsociadaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los BpProyInvObraPot por
     * idProyectoInversion que se puedan asignar en PA ubicacion
     *
     * @param idProyectoInversion identificador del proyecto de inversion
     * @return resultados obtenidos GenericoDTO con la informacion requerida
     * @throws SpddExceptions excepcion general error
     */
    GenericoDTO obtenerTodosBpProyInvObraPotAsignablesPorIdProyInversion(Long idProyectoInversion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los nivelAtributo nivel 2 que no cumplan con las validaciones
     *
     * @param peticion DTO con datos necesarios a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     * @throws ParseException excepcion al convertir un tipo de dato fecha o numerico
     */
    GenericoDTO validarProgramaSeguimientoPrograma(PddNivelAtributoDTO peticion)
            throws SpddExceptions, ParseException;

    /**
     * Metodo que permite obtener los PotProyectoInstrumento filtrados por los
     * campos ingresados
     *
     * @param peticion DTO con filtros a realizar PotProyectoInstrumentoDTO con la informacion a filtrar
     * @return resultados obtenidos GenericoDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general error
     */
    GenericoDTO consultarPotProyectoInstrumentoDTOPorFiltro(PotProyectoInstrumentoDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los metaProducto sin consolidar
     *
     * @param peticion DTO con datos necesarios a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     * @throws ParseException excepcion de conversion de datos
     */
    GenericoDTO validarMetaProductoConsolidacionSeguimientoPrograma(PddNivelAtributoDTO peticion)
            throws SpddExceptions, ParseException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los metaProducto con entidades sin revisar o en estado devuelto
     *
     * @param peticion DTO con datos necesarios a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     * @throws ParseException excepcion conversion de datos
     */
    GenericoDTO validarMetaProductoEntidadesSeguimientoPrograma(PddNivelAtributoDTO peticion)
            throws SpddExceptions, ParseException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los metaProducto con entidades sin revisar exclusivamente
     *
     * @param peticion DTO con filtros a realizar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     * @throws ParseException excepcion conversion de datos
     */
    GenericoDTO validarMetaProductoSinAvanceEntidadesSeguimientoPrograma(PddNivelAtributoDTO peticion)
            throws SpddExceptions, ParseException;

    /**
     * Método que permite la comunicación entre el appCore y el appData para
     * consultar una lista de PaActUbicacionDTO por medio de una actividad asociada
     * y dirección
     *
     * @param peticion DTO con filtros a realizar un objeto con la información necesaria para el filtro
     * @return resultados obtenidos un objeto de GenericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerPaActUnicacionPorIdActividadyDireccion(PaActUbicacionDTO peticion) throws SpddExceptions;

    /**
     * Método que permite la comunicación entre el appCore y el appData para obtener
     * actividades y ubicaciones filtradas
     *
     * @param peticion DTO con filtros a realizar un objeto de tipo FiltroPaDTO con la información necesaria
     * @return resultados obtenidos un objeto de tipo FiltroPaDTO con la información correspondiente
     * @throws SpddExceptions excepcion general
     */
    FiltroPaDTO filtroActividades(FiltroPaDTO peticion) throws SpddExceptions;

    // ------------------ Programacion - Cronograma ----------------------------//

    /**
     * Metodo que obtiene la ponderacion de tareas por proyecto de inversion y
     * vigencia
     *
     * @param idProyInversion        ID proyecto inversion a filtrar
     * @param vigencia               vigencia a filtrar
     * @param idPlanAperturaAnterior planificacion historica a filtrarLong
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionVigencia(
            Long idProyInversion, Long vigencia, Long idPlanAperturaAnterior)
            throws SpddExceptions;

    /**
     * Metodo que obtiene la ponderacion de tareas de no desagregar
     *
     * @param idProyInversion        ID proyecto inversion a filtrar
     * @param vigencia               vigencia a filtrar
     * @param idTipoTarea            tipo tarea a filtrar
     * @param idPlanAperturaAnterior planificacion historica a filtrar
     * @param idLsEstadoTarea        id LsEstado tarea para filtrar la consulta
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerPonderacionDeTareasDesagregar(Long idProyInversion, Long vigencia, Long idTipoTarea,
                                                     Long idLsEstadoTarea, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite consultar la lista de tareas de diferentes niveles por
     * medio de la tarea padre
     *
     * @param idTareaPadre           ID tarea padre a filtrar
     * @param idPlanAperturaAnterior planificacion historica a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTareaPorTareaPadre(Long idTareaPadre, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener la comunicación entre el appData y el appCorea
     * para todos los registros de PaCronogramaPrograma por el identificador de la
     * tarea
     *
     * @param idTarea                Long que representa el identificador de la tarea
     * @param idPlanAperturaAnterior planificacion historica a filtrar
     * @return resultados obtenidos una lista de PaCronogramaPrograma
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaCronogramaProgramaDTO consultarTodosPaCronogramaProgramaPorIdTarea(Long idTarea, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite consultar las PaInconsistencia por filtro
     *
     * @param paInconsistenciaDTO DTO con datos necesarios a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodasPaInconsistenciafiltrardo(PaInconsistenciaDTO paInconsistenciaDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar Todas Pa Inconsistencia filtrado SP
     *
     * @param idPlanDesarrollo       Integer que contiene el id Plan Desarrollo para filtrar la consulta
     * @param vigencia               Integer que contiene la vigencia para filtrar la consulta
     * @param codigoEntidad          String que contiene el codigo de Entidad para filtrar la consulta
     * @param modUbicacion           String que contiene el mod Ubicacion para filtrar la consulta
     * @param modCronograma          String que contiene el mod Cronograma para filtrar la consulta
     * @param modIndicadores         String que contiene el mod Indicadores para filtrar la consulta
     * @param tipoIncosistencia      Integer que contiene el tipo Incosistencia para filtrar la consulta
     * @param tipoAlerta             Integer que contiene el tipo Alerta para filtrar la consulta
     * @param idProyInversion        Integer que contiene el id Proy Inversion para filtrar la consulta
     * @param momento                Integer que contiene el momento para filtrar la consulta
     * @param esPdl                  Boolean que contiene el esPdl para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SQLException   excepción al intentar realizar consultas en base de datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodasPaInconsistenciafiltradoSP(
            Integer idPlanDesarrollo,
            Integer vigencia,
            String codigoEntidad,
            String modUbicacion,
            String modCronograma,
            String modIndicadores,
            Integer tipoIncosistencia,
            Integer tipoAlerta,
            Integer idProyInversion,
            Integer momento,
            Boolean esPdl,
            Long idPlanAperturaAnterior,
            boolean generaConsulta) throws SQLException, SpddExceptions;


    // ------------------ Programacion - Cronograma ----------------------------//

    // GenericoDTO
    // ------------------ Programacion - Cronograma ----------------------------//

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los PaIndicador por idPdd, vigencia y codigoEntidad
     *
     * @param peticion DTO con filtros a realizar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     * @author Darwin Jesid
     */
    GenericoDTO obtenerTodosPaIndicadorPorIdPddVigenciaYEntidad(PaIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener un PaActUbiDesagregacion por su id
     *
     * @param idDesagrega ID desagregacion a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    PaActUbiDesagregacionDTO obtenerPaActUbiDesagregacionPorId(Long idDesagrega) throws SpddExceptions;

    /**
     * Metodo que permite obtener total magnitud distribuida en las ubicaciones de
     * inversión
     *
     * @param idActividad            ID actividad a filtrar
     * @param idPlanAperturaAnterior planificacion historica a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    BpProyInvActividadDTO obtenerTotalMagnitudDistribuidaUbicacionesInversionPorActividad(Long idActividad, Long idPlanAperturaAnterior)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * el total de los recursos distribuidos en todas las ubicaciones de un proyecto
     *
     * @param idProyInversion ID proyecto inversion a filtrar ID PROYECTO INVERSION
     * @param anioFiltro      AÑO PARA FILTRO
     * @return resultados obtenidos Lista desagregaciones
     * @throws SpddExceptions excepcion general
     */
    PaActUbiDesagregacionDTO obtenerTotalRecursosDistribuidoPorProyecto(Long idProyInversion, Long anioFiltro)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para filtrar
     * por algun campo en especifico
     *
     * @param peticion DTO con filtros a realizar objeto de tipo PaIndicadorDTO con la informacion para filtrar
     *                 u ordenar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPaIndicadorfiltradosPorCampo(PaIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Permite obtener un PaIndicador por su id
     *
     * @param idPaIndicador ID indicador a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    PaIndicadorDTO obtenerPaIndicadorPorId(Long idPaIndicador) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * consultar la sumatoria de las vigencias de cada una de las anualizaciones de
     * las ubicaciones que estan asociadas a actividades que tengan el mismo
     * indicador
     *
     * @param peticion DTO con ID indicador a filtrar Long que representa el identificador del paIndicador que
     *                 quiero consular
     * @return resultados obtenidos un objeto de tipo GenericoDTO con las anualizaciones
     * @throws SpddExceptions excepcion general
     */

    GenericoDTO consultarSumatoriaDeMagnitudesDeIndicadorALPorIdPaIndicador(PaIndicadorDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * una lista de BpProyInvEtnico por idPoblacion
     *
     * @param idPoblacion ID poblacion a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosBpProyInvEtnicoPorIdPoblacion(Long idPoblacion) throws SpddExceptions;

    /**
     * Metodo que permite consultar los indicadores de la estructura de un pdd
     *
     * @param peticion DTO con filtros a realizar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarIndicadorPDDReprogramacion(PddMpIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los PaActUbiDesagregacion por idDesagrega
     *
     * @param idDesagrega            ID desagregacion a filtrar
     * @param idPlanAperturaAnterior planificacion historica a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdDesagrega(Long idDesagrega, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appDataa y appCore consultar la
     * sumatoria de las magnitudes de grupo etario por actividad
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @param idPoblacion   Long que representa el identificador del grupo etario
     * @return resultados obtenidos BigDecimal con el resultado de las sumatorias
     * @throws SpddExceptions excepcion general
     */
    BigDecimal obtenerTotalPorActividadYGrupoEtario(Long idPaActividad, Long idPoblacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener PaAfsPlanApertura por idPdd, vigencia y
     * codigoEntidad
     *
     * @param peticion DTO con filtros a realizar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    PaAfsPlanAperturaDTO obtenerPaAfsPlanAperturaPorIdPddVigenciaYCodigoEntidad(PaAfsPlanAperturaDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener un objeto de PaAfsPlanApertura por la convinacion
     * de la planificacion y entidad
     *
     * @param peticion DTO con filtros a realizar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    PaAfsPlanAperturaDTO obtenerPaAfsPlanAperturaPorPlanificacionYEntidad(PaAfsPlanificacionDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Afs Plan Apertura Por Planificacion Y Entidad Solamente
     *
     * @param peticion objeto de tipo PaAfsPlanificacionDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo PaAfsPlanificacionDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaAfsPlanAperturaDTO obtenerPaAfsPlanAperturaPorPlanificacionYEntidadSolamente(PaAfsPlanificacionDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener los grupos etario por actividad
     *
     * @param idActividad id de la actividad
     * @return resultados obtenidos GenericoDTO
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerGrupoEtarioPorActividad(Long idActividad) throws SpddExceptions;

    /**
     * Metodo que permite obtener Actividad Asociada Por Id
     *
     * @param idActividad Long que contiene el id de la actividad
     * @return objeto de tipo PaActividadAsociadaDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActividadAsociadaDTO obtenerActividadAsociadaPorId(Long idActividad) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Bp Proyecto Inversion Registrados Poai
     *
     * @param peticion objeto de tipo PaProyInvAsociadoDTO que cotiene la informacion  para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosBpProyectoInversionRegistradosPoai(PaProyInvAsociadoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * las actividades asociadas filtradas por la descripción, de acuerdo al filtro de
     * PA Ubicación de la Inversión
     *
     * @param peticion DTO con filtros a realizar un objeto de PaActividadAsociadaDTO con los datos necesarios
     * @return resultados obtenidos una lista de PaActividadAsociadaDTO con una información
     * correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosPaActividadAsociadaPorFiltroUbicacionInversion(PaActividadAsociadaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener los temas transverslaes por actividad
     *
     * @param idPaActividad          id de la actividad
     * @param idPlanAperturaAnterior planificacion historica a filtrar
     * @return resultados obtenidos GenericoDTO
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTemasTransversalesActividad(Long idPaActividad, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Obtiene un mensaje con los proyectos que están desactualizados en PA con las nuevas versiones generadas en BP
     *
     * @param codigoEntidad    codigo entidad a consultar
     * @param idPlanDesarrollo id plan desarrollo asociado a los proyectos
     * @param vigencia         vigencia para el presupuesto asignado
     * @param esAlcaldia       boolean que contiene el check de alcaldia para filtrar la informacion
     * @return resultados obtenidos Mensaje con codigo respuesta 200 si no encuentra proyectos desactualizados y 500 si encuentra al menos uno
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    GenericoDTO proyectosDesactualizadosFichaEbi(String codigoEntidad, Integer idPlanDesarrollo, Long vigencia, boolean esAlcaldia) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * qué campos de la meta producto no se han consolidado
     *
     * @param peticion DTO con filtros a realizar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     * @throws ParseException excepcion conversion de datos
     */
    GenericoDTO validarMetaProductoConsolidacionCampoSeguimientoPrograma(PddMetaProductoDTO peticion)
            throws SpddExceptions, ParseException;

    /**
     * Metodo que indica si la actividad a modificar tiene ubicaciones con anualizaciones de vigencia
     * menor o igual a la actual
     *
     * @param idPaActividad ID actividad a filtrar
     * @return Generico con booleano que indica si se cumple la verificacion
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerAnualizacionesVigenciaMenorIgualActualPorActividadPA(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que obtiene la cantidad de programaciones asociadas a una tarea de cronograma
     *
     * @param idTarea ID tarea a filtrar
     * @return Generico con total de registros obtenido
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerCantidadProgramacionesPorTarea(Long idTarea) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para
     * consultar todos los proyectos de inversion que pueden ser asociados al modulo
     * de PA. Tienen que ser todos los proyecto de inversion registrados filtrados
     * por PlanDesarrollo, codigoEntidad y modulo de pa
     *
     * @param peticion DTO con filtros a realizar objeto de tipo BpProyectoInversionDTO que tiene toda la
     *                 informacion para filtrar
     * @return resultados obtenidos un GenericoDTO con la informacion correspondiente.
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosBpProyectoInversionRegistradosParaAsociarAPAHistorico(PaProyInvAsociadoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Bp Proyecto Inversion Registrados Poai de forma historica
     *
     * @param peticion objeto de tipo PaProyInvAsociadoDTO que cotiene la informacion  para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosBpProyectoInversionRegistradosPoaiHistoricos(PaProyInvAsociadoDTO peticion) throws SpddExceptions;
}
