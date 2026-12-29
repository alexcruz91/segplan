package co.gov.sdp.spdd.core.pa.icontroller.paprogramacionu;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvActividadDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPmrDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.dto.report.JobFichaEbi;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

/**
 * Interface del controlador que expone los servicios al cliente del módulo
 * Programación de PA
 *
 * @author Nicolas Zuluaga
 * @version 1.0 13/08/2020
 */
public interface IPAProgramacionController {

    /**
     * Mpetodo que permite consultar todas las anualizaciones de una ubicación
     *
     * @param idPaUbicacion identificador de la ubicación
     * @return Una lista con todas las anualizaciones encontradas
     */
    GenericoDTO consultarTodosPaActUbiDesagregacionPorIdPaUbicacion(Long idPaUbicacion);

    /**
     * Metodo que obtiene todos los PaActUbiDesagregaAnua por idPaUbicacion y
     * vigOrigen
     *
     * @param peticion DTO con datos a filtrar
     * @return Lista de resultados obtenidos
     */
    GenericoDTO obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionYVigOrigen(PaActUbiDesagregaAnuaDTO peticion);


    /**
     * Metodo que permite Consulta Fecha Reporte
     *
     * @param vigencia         Long  que contiene la vigencia para filtrar la consulta
     * @param idPlanDesarrollo Long que contiene el id del Plan de Desarrollo para filtrar la consulta
     * @param codigoEntidad    String que contiene el codigo de Entidad para filtrar la consulta
     * @param momento          Integer que contiene el momento para filtrar la consulta
     * @return un objeto de tipo RespuestaDTO que contiene la informacion filtrada
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    RespuestaDTO spConsultaFechaReporte(Long vigencia, Long idPlanDesarrollo, String codigoEntidad, Integer momento) throws SQLException;

    /**
     * Método que me permite consultar todas las actividades relacionadas al
     * proyecto de inversión
     *
     * @param idProyInversion identificador del proyecto de inversión
     * @return Lista con las actividades encontradas
     */
    GenericoDTO consultarTodosBpProyInvActividadPorIdProyInversion(Long idProyInversion);

    /**
     * Método que me permite consultar todas las actividades relacionadas al
     * proyecto de inversión asociadas a PA
     *
     * @param idProyInversion identificador del proyecto de inversión
     * @return Lista con las actividades encontradas
     */
    GenericoDTO consultarTodosBpProyInvActividadPorIdProyInversionAsociadasPA(Long idProyInversion);

    /**
     * Método que me permite consultar todas las actividades asociadas a las
     * actividades que se relacionan con el proyecto de inversión
     *
     * @param idProyInversion        identificador del proyecto de inversión
     * @param idPlanAperturaAnterior ID planificacion historica a filtrar
     * @return Lista con las actividades asociadas
     */
    GenericoDTO consultarTodosPaActividadAsociadaPorIdProyInversion(Long idProyInversion, Long idPlanAperturaAnterior);

    /**
     * Método que me permite consultar las ubicaciones relacioandas a las
     * actividades asociadas
     *
     * @param idPaActividad          Identificador de la actividad asociada
     * @param idPlanAperturaAnterior ID planificacion historica a filtrar
     * @return Lista con las ubicaciones
     */
    GenericoDTO consultarTodosPaActUbicacionPorIdPaActividad(Long idPaActividad, Long idPlanAperturaAnterior);

    /**
     * Método que permite consultar todas los grupos etarios de una ubicación
     *
     * @param peticion DTO con el id de la ubicación y el identificador de la
     *                 actividad
     * @return Una lista con todas las grupos etarios encontrados
     */
    GenericoDTO obtenerGrupoEtarioPorIdUbicacion(PaActUbiEtarioDTO peticion);

    /**
     * Método que permite consultar todas la anualización de la población de una
     * ubicación
     *
     * @param peticion DTO con el id de la ubicación
     * @return Una lista con todas las anualizaciones encontrados
     */
    GenericoDTO obtenerAnualizacionPoblacionPorUbicacion(PaActUbiEtarioAnualDTO peticion);

    /**
     * Método que permite eliminar una desagregación por su vigencia origen
     * @param vigenciaOrigen      Long que representa el identificador de la desgregación
     * @param idProyInv           Long que representa el identificador del proyecto inversion a filtrar
     * @param tipoPlanAccion      String que representa el tipo plan accion donde se realiza el consumo del metodo
     * @param idPlanLocal         Long que representa el identificador plan desarrollo local a filtrar
     * @param planificacionActual Long que representa el identificador de la planificacion actual
     * @return PaActUbiDesagregacionDTO eliminada
     */
    PaActUbiDesagregaAnuaDTO eliminarPaActUbiDesagregacion(
            Long vigenciaOrigen, Long idProyInv, String tipoPlanAccion, Long idPlanLocal, Long planificacionActual);

    /**
     * Método que me permite Consultar Los datos generales de la actividad asociada
     *
     * @param peticion DTO con los campos necesarios para realizar la consulta
     * @return Objeto tipo PaActividadAsociadaDTO con la informacion obtenida @
     */
    PaActividadAsociadaDTO consultarPaActividadAsociadaInfoGeneralPorIdPaActividadYIdProyInversion(
            PaActividadAsociadaDTO peticion);

    /**
     * Método que me permite Consultar Los datos generales de la Anualización por
     * grupo poblacional asociada
     *
     * @param peticion DTO con los campos necesarios para realizar la consulta
     * @return Objeto tipo GenericoDTO con la informacion obtenida @
     */
    GenericoDTO obtenerAnualidadGrupoPorUbicacion(PaActUbiEtGrAnualDTO peticion);

    /**
     * Metodo que permite consultar todas las actividades asociadas a un proyecto de
     * inversión
     *
     * @param idProyInversion ID proyecto inversion a filtrar
     * @return Una lista de todas las actividades asociadas a un proyecto de
     * inversión.
     */
    GenericoDTO obtenerTodosActividadAsociadaPorIdProyInversion(Long idProyInversion);

    /**
     * Metodo que permite copiar las ubicaciones de una actividad
     *
     * @param peticion DTO con datos a copiar
     * @return Respuesta del proceso
     */
    PaActUbicacionDTO copiarUbicacionesInversion(PaActUbicacionDTO peticion);

