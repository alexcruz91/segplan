package co.gov.sdp.spdd.core.pa.icontroller.seguimiento;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.ReportesParamsDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.web.bind.annotation.RequestBody;

import java.sql.SQLException;

/**
 * Interface del controlador que expone los servicios al cliente de las consultas
 * utilizadas por el componente Seguimiento IPA
 *
 * @author Nicolas Zuluaga
 * @version 1.0 02/02/2021
 */
public interface IPASeguimientoController {

    /**
     * Metodo que permite obtener ttodos los PaCrp por idProyInversion
     *
     * @param codigoEntidad            codigo de entidad a filtrar
     * @param codigoProyecto           codigo del proyecto a filtrar
     * @param idActividad              ID actividad a filtrar
     * @param vigencia                 Vigencia a filtrar
     * @param idPlanValidacionAnterior Plan validacion historico en caso de que aplique
     * @return Generico con resultados obtenidos
     */
    GenericoDTO obtenerTodosPaCrpPorIdProyInversionFiltrado(
            String codigoEntidad, Long codigoProyecto, Long idActividad, Long vigencia, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite modificar un paIndicador
     *
     * @param peticion DTO con los datos a modificar
     * @return Indicador modificado
     * @throws JsonProcessingException error
     */
    PaIndicadorDTO modificarPaIndicadorSeguimiento(PaIndicadorDTO peticion) throws JsonProcessingException;

    /**
     * Metodo que permite consultar un PaIndicador por su id
     *
     * @param idPaIndicador Long que contiene el id del pa indicador para filtrar la consulta
     * @return objeto de tipo PaIndicadorDTO que contiene la informacion de los pa indicadores
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaIndicadorDTO obtenerPaIndicadorPorIdSeguimiento(Long idPaIndicador) throws SpddExceptions;

    /**
     * Metodo que permite consultar un PaIndSeguimientoDTO por su id
     *
     * @param idSegInd Long que contiene el id de seguimiento indicador para filtrar la consulta
     * @return un objeto de tipo PaIndSeguimientoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaIndSeguimientoDTO obtenerPaIndSegPorId(Long idSegInd) throws SpddExceptions;

    /**
     * Metodo que permite eliminar un PaIndSeguimientoDTO por su id
     *
     * @param idSegInd Long que contiene el id de seguimiento indicador para filtrar la consulta
     * @return seguimientos actuales
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO eliminarPaIndSegPorId(Long idSegInd) throws SpddExceptions;


    /**
     * Metodo que permite consultar Pa Acta, Ubicacion, Seguimiento, Pobblacion,  Por Id Pa Ubicacion
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    GenericoDTO consultarPaActUbiSegPobPorIdPaUbicacion(Long idPaUbicacion);

    /**
     * Metodo que permite consultar los indicadores de la estructura de un pdd
     *
     * @param peticion DTO con los datos a consultar
     * @return Generico con resultados obtenidos
     */
    GenericoDTO obtenerIndicadorPDDSeguimiento(PaIndicadorDTO peticion);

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
    RespuestaDTO copiarPddMpIndicadorEntidadToPaIndicadorSeguimiento(PaIndicadorDTO peticion);

    /**
     * Metodo que permite registrar en BD un PaCRP
     *
     * @param peticion DTO con los datos a registrar
     * @return CRP registrado
     */
    PaCrpDTO registrarPaCrp(PaCrpDTO peticion);

    /**
     * Metodo que permite guardar un registro de PaActUbiSegMag
     *
     * @param peticion objeto de tipo PaActUbiSegMagDTO con la informacion a guardar
     * @return un objeto de tipo PaActUbiSegMagDTO con la informacion guardada
     */
    PaActUbiSegMagDTO registrarPaActUbiSegMag(PaActUbiSegMagDTO peticion);

    /**
     * Metodo que permite modificar un registro de PaActUbiSegMag
     *
     * @param peticion objeto de tipo PaActUbiSegMagDTO con la informacion a
     *                 modificar
     * @return un objeto de tipo PaActUbiSegMagDTO con la informacion modificada
     */
    PaActUbiSegMagDTO modificarPaActUbiSegMag(PaActUbiSegMagDTO peticion);

    /**
     * Metodo que permite registrar en BD un PaCrpActividadSeg
     *
     * @param peticion DTO con los datos a registrar
     * @return CRP actividad registrado
     */
    PaCrpActividadSegDTO registrarPaCrpActividadSeg(PaCrpActividadSegDTO peticion);

    /**
     * Metodo que permite editar en BD un PaCrpActividadSeg
     *
     * @param peticion DTO con los datos a editar
     * @return CRP Actividad editado
     */
    PaCrpActividadSegDTO editarPaCrpActividadSeg(PaCrpActividadSegDTO peticion);

    /**
     * Metodo que permite obtener todos los PaTareaSeg por idTarea y filtrado
     *
     * @param peticion DTO con los datos a obtener
     * @return Generico con datos obtenidos
     */
    GenericoDTO obtenerPaTareaSegPorIdTareaFiltrado(PaTareaSegDTO peticion);

    /**
     * Metodo que permite registrar un PaTareaSeg
     *
     * @param peticion DTO con los datos a registrar
     * @return Tarea seguimiento registrado
     */
    PaTareaSegDTO registrarPaTareaSeg(PaTareaSegDTO peticion);

    /**
     * Metodo que permite obtener la información del cronograma de seguimiento de
     * tareas para el seguimiento por id del proyecto de inversión
     *
     * @param idProyInversion          ID proyecto inversion a filtrar
     * @param vigencia                 Vigencia a filtrar
     * @param idTipoTarea              Tipo de tarea a filtrar
     * @param idLsEstadoTarea          Estado de la tarea a filtrar
     * @param idPlanValidacionAnterior ID validacion en caso de que aplique
     * @return DTO con los datos obtenidos
     */
    PaCronogramaTareaDTO obtenerCronogramaSeguimientoTareas(
            Long idProyInversion, Long vigencia,
            Long idTipoTarea, Long idLsEstadoTarea, Long idPlanValidacionAnterior);

    /**
     * Método que elimina el seguimiento de una tarea de acuerdo a la fecha de planificacion activa
     *
     * @param idTarea  ID tarea a consultar
     * @param vigencia vigencia a filtrar
     * @return respuesta obtenida de la eliminación
     */
    GenericoDTO eliminiarTareaSegPorTareaYVigenciaPlanificacion(Long idTarea, Long vigencia);

    /**
     * Metodo que permite consultar Todos Pa Cronograma Programa Por Id Tarea
     *
     * @param idTarea                  Long que contiene el id de la tarea para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return objeto de tipo PaCronogramaProgramSegDTO que contiene la informacion filtrada
     */
    PaCronogramaProgramSegDTO consultarTodosPaCronogramaProgramaPorIdTarea(Long idTarea, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite registrar un PaActUbiSegPob
     *
     * @param peticion un objeto de tipo PaActUbiSegPobDTO con la información a
     *                 registrar
     * @return un objeto de tipo PaActUbiSegPobDTO con la información registrada o
     * null en caso contrario
     */
    PaActUbiSegPobDTO registrarPaActUbiSegPob(PaActUbiSegPobDTO peticion);

    /**
     * Metodo que permite modificar un objeto de tipo PaActUbiSegPobDTO
     *
     * @param peticion un objeto de tipo PaActUbiSegPobDTO con la información a
     *                 editar
     * @return un objeto de tipo PaActUbiSegPobDTO con la información
     * correspondiente
     */
    PaActUbiSegPobDTO editarPaActUbiSegPob(PaActUbiSegPobDTO peticion);

    /**
     * Metodo que permite obtener todos los registros de PaActUbiSegMagVig por medio
     * del identificador de pa ubicacion y el año de financiacion de
     * PaActUbiSegMagVig
     * <p>
     * Nota: Este endpoint es utilizado para la pantalla de entidades
     *
     * @param peticion objeto de tipo PaActUbiSegMagDTO con los datos para filtrar
     * @return una lista de PaActUbiSegMagVig
     */
    GenericoDTO consultarTodosPaActUbiSegMagVigPorIdPaUbicacionYAnioFinanciacionParaEntidades(
            PaActUbiSegMagDTO peticion);

    /**
     * Metodo que permite obtener un PaActUbiSegMag por medio de su identificador
     * principal
     *
     * @param idUbiSeg Long que representa el identificador principal
     * @return un objeto tipo PaActUbiSegMagDTO
     */
    PaActUbiSegMagDTO consultarPaActUbiSegMagPorId(Long idUbiSeg);

    /**
     * Metodo que permite obtener un PaActUbiSegMag por medio de su idPaUbicacion
     *
     * @param idPaUbicacion            ID ubicacion a filtrar
     * @param idPlanValidacionAnterior ID plan validacion en caso de que aplique
     * @param idPlanificaion           ID planificacion a filtrar
     * @return un objeto tipo PaActUbiSegMagDTO con datos obtenidos
     */

    PaActUbiSegMagDTO obtenerUbicacionPorIdPaUbicacion(Long idPaUbicacion, Long idPlanValidacionAnterior, Long idPlanificaion);

    /**
     * Metodo que permite cosultar la sumatoria o consolidado de las magnitudes
     * contratadas y entregadas de todas las ubicaciones de una actividad segun el
     * año y el año del filtro
     *
     * @param peticion objeto de tipo PaActUbiSegMagDTO con los datos necesario para
     *                 realizar el filtro de los datos
     * @return un objeto de tipo PaActUbiSegMagDTO con los datos concatenados
     */
    PaActUbiSegMagDTO consultarConsolidadoDeMaginitudPorActividad(PaActUbiSegMagDTO peticion);

    /**
     * Metodo que permite cosultar la sumatoria o consolidado de las recursos
     * ejecutados tanto para el año actual como para las reservas de todas las
     * ubicaciones de una actividad segun el año del filtro.
     *
     * @param peticion objeto de tipo PaActUbiSegMagDTO con los datos necesario para
     *                 realizar el filtro de los datos
     * @return un objeto de tipo PaActUbiSegMagDTO con los datos correspondientes
     */
    PaActUbiSegMagVigDTO cosultarConsolidadoDeRecursosPorActividad(PaActUbiSegMagDTO peticion);

    /**
     * Metodo que permite cosultar la sumatoria o consolidado de las recursos
     * ejecutados tanto para el año actual como para las reservas de todas las
     * ubicaciones de todas las actividad de un proyecto de inversion segun el año
     * del filtro.
     *
     * @param peticion objeto de tipo PaActUbiSegMagDTO con los datos necesario para
     *                 realizar el filtro de los datos
     * @return un objeto de tipo PaActUbiSegMagDTO con los datos correspondientes
     */
    PaActUbiSegMagVigDTO cosultarConsolidadoDeRecursosPorProyecto(PaActUbiSegMagDTO peticion);

    /**
     * Metodo que permite obtener todos los registros de PaActUbiSegMag por medio
     * del identificador de pa ubicacion y el año de financiacion
     * <p>
     * Nota: Este endpoint es utilizado para la pantalla de alcaldias locales
     *
     * @param peticion objeto de tipo PaActUbiSegMagDTO con los datos para filtrar
     * @return una lista de PaActUbiSegMag
     */
    GenericoDTO consultarTodosPaActUbiSegMagPorIdPaUbicacionYAnioFinanciacionParaAlcaldias(
            PaActUbiSegMagDTO peticion);

    /**
     * Metodo que permite consultar el consolidado de los recursos (compromisos y
     * giros) tanto por proyecto como por actividad.
     *
     * @param peticion objeto de tipo PaActUbiSegMagDTO con los datos necesarios
     *                 para calcular el consolidado
     * @return un objeto de tipo PaActUbiSegMagDTO con la informacion
     * correspondiente
     */
    PaActUbiSegMagDTO consultarConsolidadoDeRecursosPorProyectoYActividadParaAlcaldias(
            PaActUbiSegMagDTO peticion);

    /**
     * Metodo que permite consultar todos los registros de PaActUbiSegMagVig segun
     * el identificador de ubiSeg
     * <p>
     * Nota: Este endpoint es utilizado para la pantalla de alcaldias locales
     *
     * @param idPaActividad            ID actividad para encontrar ubicaciones programadas para seguimiento
     * @param vigencia                 Vigencia a filtrar
     * @param idUbiSeg                 Long que representa el identificador de la tabla principal
     * @param idPlanificacion          ID planificacion a filtrar
     * @param idPlanValidacionAnterior ID plan validacion historico a filtrar
     * @return un genericoDTO con los dtaos correspondientes
     */
    GenericoDTO consultarTodosPaActUbiSegMagVigPorIdUbiSegParaAlcaldias(
            Long idPaActividad, Long vigencia, Long idUbiSeg, Long idPlanificacion, Long idPlanValidacionAnterior);

    /**
     * metodo que permite consultar todos los registros de proyectos de inversion
     * asociados a Plan de accion.
     * <p>
     * Nota: este metodo consultar informacion presupuestal de los proyectos de
     * inversion (compromisos-EjecucionReservas-Giros)
     *
     * @param peticion objeto de tipo PaProyInvAsociadoDTO con la informacion
     *                 necesario para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion encontrada
     */
    GenericoDTO consultarTodosBpProyectosInversionAsociadosAPA(PaProyInvAsociadoDTO peticion);

    /**
     * Metodo que permite registrar seguimiento de un indicador
     *
     * @param peticion un objeto tipo PaIndSeguimientoDTO con la información a
     *                 registrar
     * @return un objeto de tipo PaIndSeguimientoDTO con la información registrada
     */
    PaIndSeguimientoDTO registrarPaIndSeguimiento(PaIndSeguimientoDTO peticion);

    /**
     * Metodo que permite obtener los datos de la tabla PaIndSeguimientoDTO
     *
     * @param idIndicador              Long id del indicador
     * @param idValidacion             Id plan validacion a filtrar
     * @param idPlanValidacionAnterior ID validacion historico a filtrar
     * @return un objeto de tipo PaIndSeguimientoDTO con la información registrada
     */
    PaIndSeguimientoDTO buscarPorIndicador(Long idIndicador, Long idValidacion, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite modificar el seguimiento de un indicador
     *
     * @param peticion un objeto de tipo PaIndSeguimientoDTO con la información a
     *                 registrar
     * @return un objeto de tipo PaIndSeguimientoDTO con la información registrada
     */
    PaIndSeguimientoDTO modificarPaIndSeguimiento(PaIndSeguimientoDTO peticion);


    /**
     * Metodo que permite consultar todos los registros de proyectos de inversion
     * aociado a Plan de accion de manera historica.
     *
     * @param peticion objeto de tipo PaProyInvAsociadoDTO con la informacion
     * @return Generico con lista de proyectos para PA historico
     */
    GenericoDTO consultarTodosBpProyectosInversionAsociadosAPAHistorico(@RequestBody PaProyInvAsociadoDTO peticion);

    /**
     * Metodo que permite registrar un PaActUbiSegCond
     *
     * @param peticion DTO con los datos a registrar
     * @return Dato registrado
     */
    PaActUbiSegCondDTO registrarPaActUbiSegCond(PaActUbiSegCondDTO peticion);

    /**
     * Metodo que permite consultar el seguimiento de los indicadores
     *
     * @param peticion un objeto PaIndSeguimientoDTO con la información necesaria
     *                 para consultar seguimiento
     * @return un objeto de tipo GenericoDTO con la información necesaria
     */
    GenericoDTO consultarSeguimientoIndicadoresEntidad(PaIndicadorDTO peticion);

    /**
     * Metodo que permite obtener la fecha de corte para cronograma de tareas
     *
     * @param peticion DTO con los datos a filtrar
     * @return Planificacion encontrada
     */
    PaAfsPlanificacionDTO obtenerFechaCorteCronogramaTareas(PaAfsPlanificacionDTO peticion);

    /**
     * Metodo que permite obtener todos los meses ejecutados en seguimiento de
     * cronograma
     *
     * @param peticion DTO con los datos a filtrar
     * @return Generico con resultados obtenidos
     */
    GenericoDTO obtenerTodosMesEjecutadoEnFechaCorte(PaAfsPlanificacionDTO peticion);

    /**
     * Obtiene las actividades a las que se les hizo programación de acuerdo al añovigente del
     * parámetro general
     *
     * @param idProyInversion          ID proyecto de inversión
     * @param idPlanValidacionAnterior ID plan validacion historico a filtrar
     * @param vigencia                 vigencia para planificaciones anteriores
     * @return Generico con lista de actividades programadas
     */
    GenericoDTO consultarTodosPaActividadAsociadaPorIdProyInversion(Long idProyInversion, Long idPlanValidacionAnterior, Long vigencia);

    /**
     * Método que permite obtener todas las actividades asociadas filtradas en el módulo de PA
     * Ubicación de la inversión QUE ESTÉN PROGRAMADAS
     *
     * @param peticion un objeto de tipo PaActividadAsociadaDTO con la información
     *                 necesaria para el filtrado
     * @return un objeto de tipo PaActividadAsociadaDTO con la información
     * correspondiente
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerTodosPaActividadAsociadaPorFiltroUbicacionInversionProgramadas(PaActividadAsociadaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar las ubicaciones por medio de la dirección y que estén programadas
     *
     * @param peticion un objeto de PaActUbicacionDTO con la información necesaria
     *                 para el filtro
     * @return un objeto de tipo GenericoDTO con la lista de direcciones
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerPaActUbicacionPorIdActividadyDireccionProgramadas(PaActUbicacionDTO peticion) throws SpddExceptions;

    /**
     * Método que me permite consultar las ubicaciones relacioandas a las
     * actividades asociadas SIEMPRE QUE ESTÉN PROGRAMADAS de acuerdo al año de vigencia del
     * parámetro general
     *
     * @param idPaActividad            Identificador de la actividad asociada
     * @param vigencia                 Vigencia a filtrar
     * @param idPlanValidacionAnterior ID plan validacion en caso de que aplique
     * @return Lista con las ubicaciones
     */
    GenericoDTO consultarTodosPaActUbicacionPorIdPaActividad(Long idPaActividad, Long vigencia, Long idPlanValidacionAnterior);

    /**
     * Peticion que permite obtener el pdd saliente siempre y cuanto la vigencia
     * enviada como parametro sea el primer año del plan de desarrollo vigente, y
     * que este año tambien concuerde con el año vigente del sistema.
     * <p>
     * Tener en cuenta que el plan de desarrollo saliente es el plan de desarrollo
     * inmediatamente anterior al vigente.
     *
     * @param idPlanDesarrolloVigente Long que representa el identificador del plan
     *                                de desarrollo vigente
     * @param vigencia                Long que representa el año o vigencia
     *                                seleccionada en los filtros
     * @return un objeto de tipo PddDTO correspondiente al pdd saliente
     */
    PddDTO consultarPddSaliente(Long idPlanDesarrolloVigente, Long vigencia);

    /**
     * Metodo que permite obtener todos PaTareaSeg por idTarea
     * Peticion que permite obtener el pdl saliente siempre y cuanto la vigencia
     * enviada como parametro sea el primer año del plan de desarrollo local
     * vigente, y que este año tambien concuerde con el año vigente del sistema.
     * <p>
     * Tener en cuenta que el plan de desarrollo local saliente es el plan de
     * desarrollo local inmediatamente anterior al vigente.
     *
     * @param idPlanDesarrolloLocalVigente Long que representa el identificador del
     *                                     plan de desarrollo local vigente
     * @param vigencia                     Long que representa el año o vigencia
     *                                     seleccionada en los filtros
     * @return un objeto de tipo PdlDTO correspondiente al pdd saliente
     */
    PdlDTO consultarPdlSaliente(Long idPlanDesarrolloLocalVigente, Long vigencia);

    /**
     * Metodo que permite obtener todos PaTareaSeg por idTarea y fechas
     *
     * @param idTarea ID tarea a filtrar
     * @return Generico con resultados obtenidos
     */
    GenericoDTO obtenerPaTareaSegPorIdTarea(Long idTarea);

    /**
     * Metodo que permite obtener el seguimiento de las magnitudes asociadas a una ubicación
     *
     * @param idPaUbicacion            ID ubicacion a filtrar
     * @param vigencia                 Vigencia de planificación a filtrar
     * @param idPlanValidacionAnterior ID plan validacion historico a filtrar
     * @return Generico con resultados obtenidos
     */
    GenericoDTO consultarPaActUbiSegMagPorIdPaUbicacion(Long idPaUbicacion, Long vigencia, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener todos los PaActUbiDesagregaAnua por el idPaUbicacion
     *
     * @param idPaUbicacion ID ubicacion a filtrar
     * @return Generico con resultados obtenidos
     */
    GenericoDTO obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacion(Long idPaUbicacion);

    /**
     * Metodo que obtiene la población atendida de acuerdo al idUbiEtario y idPaUbicacion
     *
     * @param idUbiEtario              id ubi etario
     * @param vigencia                 vigencia de planificacion a filtrar
     * @param idPaUbicacion            id pa poblacion
     * @param idPlanValidacionAnterior ID plan validacion historico a filtrar
     * @return Generico con lista PA_ACT_UBI_SEG_POB
     */
    GenericoDTO obtenerPoblacionAtendidaEtarioUbicacion(Long idUbiEtario, Long vigencia, Long idPaUbicacion, Long idPlanValidacionAnterior);

    /**
     * Método que obtiene los registros de Grupos/situaciones/condiciones/sectores asociados a población atendida
     *
     * @param idSegPob                 id población atendida
     * @param idPlanValidacionAnterior ID plan validacion historico a filtrar
     * @return Generico con lista de PaActUbiSegCond
     */
    GenericoDTO obtenerGrupoAtendidoPorIdSegPob(Long idSegPob, Long idPlanValidacionAnterior);

    /**
     * Metodo que edita registro de Grupos/situaciones/condiciones/sectores
     *
     * @param peticion registro a editar
     * @return respuesta
     */
    PaActUbiSegCondDTO editarPaActUbiSegCond(PaActUbiSegCondDTO peticion);

    /**
     * Metodo que elimina registro de Grupos/situaciones/condiciones/sectores
     *
     * @param idSegCond ID del registro a eliminar
     * @return respuesta
     */
    PaActUbiSegCondDTO eliminarPaActUbiSegCond(Long idSegCond);

    /**
     * Metodo que obtiene la lista de grupos etarios de acuerdo al ubi etario
     *
     * @param idUbiEtario id ubi etario
     * @return Generico que incluye la lista
     */
    GenericoDTO obtenerEtarioGrupoPorIdUbiEtario(Long idUbiEtario);

    /**
     * Metodo que permite calcular la suma de compromisos de una ubicacion en todas las actividases del proyecto
     *
     * @param idPaUbicaciones          Concatenacion de ubicaciones a filtrar
     * @param actividadSeleccionada    actividad a filtrar
     * @param idProyInversion          ID proyecto inversion a filtrar
     * @param idPlanValidacionAnterior ID plan validacion historico a filtrar
     * @return Generico con la sumatoria obtenida
     */
    GenericoDTO sumaCompromisosingresadosNivelUbicacionDeActivDelProy(
            String idPaUbicaciones, String actividadSeleccionada, Long idProyInversion, Long idPlanValidacionAnterior);

    /**
     * Metodo que obtiene uno o más argumento de lista simple según filtro
     *
     * @param filtro filtro a realizar
     * @return Generico con resultados obtenidos
     */
    GenericoDTO obtenerArgumentoListaSimplePorFiltro(String filtro);

    /**
     * Metodo que obtiene el seguimiento de una magnitud por fecha y ubicacion
     *
     * @param idUbiSeg        ID del registro a filtrar
     * @param idPlanificacion ID planificacion a filtrar
     * @return DTO con resultado obtenido
     */
    PaActUbiSegMagDTO consultarPaActUbiSegMagPorIdPaUbicacionYPlanificacion(Long idUbiSeg, Long idPlanificacion);

    /**
     * Metodo que permite cambiar el estado de la actividad seleccionada
     *
     * @param idEstado      ID del estado a filtrar
     * @param idPaActividad ID de la actividad a filtrar
     * @return Generico con resultados obtenidos
     */
    GenericoDTO actualizarEstadoActividadAsociada(Long idEstado, Long idPaActividad);

    /**
     * Elimina el seguimiento de magnitudes y recursos por ubicación y planificación asociada
     *
     * @param idUbicacion     ID ubicación asociada
     * @param idPlanificacion ID planificación asociada
     * @return Respuesta
     */
    GenericoDTO eliminarSeguimientoMagnitudesPorUbicacionYPlanificacion(Long idUbicacion, Long idPlanificacion);

    /**
     * Elimina el seguimiento de poblacion por ubicación y planificación asociada
     * siempre que no tenga registros en Grupos/Condiciones/Sectores
     *
     * @param idUbicacion     ID ubicación asociada
     * @param idPlanificacion ID planificación asociada
     * @param idUbiEtario     ID ubi etario asociada
     * @return Respuesta 200 si se eliminó, 500 si tiene registros asociados
     */
    GenericoDTO eliminarSeguimientoPoblacionPorUbicacionYPlanificacion(Long idUbicacion, Long idPlanificacion, Long idUbiEtario);


    /**
     * Metodo que permite consultar todos los PaIndicadorAnualiza por idPaIndicador
     *
     * @param idPaIndicador            ID indicador a filtrar
     * @param idPlanValidacionAnterior ID plan validacion historico a filtrar
     * @param vigencia Vigencia para obtener seguimientos iguales o de años anteriores
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(
            Long idPaIndicador, Long idPlanValidacionAnterior, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los PaIndicadorAnualiza por idPaIndicador con calculos de alcaldia
     *
     * @param idPaIndicador            ID indicador a filtrar
     * @param vigencia                 Vigencia a filtrar
     * @param idPlanValidacionAnterior ID plan validacion historico a filtrar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorAlcaldia(Long idPaIndicador, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions;


    /**
     * Metodo que permite la fecha corte de un PDD
     *
     * @param idPlanDesarrollo         ID PDD a filtrar
     * @param vigencia                 vigencia a filtrar
     * @param idPlanValidacionAnterior ID plan validacion historico a filtrar
     * @return Planificacion encontrada
     * @throws SpddExceptions error
     */
    PaAfsPlanificacionDTO obtenerFechaReporte(Long idPlanDesarrollo, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite  filtro Fecha Reporte
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo  para filtrar la consulta
     * @param vigencia         Long que contiene la vigencia para filtrar la consulta
     * @param idLsProceso      Long que contiene el  id ls del proceso para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO filtroFechaReporte(Long idPlanDesarrollo, Long vigencia, Long idLsProceso) throws SpddExceptions;

    /**
     * Metodo que permite obtener la fecha Reporte Todos
     *
     * @param idPlanDesarrollo Long que contiene el id del Plan de Desarrollopara filtrar la consulta
     * @param idLsProceso      Long que contiene el id Ls Proceso para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO fechaReporteTodos(Long idPlanDesarrollo, Long idLsProceso) throws SpddExceptions;

    /**
     * Metodo que permite obtener Planificacion Por Id Desarrollo
     *
     * @param idPlanDesarrollo Long que contiene el id del Plan de Desarrollopara filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPlanificacionPorIdDesarrollo(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que crea las inconsistencia de seguimiento
     *
     * @param peticion DTO con los datos a registrar
     * @return Inconsistencia registrada
     * @throws SpddExceptions error
     * @throws SQLException   error
     */
    PaInconsistenciaDTO registrarInconsistenciasSeguimiento(PaInconsistenciaDTO peticion) throws SpddExceptions, SQLException;

    /**
     * Metodo que permite consultar Todas Pa Inconsistencia filtrado SP
     *
     * @param idPlanDesarrollo         Integer que contiene el id del Plan de Desarrollo para filtrar la consulta
     * @param vigencia                 Integer que contiene la vigencia para filtrar la consulta
     * @param codigoEntidad            String que contiene el codigo de la Entidad para filtrar la consulta
     * @param modUbicacion             String que contiene el mod Ubicacion para filtrar la consulta
     * @param modCronograma            String que contiene el mod Cronograma para filtrar la consulta
     * @param modIndicadores           String que contiene el mod Indicadores para filtrar la consulta
     * @param tipoIncosistencia        Integer que contiene el tipo de Incosistencia para filtrar la consulta
     * @param tipoAlerta               Integer que contiene el tipo Alerta para filtrar la consulta
     * @param idProyInversion          Integer que contiene el id de Proyecto Inversion para filtrar la consulta
     * @param esPdl                    Boolean que contiene el es Pdl para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id de Plan de Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SQLException excepcion general de Segplan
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
            Boolean esPdl,
            Long idPlanValidacionAnterior) throws SQLException;

    /**
     * Metodo que permite actualizar Inconsistencias Seguimiento SP
     *
     * @param peticion objeto de tipo PaInconsistenciaDTO que contiene la informacion a actualizar
     * @return objeto de tipo PaInconsistenciaDTO que contiene una respuesta de exito con los campos actualizados
     * o una respuesta de fracaso
     */
    PaInconsistenciaDTO actualizaInconsistenciasSeguimientoSP(PaInconsistenciaDTO peticion);

    /**
     * Metodo que permite ejecutar Sp Reportes
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene el reporte
     * @return un objeto de tipo GenericoDTO que contiene la ejecucion del reporte
     */
    GenericoDTO ejecutarSpReportes(ReportesParamsDTO reporteDTO);

    /**
     * Metodo que permite ejecutar Sp Reportes Version Actual
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene el reporte
     * @return un objeto de tipo GenericoDTO que contiene la ejecucion del reporte
     */
    GenericoDTO ejecutarSpReportesVersionActual(ReportesParamsDTO reporteDTO);

    /**
     * Metodo que permite consultar Archivo Temporal SP
     *
     * @param idTipo          Integer que contiene el id del Tipo para filtrar la consulta
     * @param idProyInversion Integer que contiene el id del Proyecto Inversionpara filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene el archivo temporal
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    GenericoDTO consultarArchivoTemporalSP(Integer idTipo, Integer idProyInversion) throws SQLException;

    /**
     * Metodo que permite solictar Validar Seguimiento
     *
     * @param peticion objeto de tipo PaInconsistenciaDTO que contiene ña informacion del seguimiento
     * @return un objeto de tipo GenericoDTO que contiene la validacion
     */
    GenericoDTO solictarValidarSeguimiento(PaInconsistenciaDTO peticion);

    /**
     * Metodo que permite consultar Plan Validacion Require Validar
     *
     * @param peticion objeto de tipo PaInconsistenciaDTO que contiene la informacion a validar
     * @return un objeto de tipo GenericoDTO que contiene el plan de validacion
     */
    GenericoDTO consultarPlanValidacionRequireValidar(PaInconsistenciaDTO peticion);

    /**
     * Metodo que permite validar Seguimiento PSDP
     *
     * @param peticion objeto de tipo PaInconsistenciaDTO que contiene ña informacion del seguimiento PSDP
     * @return un objeto de tipo GenericoDTO que contiene la validacion
     */
    GenericoDTO validarSeguimientoPSDP(PaInconsistenciaDTO peticion);

    /**
     * Metodo que obtiene la ponderacion de tareas por proyecto de inversion y
     * vigencia con la nueva tabla de Seguimiento
     *
     * @param idProyInversion ID proyecto inversion a filtrar
     * @param vigencia        Vigencia a filtrar
     * @return Generico con resultados obtenidos
     */
    GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionVigenciaSeguimiento(Long idProyInversion, Long vigencia);

    /**
     * Metodo que permite la consulta de todas las tareas cuyo tipo sea desagregar
     * en las nuevas tablas de Seguimiento
     *
     * @param idProyInversion          ID proyecto inversion a filtrar
     * @param vigencia                 Vigencia a filtrar
     * @param idTipoTarea              Tipo de tarea a filtrar
     * @param idLsEstadoTarea          Estado de la tarea
     * @param idPlanValidacionAnterior ID plan validacion historico a filtrar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions error
     */
    GenericoDTO obtenerPonderacionDeTareasDesagregar(
            Long idProyInversion, Long vigencia, Long idTipoTarea, Long idLsEstadoTarea, Long idPlanValidacionAnterior) throws SpddExceptions;

    // ------------------ INICIO - Seguimiento - Ubicación
    // ----------------------------//

    /**
     * Metodo que permite obtener Grupo Etario Por Id Ubicacion
     *
     * @param peticion objeto de tipo PaActUbiEtarioDTO quec contiene el id de la ubicacion
     *                 para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    GenericoDTO obtenerGrupoEtarioPorIdUbicacion(PaActUbiEtarioDTO peticion);
}