    /**
     * @param idPlanDesarrollo       Integer que contiene el id del Plan de Desarrollo para filtrar la consulta
     * @param vigencia               Integer que contiene la vigencia para filtrar la consulta
     * @param codigoEntidad          String que contiene el codigo de Entidad para filtrar la consulta
     * @param modUbicacion           String que contiene el mod Ubicacion para filtrar la consulta
     * @param modCronograma          String que contiene el mod Cronograma para filtrar la consulta
     * @param modIndicadores         String que contiene el mod Indicadores para filtrar la consulta
     * @param tipoIncosistencia      Integer que contiene el tipo de Incosistencia para filtrar la consulta
     * @param tipoAlerta             Integer que contiene el tipo de Alerta para filtrar la consulta
     * @param idProyInversion        Integer que contiene el id Proy Inversion para filtrar la consulta
     * @param momento                Integer que contiene el momento para filtrar la consulta
     * @param esPdl                  Boolean que contiene el esPdl para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SQLException excepción al intentar realizar consultas en base de datos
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
            Long idPlanAperturaAnterior) throws SQLException;

    /**
     * Método que permite registrar una actividad Asociada en el PA(plan acción)
     *
     * @param peticion objeto de tipo PaActividadAsociadaDTO
     * @return objeto PaActividadAsociadaDTO
     */
    PaActividadAsociadaDTO registrarPaActividadAsociada(PaActividadAsociadaDTO peticion);

    /***
     * Método que permite eliminar un objeto de PaActividadAsociadaDTO
     *
     * @param peticion permite eliminar un objeto de PaActividadAsociadaDTO
     * @return Respuesta eliminacion
     */
    PaActividadAsociadaDTO eliminarPaActividadAsociada(PaActividadAsociadaDTO peticion);

    /**
     * Metodo que permite registrar un grupo etario por ubicación
     *
     * @param peticion DTO con datos a registrar
     * @return Registro guardado
     */
    PaActUbiEtarioDTO registrarGrupoEtarioUbicacion(PaActUbiEtarioDTO peticion);

    /**
     * Metodo que permite elimiar un grupo etario por ubicación
     *
     * @param idUbiEtario ID grupo etario a eliminar
     * @return Respuesta eliminacion
     */
    PaActUbiEtarioDTO eliminarPAGrupoEtarioUbicacion(Long idUbiEtario);

    /**
     * Metodo que permite registrar la anualizacion del grupo etario
     *
     * @param peticion DTO con datos a registrar
     * @return Registro guardado
     */
    PaActUbiEtarioDTO registrarGrupoEtarioAnualizado(PaActUbiEtarioDTO peticion);

    /**
     * Metodo que permite modificar la anualizacion del grupo etario
     *
     * @param peticion DTO con datos a modificar
     * @return Registro modificado
     */
    PaActUbiEtarioDTO modificarGrupoEtarioAnualizado(PaActUbiEtarioDTO peticion);

    /**
     * Metodo que permite eliminar la anualizacion del grupo etario
     *
     * @param id ID grupo etario anualizacion a eliminar
     * @return Respuesta eliminacion
     */
    PaActUbiEtarioDTO eliminarGrupoEtarioAnualizado(Long id);

    /**
     * Método que permite obtener todas las lineas de inversion por id proyecto de
     * inversion
     *
     * @param idProyInversion identificador de la linea de inversion
     * @return GenericoDTO
     */
    GenericoDTO obtenerTodosLineaInversionPorIdProyInversion(Long idProyInversion);

    /**
     * Método que permite obtener linea inversion Por proyectoInversionPMR
     *
     * @param peticion ID a filtrar
     * @return BpProyInvPmrDTO
     */
    BpProyInvPmrDTO obtenerLineaInversionPorProyInversionPMR(Long peticion);

    /**
     * Método que me permite consultar los grupos asociados a un proyecto de
     * inversión
     *
     * @param idProyInversion identificador del proyecto de inversión
     * @return GenericoDTO con las lista obtenida
     */
    GenericoDTO consultarTodosBpProyInvGrupoPorIdProyInversion(Long idProyInversion);

    /**
     * Metodo que permite registrar Pa Act Ubi Etario Grupo Y Anualizaciones Magnitud
     *
     * @param peticion objeto de tipo PaActUbiEtarioGrupoDTO que contiene la informacion a registrar
     * @return un objeto de tipo PaActUbiEtarioGrupoDTO que contiene la informacion registrada
     */
    PaActUbiEtarioGrupoDTO registrarPaActUbiEtarioGrupoYAnualizacionesMagnitud(PaActUbiEtarioGrupoDTO peticion);

    /**
     * Metodo que permite modificar Pa Act Ubi Etario Grupo Y Anualizaciones Magnitud
     *
     * @param peticion objeto de tipo PaActUbiEtarioGrupoDTO que contiene la informacion modificada
     * @return un objeto de tipo PaActUbiEtarioGrupoDTO que contiene la informacion modificada
     */
    PaActUbiEtarioGrupoDTO modificarPaActUbiEtarioGrupoYAnualizacionesMagnitud(PaActUbiEtarioGrupoDTO peticion);

    /**
     * Metodo que permite consultar todos los proyectos de inversion que pueden ser
     * asociados al modulo de PA. Tienen que ser todos los proyecto de inversion
     * registrados filtrados por PlanDesarrollo, codigoEntidad y su ultima version
     * siempre y cuando no este asociado ya al proyecto de inversion, en caso tal de
     * estar asociado se muestra la version que ya fue asociada al modulo de PA
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO que tiene toda la
     *                 informacion para filtrar
     * @return un GenericoDTO con la informacion correspondiente.
     */
    GenericoDTO consultarTodosBpProyectoInversionRegistradosParaAsociarAPA(PaProyInvAsociadoDTO peticion);

    GenericoDTO consultarTodosBpProyectoInversionRegistradosParaAsociarAPAHistorico(
            @RequestBody PaProyInvAsociadoDTO peticion);

    /**
     * Metodo que permite consultar Todos Bp Proyecto Inversion Registrados Poai
     *
     * @param peticion objeto de tipo PaProyInvAsociadoDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    GenericoDTO consultarTodosBpProyectoInversionRegistradosPoai(PaProyInvAsociadoDTO peticion);

    /**
     * Metodo que permite consultar Todos Bp Proyecto Inversion Registrados Poai de forma historica
     *
     * @param peticion objeto de tipo PaProyInvAsociadoDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    GenericoDTO consultarTodosBpProyectoInversionRegistradosPoaiHistoricos(PaProyInvAsociadoDTO peticion);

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
     * @param peticion objeto de tipo BpProyectoInversionDTO que tiene toda la
     *                 informacion para filtrar
     * @return un GenericoDTO con la informacion correspondiente.
     */
    GenericoDTO consultarTodosBpProyectoInversionRegistradosParaAsociarAPOpcionTodasEntidades(
            PaProyInvAsociadoDTO peticion);

    /**
     * Metodo que permite modificar o registrar un proyecto de inversion asociado al
     * PA. si existe modifica la asociacion existente y si no existe entonces crea
     * el registro en la tabla
     *
     * @param peticion objeto de tipo PaProyInvAsociadoDTO con la informacion a
     *                 guardar o modificar
     * @return un objeto de tipo PaProyInvAsociadoDTO con la informacion guardada o
     * modificada
     */
    PaProyInvAsociadoDTO registrarModificarPaProyInvAsociado(PaProyInvAsociadoDTO peticion);

    /**
     * Metodo que permite actualizar la version del proyecto de inversion asociado a
     * PA
     *
     * @param peticion objeto de tipo PaProyInvAsociadoDTO que contiene la
     *                 informacion del proyecto de inversion asociado para
     *                 actualizar
     * @return un objeto de tipo PaProyInvAsociadoDTO
     */
    PaProyInvAsociadoDTO actualizarVersionPaProyInvAsociado(PaProyInvAsociadoDTO peticion);

    /**
     * Metodo que permite consultar todos los temas transversales por ubicacion
     *
     * @param idUbicacion identificacion de la ubicacion
     * @return una lista con los temas correspondientes a la ubicacion
     */
    GenericoDTO consultarTodosTemasTransversalesPorIdDeUbicacion(Long idUbicacion);

    /**
     * Permite registrar un tema transversal por ubicacion
     *
     * @param peticion DTO con datos a registrar
     * @return Registro guardado
     */
    PaActUbiTransvDTO registrarTemaTransversalUbicacion(PaActUbiTransvDTO peticion);

    /**
     * Permite eliminar un tema transversal
     *
     * @param idUbiTransv ID ubicacion transversal a eliminar
     * @param idProyInv   ID proyecto de inversion a filtrar
     * @return Respuesta eliminacion
     */
    PaActUbiTransvDTO eliminarTemaTransversalUbicacion(Long idUbiTransv, Long idProyInv);

    /**
     * Permite registrar un instrumento por proyecto Instrumento
     *
     * @param peticion DTO con datos a registrar
     * @return Registro guardado
     * @throws JsonProcessingException excepcion validacion JSON
     * @throws SpddExceptions          excepcion general
     */
    PaActUbiPotObraInstrDTO registrarInstrumentoPaActUbiPotObraInstr(PaActUbiPotObraInstrDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Permite consultar la estructura de un pot por el id del nivel
     *
     * @param idNivel identificador del nivel
     * @return una lista con la estructura de los pot correspondientes a ese nivel
     */
    GenericoDTO consultarEstructuraPotPorIdNivel(@PathVariable("id") Long idNivel);

    /**
     * Metodo que permite obtener todos los PaActUbiPolitica por idUbicación
     *
     * @param idUbicacion            ID ubicacion a filtrar
     * @param idPlanAperturaAnterior ID historico planificacion a filtrar
     * @return Registros obtenidos
     */
    GenericoDTO consultarTodosPaActUbiPoliticaPorIdUbicacion(Long idUbicacion, Long idPlanAperturaAnterior);

    /**
     * Metodo que permite obtener todos los PaActUbiEquipamento por idUbicación
     *
     * @param idUbicacion            ID ubicacion a filtrar
     * @param idPlanAperturaAnterior ID historico planificacion a filtrar
     * @return Registros obtenidos
     */
    GenericoDTO consultarTodosPaActUbiEquipamentoPorIdUbicacion(Long idUbicacion, Long idPlanAperturaAnterior);

    /**
     * Metodo que permite guardar todos los PaActUbiPolitica enviados como parametro
     *
     * @param lista Lista de registros a guardar
     * @return Respuesta proceso
     */
    RespuestaDTO guardarTodosPaActUbiPolitica(List<PaActUbiPoliticaDTO> lista);

    /**
     * Metodo que permite guardar todos los PaActUbiEquipamento enviados como
     * parametro
     *
     * @param lista Lista de registros a guardar
     * @return Respuesta proceso
     */
    RespuestaDTO guardarTodosPaActUbiEquipamento(List<PaActUbiEquipamentoDTO> lista);

    /**
     * Metodo que permite guardar todos los PaActUbiTransv enviados como parametro
     *
     * @param lista Lista de registros a guardar
     * @return Respuesta proceso
     */
    RespuestaDTO guardarTodosPaActUbiPaActUbiTransv(List<PaActUbiTransvDTO> lista);

    /**
     * Metodo que permite agregar un proyecto pot a una ubicacion de un pot vigente
     *
     * @param pot proyecto pot que se desea agregar
     * @return Respuesta proceso
     * @throws SpddExceptions excepcion general
     */
    PaActUbiPotObraDTO agregarPaActUbiPotObra(PaActUbiPotObraDTO pot) throws SpddExceptions;

    /**
     * Metodo que permite eliminar un proyecto pot
     *
     * @param id ID proyecto POT a eliminar
     * @return Respuesta proceso
     * @throws JsonProcessingException excepcion validar JSON
     * @throws SpddExceptions          excepcion general
     */
    PaActUbiPotObraDTO eliminarProyectoPotUbicacion(Long id) throws SpddExceptions, JsonProcessingException;

    /**
     * Método que permite guardar una política pública en una ubicación
     *
     * @param peticion petición con los datos de la polítca pública
     * @return dto con la política pública creada
     * @throws SpddExceptions excepcion general
     */
    PaActUbiPoliticaDTO guardarPaActUbiPoliticaDTO(PaActUbiPoliticaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los Proyecto de inversión por codigoEntidad
     * y idPdd y que esten en estado registrado
     *
     * @param peticion DTO con datos a filtrar
     * @return Generico con resultados obtenidos
     */
    GenericoDTO obtenerTodosBpProyectoInversionRegistradosPorCodigoEntidadYIdPdd(
            BpProyectoInversionDTO peticion);

    /**
     * Método que permite eliminar un política públcia
     *
     * @param idPaActUbiPolitica identificador de la política
     * @param idProyInv          ID proyecto inversion a filtrar
     * @return políica eliminada
     */
    PaActUbiPoliticaDTO eliminarPaActUbiPolitica(Long idPaActUbiPolitica, Long idProyInv);

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * una lista de equipamento por sector
     *
     * @param sector ID sector a filtrar
     * @return Generico con resultados obtenidos
     */
    GenericoDTO obtenerTodosEquipamentoPorSector(Long sector);

    /**
     * Metodo que permite guardar PaActUbiEquipamento
     *
     * @param peticion DTO con datos a registrar
     * @return Registro guardado
     */
    PaActUbiEquipamentoDTO guardarPaActUbiEquipamento(PaActUbiEquipamentoDTO peticion);

    /**
     * Metodo que permite modificar el estado de un plan de desarrollo
     *
     * @param peticion DTO con datos a registrar
     * @return Registro guardado
     */
    PaAfsPlanAperturaDTO modificarEstadoDeUnPlanDeDesarrollo(PaAfsPlanAperturaDTO peticion);

    /**
     * Metodo que permite eliminar PaActUbiEquipamento, la relacion entre*
     * equipamento y ubicación, por su id**
     *
     * @param idUbiEquip ID equipamiento a eliminar
     * @param idProyInv  ID proyecto inversion a filtrar
     * @return Respuesta eliminacion
     */
    RespuestaDTO eliminarPaActUbiEquipamento(Long idUbiEquip, Long idProyInv);

    /**
     * Metodo que permite consultar desagregacion por vigencia origen
     *
     * @param vigencia Vigencia a consultar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarDesagregacionPorVigenciaOrigen(Long vigencia) throws SpddExceptions;

    /**
     * Método que permite consultar las PaActUbiTransvDTO filtradas y paginadas
     *
     * @param peticion un objeto de tipo PaActUbiTransvDTO con los datos necesarios
     *                 para filtrar y ordenar
     * @return un GenericoDTO que contiene la lista con la información
     * correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarPaUbiTransPorFiltro(PaActUbiTransvDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos PaindicadorAnualiza por idPaIndicador
     *
     * @param idPaIndicador          ID indicador a filtrar
     * @param idPlanAperturaAnterior ID historico planificacion a filtrar
     * @param esReprogramacion       Indica si se está consultando desde reprogramacion
     * @return Generico con resultados obtenidos
     */
    GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(Long idPaIndicador, Long idPlanAperturaAnterior, Boolean esReprogramacion);

    /**
     * Permite guardar una lista de PaIndicadorAnualiza
     *
     * @param peticion DTO con datos a registrar
     * @return Registro guardado
     */
    GenericoDTO guardarPaIndicadorAnualiza(PaIndicadorAnualizaDTO peticion);

    /**
     * Metodo que permite eliminar todas las anualizaciones de un Paindicador por su
     * id
     *
     * @param idPaIndicador    ID indicador a eliminar
     * @param codEntidad       Codigo de la entidad a filtrar
     * @param idPlanDesarrollo ID PDD a filtrar
     * @return Respuesta de eliminacion
     */
    RespuestaDTO eliminarPaIndicadorAnualizaPorIdPaIndicador(Long idPaIndicador, Long idPlanDesarrollo, String codEntidad);

    /**
     * Permite obteneer la ponderacion de tareas de un proyecto inversion
     *
     * @param idProyInversion ID proyecto inversion a filtrar
     * @return Resultados obtenidos
     */
    GenericoDTO obtenerPonderacionDeTareasPorProyectoInversion(Long idProyInversion);

    /**
     * Método que me consulta todos los bp_proy_inv_prm con la informacion de lso
     * indicadores MR
     *
     * @param idProyInversion ID proyecto inversion a filtrar
     * @return Resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosIndicadoresPMRPorIdProyectoInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite obtener una lista de equipamentos por sector y categoria
     *
     * @param peticion DTO con los datos a filtrar
     * @return Resultados obtenidos
     */
    GenericoDTO obtenerEquipamentosPorSectorYCategoria(EquipamientoDTO peticion);

    /**
     * Metodo que permite obtener Equipamiento Plan Desarrollo
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEquipamientoPlanDesarrollo(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite obtener Entidad Equipamiento Planificacion
     *
     * @param reportesParamsDTO objeto de tipo ReportesParamsDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEntidadEquipamientoPlanificacion(ReportesParamsDTO reportesParamsDTO) throws SpddExceptions;

    /**
     * Metodo que permite obtener Entidad Por Id Equipamiento
     *
     * @param reportesParamsDTO objeto de tipo ReportesParamsDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEntidadPorIdEquipamiento(ReportesParamsDTO reportesParamsDTO) throws SpddExceptions;

    /**
     * Método que me permite consultar la lista de indicadore AL de una actividad
     * llendo hacia atras en la cadena de valor
     *
     * @param idProducto ID a filtrar
     * @return Resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerIndicadoresALPorActividad(Long idProducto) throws SpddExceptions;

    /**
     * Servicio web que indica si la actividad a modificar tiene ubicaciones con anualizaciones de vigencia
     * menor o igual a la actual
     *
     * @param idPaActividad ID actividad a filtrar
     * @return Generico con booleano que indica si se cumple la verificacion
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerAnualizacionesVigenciaMenorIgualActualPorActividadPA(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que permite obtener BpProyInvActividad por su id
     *
     * @param idActividad ID actividad a filtrar
     * @return Actividad encontrada
     */
    BpProyInvActividadDTO obtenerBpProyInvActividadPorId(Long idActividad);

    /**
     * Metodo que permite guardar un paIndicador
     *
     * @param peticion DTO con datos a registrar
     * @return Registro guardado
     */
    PaIndicadorDTO guardarPaIndicador(PaIndicadorDTO peticion);

    /**
     * Metodo que permite modificar un paIndicador
     *
     * @param peticion DTO con datos a registrar
     * @return Registro guardado
     */
    PaIndicadorDTO modificarPaIndicador(PaIndicadorDTO peticion);

    /**
     * Metodo que permite consultar la estructura por por IdPaUbicacion
     *
     * @param idPaUbicacion          identificador de la tabla SPDD_PA_ACT_UBICACION
     * @param idPlanAperturaAnterior ID planificacion historica a filtrar
     * @return un GenericoDTO con toda la información necesaria
     */
    GenericoDTO consultarEstructuraPotPorIdPaUbicacion(Long idPaUbicacion, Long idPlanAperturaAnterior);

    /**
     * Metodo que permite consultar un indicar de una meta de un pdd
     *
     * @param peticion DTO con datos a filtrar
     * @return Resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerIndicadorPDD(PddMpIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaActUbiEtarioAnual por idUbiEtario
     *
     * @param idUbiEtario            ID grupo etario a filtrar
     * @param idPlanAperturaAnterior ID planificacion historica a filtrar
     * @return Resultados obtenidos
     */
    GenericoDTO obtenerPaActUbiEtarioAnualPorIdUbiEtario(Long idUbiEtario, Long idPlanAperturaAnterior);

    /**
     * Metodo que permite obtener el total distribuido de un grupo etario por
     * actividad
     *
     * @param peticion DTO con datos a filtrar
     * @return resultados obtenidos
     */
    PaActUbiEtarioDTO obtenerTotalDistribuidoPorActividadGrupoEtario(PaActUbiEtarioDTO peticion);

    /**
     * Metodo que permite eliminar un PaActUbiEtario
     *
     * @param idUbiEtario   ID grupo etario a eliminar
     * @param idProyectoInv ID proyecto inversion a filtrar
     * @return Respuesta eliminacion
     */
    PaActUbiEtarioDTO eliminarPaActUbiEtario(Long idUbiEtario, Long idProyectoInv);

    /**
     * Metodod que permite registrar la anualización de un PaActUbiEtario
     *
     * @param peticion DTO con datos a registrar
     * @return Registro guardado
     */
    PaActUbiEtarioAnualDTO registrarPaActUbiEtarioAnual(PaActUbiEtarioAnualDTO peticion);

    /**
     * Metodo que permite obtener GrupoSituacionesCondicionesSectores por
     * idUbiEtario
     *
     * @param idUbiEtario            ID grupo etario a filtrar
     * @param idPlanAperturaAnterior ID planificacion historica a filtrar
     * @return Resultados obtenidos
     */
    GenericoDTO obtenerGrupoSituacionesCondicionesSectoresPorIdUbiEtario(Long idUbiEtario, Long idPlanAperturaAnterior);

    /**
     * Metodo que permite obtner todos los PaActUbiPotObraInstr
     *
     * @param peticion PaActUbiPotObraInstrDTO con la información a filtrar
     * @return GenericoDTO con la información filtrada
     */
    GenericoDTO obtenerTodosPaActUbiPotObraInstrFiltrado(PaActUbiPotObraInstrDTO peticion);

    /**
     * Método que permite obtener todas las actividades asociadas filtradas por un
     * proyecto de inversión y descripción
     *
     * @param peticion un objeto de tipo PaActividadAsociadaDTO con la información
     *                 necesaria para el filtrado
     * @return un objeto de tipo PaActividadAsociadaDTO con la información
     * correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosPaActividadAsociadaPorFiltro(PaActividadAsociadaDTO peticion) throws SpddExceptions;

    /**
     * Método que permite obtener todas las actividades asociadas filtradas en el módulo de PA
     * Ubicación de la inversión
     *
     * @param peticion un objeto de tipo PaActividadAsociadaDTO con la información
     *                 necesaria para el filtrado
     * @return un objeto de tipo PaActividadAsociadaDTO con la información
     * correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosPaActividadAsociadaPorFiltroUbicacionInversion(PaActividadAsociadaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los BpProyInvObraPot por id de proyecto de
     * inversion que se puedan asignar en PA Ubicacion programacion
     *
     * @param idProyectoInversion identificador del proyecto
     * @return GenericoDTO con la respuesta
     */
    GenericoDTO obtenerTodosBpProyInvObraPotAsignablesPorIdProyInversion(Long idProyectoInversion);

    /**
     * Metodo que permite validar los programas en seguimientos programas
     *
     * @param peticion DTO con los datos para validar
     * @return Respuesta obtenida
     */
    GenericoDTO validarProgramaSeguimientoPrograma(@RequestBody PddNivelAtributoDTO peticion);

    /**
     * Metodo que permite validar los metaProducto que no hay sido consolidados
     *
     * @param peticion DTO con los datos para validar
     * @return Respuesta obtenida
     */
    GenericoDTO validarMetaProductoConsolidacionSeguimientoPrograma(PddNivelAtributoDTO peticion);

    /**
     * Metodo que permite validar si la meta producto tiene al menos un campo sin consolidar
     *
     * @param peticion DTO con los datos para validar
     * @return Respuesta obtenida
     */
    GenericoDTO validarMetaProductoConsolidacionPorCampoSeguimientoPrograma(PddMetaProductoDTO peticion);

    /**
     * Metodo que permite validar los metaProductos con entidades sin revisar o en
     * estado devuelto
     *
     * @param peticion DTO con los datos para validar
     * @return Respuesta obtenida
     */
    GenericoDTO validarMetaProductoEntidadesSeguimientoPrograma(PddNivelAtributoDTO peticion);

    /**
     * Metodo que permite validar los metaProductos con entidades sin revisar exclusivamente
     *
     * @param peticion DTO con los datos para validar
     * @return Respuesta obtenida
     */
    GenericoDTO validarMetaProductoSinAvanceEntidadesSeguimientoPrograma(PddNivelAtributoDTO peticion);

    /**
     * Metodo que permite eliminar un instrumento pot
     *
     * @param idPotInstr ID a eliminar
     * @param idProyInv  ID proyecto inversion a filtrar
     * @return Respuesta eliminacion
     */
    PaActUbiPotObraInstrDTO eliminarPaActUbiPotObraInstr(Long idPotInstr, Long idProyInv);

    /**
     * Metodo que permite validar la Meta del Producto Seguimiento Programa
     *
     * @param idNivelAtributo Long que contiene el id del nivel atributo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    GenericoDTO validarMetaProductoSeguimientoPrograma(Long idNivelAtributo);

    /**
     * Metodo que permite consultar todos los PotProyectoInstrumento
     *
     * @param peticion PotProyectoInstrumentoDTO con la información a filtrar
     * @return GenericoDTO con la informacion requerida
     */
    GenericoDTO consultarPotProyectoInstrumentoDTOPorFiltro(PotProyectoInstrumentoDTO peticion);

    /**
     * Metodo que permite elominar un PaActUbiPotObraRepo por su id
     *
     * @param idUbiObra      identificador del PaActUbiPotObraRepo
     * @param idProyInv      ID proyecto inversion a filtrar
     * @param tipoPlanAccion Tipo plan accion a filtrar
     * @return respuesta eliminacion
     */
    PaActUbiPotObraDTO eliminarPaActUbiPotObraRepo(Long idUbiObra, Long idProyInv, String tipoPlanAccion);

    /**
     * Metodo que permite modificar PaActUbiDesagregacionDTO asociado a PA. si
     * existe modifica la asociacion existente en la tabla
     *
     * @param peticion DTO con los datos para registrar
     * @return Respuesta obtenida
     */
    PaActUbiDesagregacionDTO modifcarDesagregacionMagnitudYRecurso(PaActUbiDesagregacionDTO peticion);

    /**
     * Metodo que permite eliminar un PaActUbiEtarioAnual
     *
     * @param peticion DTO con datos para eliminar
     * @return respuesta obtenida
     */
    PaActUbiEtarioAnualDTO eliminarPaActUbiEtarioAnual(PaActUbiEtarioAnualDTO peticion);

    /**
     * Metodo que permite consultar las ubicaciones por medio de la dirección
     *
     * @param peticion un objeto de PaActUbicacionDTO con la información necesaria
     *                 para el filtro
     * @return un objeto de tipo GenericoDTO con la lista de direcciones
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerPaActUnicacionPorIdActividadyDireccion(PaActUbicacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite eliminar un GSCS población
     *
     * @param peticion DTO con datos a eliminar
     * @return respuesta obtenida
     */
    PaActUbiEtarioGrupoDTO eliminarGSCSPoblacion(PaActUbiEtarioGrupoDTO peticion);

    /**
     * Método que permite consultar las actividades y ubicaciones asociadas
     * filtradas
     *
     * @param peticion un objeto de tipo FiltroPaDTO con los identificadores de las
     *                 actividades y las direcciones por las cuales se quiere
     *                 filtrar
     * @return un objeto de tipo FiltroPaDTO con la información correspondiente
     * @throws SpddExceptions excepcion general
     */
    FiltroPaDTO filtroActividades(FiltroPaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite copiar asociaciones de una ubicación a otra
     *
     * @param peticion un objeto de tipo PaActUbicacionDTO con la información
     *                 necesaria para realizar la copia de las actividades
     * @return un objeto de tipo PaActUbicacionDTO con la información
     * correspondiente
     * @throws SpddExceptions excepcion general
     */
    PaActUbicacionDTO copiarAsociaciones(PaActUbicacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite modificar un PaActUbiEtarioAnual
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    PaActUbiEtarioAnualDTO modificarPaActUbiEtarioAnual(PaActUbiEtarioAnualDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite guardar PaActUbiEtarioGrupo y sus anualizaciones
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     */
    PaActUbiEtarioGrupoDTO registrarPaActUbiEtarioGrupo(PaActUbiEtarioGrupoDTO peticion);

    /**
     * Metodo que permite modificar un PaActUbiEtarioGrupo y sus anualizaciones
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     */
    PaActUbiEtarioGrupoDTO modificarPaActUbiEtarioGrupo(PaActUbiEtarioGrupoDTO peticion);

    // ------------------ Programacion - Cronograma ----------------------------//

    /**
     * Metodo que obtiene la ponderacion de tareas por proyecto de inversion y
     * vigencia
     *
     * @param idProyInversion        ID proyecto inversion a filtrar
     * @param vigencia               Vigencia a filtrar
     * @param idPlanAperturaAnterior ID planificacion historica a filtrar
     * @return Resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionVigencia(
            Long idProyInversion, Long vigencia, Long idPlanAperturaAnterior)
            throws SpddExceptions;

    /**
     * Metodo que obtiene la cantidad de programaciones asociadas a una tarea de cronograma
     *
     * @param idTarea ID tarea a filtrar
     * @return Generico con total de registros obtenido
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerCantidadProgramacionesPorTarea(Long idTarea) throws SpddExceptions;

    /**
     * Metodo que permite consultar la lista de tareas de diferentes niveles por
     * medio de la tarea padre
     *
     * @param idTareaPadre           ID tarea padre a consultar
     * @param idPlanAperturaAnterior ID planificacion historica a filtrar
     * @return Resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTareaPorTareaPadre(Long idTareaPadre, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Metodo que registra una tarea de cronograma
     *
     * @param peticion DTO con datos a registrar
     * @return Respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    PaCronogramaTareaDTO registrarCronogramaTarea(PaCronogramaTareaDTO peticion) throws SpddExceptions;

    /**
     * Metodo para eliminar un cronograma tarea
     *
     * @param id        registro a eliminar
     * @param idProyInv ID proyecto inversion a filtrar
     * @return Respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    PaCronogramaTareaDTO eliminarCronogramaTarea(Long id, Long idProyInv) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los registros de PaCronogramaPrograma por el
     * identificador de la tarea
     *
     * @param idTarea                Long que representa el identificador de la tarea
     * @param idPlanAperturaAnterior ID planificacion historica a filtrar
     * @return una lista de PaCronogramaPrograma
     */
    PaCronogramaProgramaDTO consultarTodosPaCronogramaProgramaPorIdTarea(Long idTarea, Long idPlanAperturaAnterior);

    /**
     * Metodo que permite consultar las PaInconsistencia por filtro
     *
     * @param paInconsistenciaDTO DTO con los datos a consultar
     * @return Resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodasPaInconsistenciafiltrardo(PaInconsistenciaDTO paInconsistenciaDTO)
            throws SpddExceptions;

    // ------------------ Programacion - Cronograma ----------------------------//

    /**
     * * Metodo que permite registrar en BD la informacion de un
     * PaCronogramaPrograma
     *
     * @param peticion Objeto de tipo PaCronogramaProgramaDTO que contiene la
     *                 informacion a guradar o registrar
     * @return un objeto de tipo PaCronogramaProgramaDTO con la informacion guardada
     */
    PaCronogramaProgramaDTO registrarPaCronogramaPrograma(PaCronogramaProgramaDTO peticion);

    /**
     * Metodo que permite modificar en BD la informacion de un PaCronogramaPrograma
     *
     * @param peticion Objeto de tipo PaCronogramaProgramaDTO que contiene la
     *                 informacion a modificar
     * @return un objeto de tipo PaCronogramaProgramaDTO con la informacion
     * modificada
     */
    PaCronogramaProgramaDTO modificarPaCronogramaPrograma(PaCronogramaProgramaDTO peticion);

    // ------------------ Programacion - Cronograma ----------------------------//

    /**
     * Metodo que permite obtener todos los PaIndicadores por idPdd, vigencia y
     * entidad
     *
     * @param peticion DTO con los datos a filtrar
     * @return Resultados obtenidos
     */
    GenericoDTO obtenerTodosPaIndicadorPorIdPddVigenciaYEntidad(PaIndicadorDTO peticion);

    /**
     * Metodo que permite obtener un PaActUbiDesagregacion por su id
     *
     * @param idDesagrega ID desagregacion a consultar
     * @return Desagregacion obtenida
     */
    PaActUbiDesagregacionDTO obtenerPaActUbiDesagregacionPorId(Long idDesagrega);

    /**
     * Metodo que permite gaurdar un PaActUbiDesagregacion
     *
     * @param peticion DTO con datos a registrar
     * @return Respuesta proceso
     */
    PaActUbiDesagregaAnuaDTO registrarPaActUbiDesagregacion(PaActUbiDesagregaAnuaDTO peticion);

    /**
     * Metodo que permite obtener el total amgnitud distribuido por ubicacion de
     * inversion por idPaActividad
     *
     * @param idPaActividad          ID actividad a filtrar
     * @param idPlanAperturaAnterior ID historico planificacion a filtrart
     * @return Actividad encontrada
     */
    BpProyInvActividadDTO obtenerTotalMagnitudDistribuidaUbicacionesInversionPorActividad(Long idPaActividad, Long idPlanAperturaAnterior);

    /**
     * Metodo que permite copiar todos los PddMpIndicadorEntidad filtrados por plan
     * de desarrollo distrital o local segun el caso a la tabla PaIndicador.
     * <p>
     * Tener en cuenta que Esta copia solo se realiza si la vigencia seleccionada
     * concuerda con el año parametrizado en el sistema
     *
     * @param peticion objeto de tipo PaIndicadorDTO con la informacion necesaria
     *                 para filtrar
     * @return una respuestaDTO
     */
    GenericoDTO copiarTodosPddMpIndicadorEntidadToPaIndicador(PaIndicadorDTO peticion);

    /**
     * Metodo que permite obtener el total de los recursos distribuidos en todas las
     * ubicaciones de un proyecto
     *
     * @param idProyInversion ID planificacion a consultar
     * @param anioFiltro      Vigencia a consultar
     * @return Resultado obtenido
     */
    PaActUbiDesagregacionDTO obtenerTotalRecursosDistribuidoPorProyecto(Long idProyInversion, Long anioFiltro);

    /**
     * Metodo que permite filtrar por algun campo en especifico Metodo que permite
     * la comunicación entre el appData y el appCore para filtrar por algun campo en
     * especifico
     *
     * @param peticion objeto de tipo PaIndicadorDTO con la informacion para filtrar
     *                 u ordenar
     * @return resultados obtenidos
     */
    GenericoDTO consultarTodosPaIndicadorfiltradosPorCampo(PaIndicadorDTO peticion);

    /**
     * Metodo que permite consultar la sumatoria de las vigencias de cada una de las
     * anualizaciones de las ubicaciones que estan asociadas a actividades que
     * tengan el mismo indicador Metodo que permite la comunicación entre el appData
     * y el appCore para consultar la sumatoria de las vigencias de cada una de las
     * anualizaciones de las ubicaciones que estan asociadas a actividades que
     * tengan el mismo indicador
     *
     * @param peticion DTO con Long que representa el identificador del paIndicador que
     *                 quiero consular
     * @return un objeto de tipo GenericoDTO con las anualizaciones
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarSumatoriaDeMagnitudesDeIndicadorALPorIdPaIndicador(PaIndicadorDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener una lista de BpProyInvEtnico por idPoblacion
     *
     * @param idPoblacion ID poblacion a filtrar
     * @return Resultados obtenidos
     */
    GenericoDTO obtenerTodosBpProyInvEtnicoPorIdPoblacion(Long idPoblacion);

    /**
     * Permite obtener un PaIndicador por su id
     *
     * @param idPaIndicador ID indicador a filtrar
     * @return Resultado obtenido
     */
    PaIndicadorDTO obtenerPaIndicadorPorId(Long idPaIndicador);

    /**
     * Permite eliminar los temas tranversales a una ubicación
     *
     * @param idUbicacion Long que representa el identificador de la ubicación
     * @param idProyInv   ID proyecto inversion a filtrar
     * @return un objeto de tipo PaActUbiTransvDTO con la información
     * correspondiente
     * @throws JsonProcessingException excepcion validar json
     * @throws SpddExceptions          excepcion general
     */
    PaActUbiTransvDTO eliminarTodosTemasTransversalesPorUbicacion(Long idUbicacion, Long idProyInv)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite modificar una ubicación
     *
     * @param peticion objeto de tipo PaActUbicacionDTO con la información a
     *                 modificar
     * @return un objeto de tipo PaActUbicacionDTO con la información modificada
     * @throws JsonProcessingException excepcion validar json
     * @throws SpddExceptions          excepcion general
     */
    PaActUbicacionDTO modificarPaActUbicacion(PaActUbicacionDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite modificar o agregar la justificación de una inconsistencia
     *
     * @param peticion un objeto de tipo PaInconsistenciaDTO con la información a
     *                 modificar
     * @return un objeto de tipo PaInconsistenciaDTO con la información modificada
     * @throws SpddExceptions excepcion general
     */
    PaInconsistenciaDTO modificarJustificacionInconsistencia(PaInconsistenciaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite validar las inconsistencias y poder realizar el cierre de
     * ellas.
     *
     * @param idsInconsistenciasConcatenadas String que representa los
     *                                       identificadores de las inconsistencias
     *                                       que se desean cerrar
     * @param idProyInv                      ID proyecto inversion a filtrar
     * @param tipoPlanAccion                 tipo plan de accion donde se está realizando la accion
     * @param rolusuario                     Rol del usuario que ejecuta la accion
     * @return una objeto de tipo RespuestaDTO con la informacion del cierre de las inconsistencias
     */
    RespuestaDTO validarInconsistenciasAlertar(String idsInconsistenciasConcatenadas, Long idProyInv, String tipoPlanAccion, String rolusuario);

    /**
     * Obtiene un mensaje con los proyectos que están desactualizados en PA con las nuevas versiones generadas en BP
     *
     * @param codigoEntidad    codigo entidad a consultar
     * @param idPlanDesarrollo id plan desarrollo asociado a los proyectos
     * @param vigencia         vigencia para el presupuesto asignado
     * @param esAlcaldia       indica si lo está realizando una alcaldia o entidad distrital
     * @return Mensaje con codigo respuesta 200 si no encuentra proyectos desactualizados y 500 si encuentra al menos uno
     */
    RespuestaDTO proyectosDesactualizadosFichaEbi(String codigoEntidad, Integer idPlanDesarrollo, Long vigencia, boolean esAlcaldia);

    /**
     * Metodo que permite la consulta de todas las tareas cuyo tipo sea desagregar
     *
     * @param idProyInversion            ID proyecto inversion a filtrar
     * @param vigencia                   Vigencia a filtrar
     * @param idTipoTarea                ID tipo tarea a filtrar
     * @param idLsEstadoTarea            ID estado tarea a filtrar
     * @param idPlanAperturaAnteriorLong ID planificacion historica a filtrar
     * @return Resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerPonderacionDeTareasDesagregar(Long idProyInversion, Long vigencia, Long idTipoTarea,
                                                     Long idLsEstadoTarea, Long idPlanAperturaAnteriorLong) throws SpddExceptions;

    /**
     * Metodo que permite guardar en la base de datos campos agregados en
     * desagregacion reprogramacion
     *
     * @param peticion DTO con los datos a registrar
     * @return respuesta obtenida
     */
    PaActUbiDesagregacionDTO registrarPaActUbiDesagregacionReprogramacion(PaActUbiDesagregacionDTO peticion);

    /**
     * Metodo que permite crear todas las inconsistencias de un momento de PA
     *
     * @param peticion un objeto de tipo PaInconsistenciaDTO con el momento y la
     *                 vigencia de registro de inconsistencia
     * @return un objeto de tipo PaInconsistenciaDTO con la información
     * correspondiente
     */
    PaInconsistenciaDTO registrarInconsistencias(PaInconsistenciaDTO peticion);

    /**
     * Metodo que permite actualizar Inconsistencias SP
     *
     * @param peticion objeto de tipo PaInconsistenciaDTO que contiene la informacion a actualizar
     * @return objeto de tipo PaInconsistenciaDTO que contiene la informacion actualizada
     */
    PaInconsistenciaDTO actualizaInconsistenciasSP(@RequestBody PaInconsistenciaDTO peticion);

    /**
     * Metodo que permite obtener todos los PaActUbiDesagregacion por idDesagrega
     *
     * @param idDesagrega            ID desagregacion a filtrar
     * @param idPlanAperturaAnterior ID planificacion historica a filtrar
     * @return resultados obtenidos
     */
    GenericoDTO obtenerTodosPaActUbiDesagregacionPorIdDesagrega(Long idDesagrega, Long idPlanAperturaAnterior);

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * modificar un PaActUbiDesagregacion
     *
     * @param peticion DTO con datos a modificar
     * @return respuesta obtenida
     */
    PaActUbiDesagregacionDTO modificarPaActUbiDesagregacion(PaActUbiDesagregacionDTO peticion);

    /**
     * Metodo que permite consultar la sumatoria de las magnitudes de grupo etario
     * por actividad
     *
     * @param idPaActividad Long que representa el identificador de la actividad
     * @param idPoblacion   Long que representa el identificador del grupo etario
     * @return BigDecimal con el resultado de las sumatorias
     */
    BigDecimal obtenerTotalPorActividadYGrupoEtario(Long idPaActividad, Long idPoblacion);

    /**
     * Metodo que permite obtener PaAfsPlanAperturaDTO por idPdd, vigencia y
     * codigoEntidad
     *
     * @param peticion DTO con datos a filtrar
     * @return Resultado obtenido
     */
    PaAfsPlanAperturaDTO obtenerPaAfsPlanAperturaPorIdPddVigenciaYCodigoEntidad(PaAfsPlanAperturaDTO peticion);

    /**
     * Metodo que permite abrir o cerrar el plan de apertura
     *
     * @param peticion DTO con datos a filtrar
     * @return Resultado obtenido
     */
    PaAfsPlanAperturaDTO abrirCerrarPaAfsPlanApertura(PaAfsPlanAperturaDTO peticion);

    /**
     * Metodo que permite consumir el reporte consolidado con los parámetros enviados
     *
     * @param peticion DTO con datos a filtrar
     * @return Resultado obtenido en base64 o respuesta consumo
     */
    RespuestaReporteDTO generarReporteConsolidado(PaAfsPlanAperturaDTO peticion);

    /**
     * Metodo que permite obtener un objeto de PaAfsPlanApertura por la convinacion de la planificacion y entidad
     *
     * @param peticion DTO con datos a filtrar
     * @return Resultado obtenido
     */
    PaAfsPlanAperturaDTO obtenerPaAfsPlanAperturaPorPlanificacionYEntidad(PaAfsPlanificacionDTO peticion);

    /**
     * Metodo que permite obtener un objeto de PaAfsPlanApertura por la combinación de la planificacion y entidad
     * Solo se reciben esos parámetros
     *
     * @param peticion Planificacion
     * @return plan apertura encontrada
     */
    PaAfsPlanAperturaDTO obtenerPaAfsPlanAperturaPorPlanificacionYEntidadSolamente(PaAfsPlanificacionDTO peticion);

    /**
     * Metodo que permite obtener los grupos etario por actividad
     *
     * @param idActividad id de la actividad
     * @return GenericoDTO
     */
    GenericoDTO obtenerGrupoEtarioPorActividad(Long idActividad);

    /**
     * Metodo que permite obtener los temas transverslaes por actividad
     *
     * @param idActividad            id de la actividad
     * @param idPlanAperturaAnterior ID planificacion historica a filtrar
     * @return GenericoDTO
     */
    GenericoDTO obtenerTemasTransversalesActividad(Long idActividad, Long idPlanAperturaAnterior);

    /**
     * Obtiene la actividad asociada de acuerdo al ID
     *
     * @param idActividad id de la actividad
     * @return registro encontrado
     */
    PaActividadAsociadaDTO obtenerActividadAsociadaPorId(Long idActividad);

    /**
     * Elimina la ubicación asociada a una actividad
     *
     * @param peticion id de la ubicacion
     * @return vacio
     */
    PaActUbicacionDTO eliminarPaUbicacionAsociada(PaActUbicacionDTO peticion);


    /**
     * Metodo que permite sp Consultar Con Maestro
     *
     * @param usuario String que contiene el usuario para filtrar la consulta
     * @return un objeto de tipo RespuestaDTO que contiene la informacion filtrada
     */
    RespuestaDTO spConsultaConMaestro(String usuario);

    /**
     * Metodo que permite sp Consulta el Peso
     *
     * @return un objeto de tipo RespuestaDTO que contiene el peso consultado
     */
    RespuestaDTO spConsultaPeso();

    /**
     * Metodo que permite sp Inserta Maestro
     *
     * @param peticion objeto de tipo JobFichaEbi que contiene la informacion a insertar
     * @return un objeto de tipo RespuestaDTO que contiene la informacion insertada
     */
    RespuestaDTO spInsertaMaestro(JobFichaEbi peticion);

    /**
     * Metodo que permite generar Reporte Consolidado
     *
     * @param job objeto de tipo JobFichaEbi que contiene la informacion necesaria para generar el reporte
     * @return un objeto de tipo RespuestaReporteDTO que contiene el reporte filtrado
     * @throws IOException excepción al intentar leer o escribir en un archivo
     */
    RespuestaReporteDTO generarReporteConsolidado(JobFichaEbi job) throws IOException;

    /**
     * Metodo que permite notificar al jefe de la entidad que un seguimiento de indicador
     * pasó a estado "devuelto"
     *
     * @param peticion mensaje, codigo de la entidad e indicador relacionado a la notificación
     * @return respuesta
     */
    GenericoDTO notificarEstadoDevuelto(BuzonNotificacionesDTO peticion);

    /**
     * Servicio que retorna si la ubicación consultada tiene temas transversales, equipamiento y/o politica publica
     *
     * @param idPaUbicacion ID ubicación a consultar
     * @return Generico con ubicación y asociaciones encontradas
     */
    GenericoDTO consultarAsociacionesUbicacion(Long idPaUbicacion);
}
