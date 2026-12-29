package co.gov.sdp.spdd.core.pa.iservice.seguimiento;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.sql.SQLException;

/**
 * Iterface que contiene la declaracion de metodos de consulta de Seguimiento IPA
 *
 * @author Nicolas Zuluaga
 * @version 1.0 02/02/2021
 */
public interface IPASeguimientoConsultarService {

    GenericoDTO consultarPaActUbiSegPobPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions;


    /**
     * Metodo que permite consultar los indicadores de la estructura de un pdd
     *
     * @param peticion objeto PaIndicadorDTO
     * @return objeto Generico DTO
     * @throws SpddExceptions excepcion general error
     * @author Alejandro Morales
     */
    GenericoDTO consultarIndicadorPDDSeguimiento(PaIndicadorDTO peticion) throws SpddExceptions;


    /**
     * Permite obtener un PaIndicador por su id
     *
     * @param idPaIndicador id del indicador
     * @return objeto PaIndicadorDTO
     * @throws SpddExceptions excepcion general error
     * @author Alejandro Morales
     */
    PaIndicadorDTO obtenerPaIndicadorPorId(Long idPaIndicador) throws SpddExceptions;

    /**
     * Permite obtener un PaIndSeguimientoDTO por su id
     *
     * @param idSegInd indicador de seguimiento
     * @return objeto PaIndSeguimientoDTO
     * @throws SpddExceptions excepcion general error
     * @author Ronal Escobar
     */
    PaIndSeguimientoDTO obtenerPaIndSegPorId(Long idSegInd) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los PaCrp por idProyInversion
     *
     * @param idPlanValidacionAnterior id del plan de validación anterior
     * @param codigoEntidad            codigo de la entidad
     * @param codigoProyeto            codigo del proyecto
     * @param idActividad              id de la actividad
     * @param vigencia                 vigencia (year)
     * @return objeto GenericoDto
     * @throws SpddExceptions excepcion general error
     * @author Juan David Trujillo
     */
    GenericoDTO obtenerTodosPaCrpPorIdProyInversionFiltrado(String codigoEntidad, Long codigoProyeto, Long idActividad, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos los PaTareaSeg por idTarea y filtrado
     *
     * @param peticion objeto PaTareaSegDTO
     * @return Generico DTO
     * @throws SpddExceptions excepcion general error
     * @author Juan David Trujillo
     */
    GenericoDTO obtenerPaTareaSegPorIdTareaFiltrado(PaTareaSegDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * la información del cronograma de seguimiento de tareas para el seguimiento
     * por id del proyecto de inversión
     *
     * @param idProyInversion          id proyecto inversión
     * @param vigencia                 vigencia (year)
     * @param idTipoTarea              id tipo de tarea
     * @param idLsEstadoTarea          id estado de la tarea
     * @param idPlanValidacionAnterior id plan de validación anterior
     * @return objeto PaCronogramaTareaDTO
     * @throws SpddExceptions excepcion general error
     * @author Juan David Trujillo
     */
    PaCronogramaTareaDTO obtenerCronogramaSeguimientoTareas(Long idProyInversion, Long vigencia,
                                                            Long idTipoTarea, Long idLsEstadoTarea, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los registros de PaActUbiSegMagVig por medio
     * del identificador de pa ubicacion y el año de financiacion de
     * PaActUbiSegMagVig
     * <p>
     * Nota: Este endpoint es utilizado para la pantalla de entidades
     *
     * @param peticion objeto de tipo PaActUbiSegMagDTO con los datos para filtrar
     * @return una lista de PaActUbiSegMagVig
     * @throws SpddExceptions excepcion general excepcion general
     */
    GenericoDTO consultarTodosPaActUbiSegMagVigPorIdPaUbicacionYAnioFinanciacionParaEntidades(
            PaActUbiSegMagDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * un PaActUbiSegMag por medio de su identificador principal
     *
     * @param idUbiSeg Long que representa el identificador principal
     * @return un objeto tipo PaActUbiSegMagDTO
     * @throws SpddExceptions excepcion general error
     * @throws SpddExceptions excepcion general excepcion general
     */
    PaActUbiSegMagDTO consultarPaActUbiSegMagPorId(Long idUbiSeg) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * un PaActUbiSegMag por medio de IDPAUBICACION
     *
     * @param idPaUbicacion            Long
     * @param idPlanValidacionAnterior id plan de ubicación anterior Long
     * @param idPlanificacion         id planificación Long
     * @return un objeto tipo PaActUbiSegMagDTO
     * @throws SpddExceptions excepcion general error
     * @author RONAL
     */
    PaActUbiSegMagDTO obtenerObservacionPorIdPaUbicacion(Long idPaUbicacion, Long idPlanValidacionAnterior, Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appData y appCore para cosultar la
     * sumatoria o consolidado de las magnitudes contratadas y entregadas de todas
     * las ubicaciones de una actividad segun el año y el año del filtro
     *
     * @param peticion objeto de tipo PaActUbiSegMagDTO con los datos necesario para
     *                 realizar el filtro de los datos
     * @return un objeto de tipo PaActUbiSegMagDTO con los datos concatenados
     * @throws SpddExceptions excepcion general error
     */
    PaActUbiSegMagDTO consultarConsolidadoDeMaginitudPorActividad(PaActUbiSegMagDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appData y appCore para cosultar la
     * sumatoria o consolidado de las recursos ejecutados tanto para el año actual
     * como para las reservas de todas las ubicaciones de una actividad segun el año
     * del filtro.
     *
     * @param peticion objeto de tipo PaActUbiSegMagDTO con los datos necesario para
     *                 realizar el filtro de los datos
     * @return un objeto de tipo PaActUbiSegMagDTO con los datos correspondientes
     * @throws SpddExceptions excepcion general excepcion general
     */
    PaActUbiSegMagVigDTO cosultarConsolidadoDeRecursosPorActividad(PaActUbiSegMagDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appData y appCore para cosultar la
     * sumatoria o consolidado de las recursos ejecutados tanto para el año actual
     * como para las reservas de todas las ubicaciones de todas las actividad de un
     * proyecto de inversion segun el año del filtro.
     *
     * @param peticion objeto de tipo PaActUbiSegMagDTO con los datos necesario para
     *                 realizar el filtro de los datos
     * @return un objeto de tipo PaActUbiSegMagDTO con los datos correspondientes
     * @throws SpddExceptions excepcion general excepcion general
     */
    PaActUbiSegMagVigDTO cosultarConsolidadoDeRecursosPorProyecto(PaActUbiSegMagDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los registros de PaActUbiSegMag por medio
     * del identificador de pa ubicacion y el año de financiacion
     * <p>
     * Nota: Este endpoint es utilizado para la pantalla de alcaldias locales
     *
     * @param peticion objeto de tipo PaActUbiSegMagDTO con los datos para filtrar
     * @return una lista de PaActUbiSegMag
     * @throws SpddExceptions excepcion general excepcion general
     */
    GenericoDTO consultarTodosPaActUbiSegMagPorIdPaUbicacionYAnioFinanciacionParaAlcaldias(
            PaActUbiSegMagDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para
     * consultar todos los registros de PaActUbiSegMagVig segun el identificador de
     * ubiSeg
     * <p>
     * Nota: Este endpoint es utilizado para la pantalla de alcaldias locales
     *
     * @param idPaActividad            id actividad
     * @param vigencia                 vigencia (year)
     * @param idUbiSeg                 Long que representa el identificador de la tabla principal
     * @param idPlanificacion          id planificación
     * @param idPlanValidacionAnterior id plan validación anterior
     * @return un genericoDTO con los dtaos correspondientes
     * @throws SpddExceptions excepcion general excepcion general
     */
    GenericoDTO consultarTodosPaActUbiSegMagVigPorIdUbiSegParaAlcaldias(Long idPaActividad, Long vigencia, Long idUbiSeg, Long idPlanificacion, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y el appCore para
     * consultar el consolidado de los recursos (compromisos y giros) tanto por
     * proyecto como por actividad.
     *
     * @param peticion objeto de tipo PaActUbiSegMagDTO con los datos necesarios
     *                 para calcular el consolidado
     * @return un objeto de tipo PaActUbiSegMagDTO con la informacion
     * correspondiente
     * @throws SpddExceptions excepcion general error
     */
    PaActUbiSegMagDTO consultarConsolidadoDeRecursosPorProyectoYActividadParaAlcaldias(
            PaActUbiSegMagDTO peticion) throws SpddExceptions;

    /**
     * metodo que permite la comunicacion entre appData y appCore para consultar
     * todos los registros de proyectos de inversion asociados a Plan de accion.
     * <p>
     * Nota: este metodo consultar informacion presupuestal de los proyectos de
     * inversion (compromisos-EjecucionReservas-Giros)
     *
     * @param peticion objeto de tipo PaProyInvAsociadoDTO con la informacion
     *                 necesario para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion encontrada
     * @throws SpddExceptions excepcion general excepcion general
     */
    GenericoDTO consultarTodosBpProyectosInversionAsociadosAPA(PaProyInvAsociadoDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * la información de un seguimiento de un indicador
     *
     * @param peticion un objeto de Tipo PaIndicadorDTO con la información necesaria
     *                 a consultar
     * @return un objeto de tipo GenericoDTO con la información necesaria
     * @throws SpddExceptions excepcion general error
     */
    GenericoDTO consultarPaIndSeguimientoPorEntidad(PaIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener la fecha de corte para cronograma de tareas
     *
     * @param peticion objeto PaAfsPlanificacionDTO
     * @return objeto PaAfsPlanificacionDTO
     * @throws SpddExceptions excepcion general error
     */
    PaAfsPlanificacionDTO obtenerFechaCorteCronogramaTareas(PaAfsPlanificacionDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los meses ejecutados en seguimiento de
     * cronograma
     *
     * @param peticion objeto PaAfsPlanificacionDTO
     * @return Generico Dto
     * @throws SpddExceptions excepcion general error
     */
    GenericoDTO obtenerTodosMesEjecutadoEnFechaCorte(PaAfsPlanificacionDTO peticion) throws SpddExceptions;

    /**
     * /** Peticion que permite la comunicación entre el appData y el appCore para
     * obtener el pdd saliente siempre y cuanto la vigencia enviada como parametro
     * sea el primer año del plan de desarrollo vigente, y que este año tambien
     * concuerde con el año vigente del sistema.
     * <p>
     * Tener en cuenta que el plan de desarrollo saliente es el plan de desarrollo
     * inmediatamente anterior al vigente.
     *
     * @param idPlanDesarrolloVigente Long que representa el identificador del plan
     *                                de desarrollo vigente
     * @param vigencia                Long que representa el año o vigencia
     *                                seleccionada en los filtros
     * @return un objeto de tipo PddDTO correspondiente al pdd saliente
     * @throws SpddExceptions excepcion general excepcion general
     */
    PddDTO consultarPddSaliente(Long idPlanDesarrolloVigente, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener el seguimiento de cronograma de tareas por id
     * tarea y fechas de corte
     *
     * @param idTarea id de la tarea
     * @return Generico Dto
     * @throws SpddExceptions excepcion general error
     */
    GenericoDTO obtenerPaTareaSegPorIdTarea(Long idTarea) throws SpddExceptions;

    /**
     * Peticion que permite la comunicación entre el appData y el appCore para
     * obtener el pdl saliente siempre y cuanto la vigencia enviada como parametro
     * sea el primer año del plan de desarrollo local vigente, y que este año
     * tambien concuerde con el año vigente del sistema.
     * <p>
     * Tener en cuenta que el plan de desarrollo local saliente es el plan de
     * desarrollo local inmediatamente anterior al vigente.
     *
     * @param idPlanDesarrolloLocalVigente Long que representa el identificador del
     *                                     plan de desarrollo local vigente
     * @param vigencia                     Long que representa el año o vigencia
     *                                     seleccionada en los filtros
     * @return un objeto de tipo PdlDTO correspondiente al pdd saliente
     * @throws SpddExceptions excepcion general excepcion general
     */
    PdlDTO consultarPdlSaliente(Long idPlanDesarrolloLocalVigente, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite consultar Seg Magnitudes Por Id PA Ubicacion
     *
     * @param idPaUbicacion            Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param vigencia                 Long que contiene la vigencia de planificación a filtrar
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarSegMagnitudesPorIdPAUbicacion(Long idPaUbicacion, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Pa Acta Ubicacion Desagrega Anua Por Id Pa Ubicacion
     *
     * @param idPaUbicacion Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener Poblacion Atendida Por Etario Y Ubicacion
     *
     * @param idUbiEtario              Long que contiene el id Ubicacion Etario para filtrar la consulta
     * @param vigencia                 Long que representa la vigencia de planificacion a filtrar
     * @param idPaUbicacion            Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPoblacionAtendidaPorEtarioYUbicacion(Long idUbiEtario, Long vigencia, Long idPaUbicacion, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener Grupo Atendido Por Id Seg Pob
     *
     * @param idSegPob                 Long que contiene el id SegPob para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerGrupoAtendidoPorIdSegPob(Long idSegPob, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite obtener Etario Grupo Por Id Ubicacion Etario
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEtarioGrupoPorIdUbiEtario(Long idUbiEtario) throws SpddExceptions;

    /**
     * Metodo que permite sumar Compromisos ingresados Nivel Ubicacion De Actividad Del Proyecto
     *
     * @param idPaUbicaciones          String que contiene el id Pa Ubicaciones para filtrar la consulta
     * @param actividadSeleccionada    String que contiene la actividad Seleccionada para filtrar la consulta
     * @param idProyInversion          Long que contiene el id Proyecto Inversion para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id Plan Validacion Anterior para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion de la suma
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO sumaCompromisosingresadosNivelUbicacionDeActivDelProy(String idPaUbicaciones, String actividadSeleccionada, Long idProyInversion, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite actualizar Estado de la Actividad Asociada
     *
     * @param idEstado      Long que contiene el id del Estado para filtrar la consulta
     * @param idPaActividad Long que contiene el id del Pa Actividad para filtrar la consulta
     * @throws SpddExceptions excepcion general de Segplan
     */
    void actualizarEstadoActividadAsociada(Long idEstado, Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los PaIndicadorAnualiza por idPaIndicador
     *
     * @param idPaIndicador            id indicador
     * @param idPlanValidacionAnterior id plan de validación anterior
     * @param vigencia Vigencia para obtener seguimientos iguales o anteriores
     * @return Generico Dto
     * @throws SpddExceptions excepcion general error
     */
    GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(Long idPaIndicador, Long idPlanValidacionAnterior, Long vigencia) throws SpddExceptions;


    /**
     * Metodo que permite consultar la fecha corte para un PDD
     *
     * @param idPlanDesarrollo         id plan de desarrollo
     * @param vigencia                 vigencia (year)
     * @param idPlanValidacionAnterior id plan de validación anterior
     * @return objeto PaAfsPlanificacionDTO
     * @throws SpddExceptions excepcion general error
     */
    PaAfsPlanificacionDTO obtenerFechaReporte(Long idPlanDesarrollo, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite filtrar por Fecha Reporte
     *
     * @param idPlanDesarrollo Long que contiene el id del Plan de Desarrollo para filtrar la consulta
     * @param vigencia         Long que contiene la vigencia para filtrar la consulta
     * @param idLsProceso      Long que contiene el id Ls Procesopara filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO filtroFechaReporte(Long idPlanDesarrollo, Long vigencia, Long idLsProceso) throws SpddExceptions;

    /**
     * Metodo que permite obtener la fecha del Reporte de Todos
     *
     * @param idPlanDesarrollo Long que contiene el id del Plan de Desarrollo para filtrar la consulta
     * @param idLsProceso      Long que contiene el id Ls Procesopara filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO fechaReporteTodos(Long idPlanDesarrollo, Long idLsProceso) throws SpddExceptions;

    /**
     * Metodo que permite obtener Planificacion Por Id Desarrollo
     *
     * @param idPlanDesarrollo Long que contiene el id del Plan de Desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPlanificacionPorIdDesarrollo(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los paIndSeguimiento por idPaindicador y vigencia
     *
     * @param idPaIndicador            Long que representa el identificador del indicador
     * @param vigencia                 Long que representa la vigencia
     * @param idPlanValidacionAnterior id plan de validación anterior
     * @return una lista de PaIndSeguimiento con la información correspondiente
     * @throws SpddExceptions excepcion general error
     */
    GenericoDTO obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigencia(Long idPaIndicador, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions;


    /**
     * Metodo que permite obtener devolucion por codigoEntidad y idIndicador
     *
     * @param codigoEntidad String que representa el codigo de la entidad
     * @param idIndicador   Long que representa el id del indicador
     * @return genericoDTO con la información correspondiente
     * @throws SpddExceptions excepcion general error
     */
    GenericoDTO consultarDevolucion(String codigoEntidad, Long idIndicador) throws SpddExceptions;


    /**
     * Método que permite obtener la magnitud entregada
     *
     * @param idMetaPlan ID meta plan a filtrar
     * @param vigencia   Vigencia a filtrar
     * @return DTO con resultados obteniodos
     * @throws SpddExceptions excepcion general excepcion general
     */
    GenericoDTO obtenerSeguimientoUbicacionMagnitugEntregada(
            Long idMetaPlan, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todas Pa Inconsistencia filtrado SP
     *
     * @param idPlanDesarrollo         Integer que contiene el id del Plan de Desarrollo para filtrar la consulta
     * @param vigencia                 Integer que contiene la vigencia para filtrar la consulta
     * @param codigoEntidad            String que contiene el codigo Entidad para filtrar la consulta
     * @param modUbicacion             String que contiene el mod Ubicacion para filtrar la consulta
     * @param modCronograma            String que contiene el mod Cronograma para filtrar la consulta
     * @param modIndicadores           String que contiene el mod Indicadores para filtrar la consulta
     * @param tipoIncosistencia        Integer que contiene el tipo de Incosistencia para filtrar la consulta
     * @param tipoAlerta               Integer que contiene el tipo Alerta para filtrar la consulta
     * @param idProyInversion          Integer que contiene el id Proyecto Inversion para filtrar la consulta
     * @param esPdl                    Boolean que contiene el es Pdl para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del Plan de Validacion Anterior para filtrar la consulta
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
            Boolean esPdl,
            Long idPlanValidacionAnterior) throws SQLException, SpddExceptions;

    GenericoDTO consultarPlanValidacionRequireValidar(PaInconsistenciaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Archivo Temporal SP
     *
     * @param idTipo          Integer que contiene el id del Tipo para filtrar la consulta
     * @param idProyInversion Integer que contiene el id Proyecto Inversion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SQLException excepcion general excepcion general
     */
    GenericoDTO consultarArchivoTemporalSP(Integer idTipo, Integer idProyInversion) throws SQLException;

    /**
     * Obtiene las actividades a las que se les hizo programación de acuerdo al añovigente del
     * parámetro general
     *
     * @param idProyInversion          ID proyecto de inversión
     * @param idPlanValidacionAnterior ID historico planificacion a filtrar
     * @param vigencia                 ID entidad a filtrar
     * @return Generico con lista de actividades programadas
     * @throws SpddExceptions excepcion general excepcion general
     */
    GenericoDTO consultarTodosPaActividadAsociadaPorIdProyInversionProgramadas(Long idProyInversion, Long idPlanValidacionAnterior, Long vigencia) throws SpddExceptions;

    /**
     * Método que me permite consultar las ubicaciones relacioandas a las
     * actividades asociadas SIEMPRE QUE ESTÉN PROGRAMADAS de acuerdo al año de vigencia del
     * parámetro general
     *
     * @param idPaActividad            Identificador de la actividad asociada
     * @param vigencia                 Vigencia a filtrar
     * @param idPlanValidacionAnterior historico planificacion a filtrar
     * @return Lista con las ubicaciones
     * @throws SpddExceptions excepcion general excepcion general
     */
    GenericoDTO consultarTodosPaActUbicacionProgramadaPorIdPaActividad(Long idPaActividad, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Método que permite obtener todas las actividades asociadas filtradas en el módulo de PA
     * Ubicación de la inversión QUE ESTÉN PROGRAMADAS
     *
     * @param peticion un objeto de tipo PaActividadAsociadaDTO con la información
     *                 necesaria para el filtrado
     * @return un objeto de tipo PaActividadAsociadaDTO con la información
     * correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosPaActividadAsociadaPorFiltroUbicacionInversionProgramadas(PaActividadAsociadaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar las ubicaciones por medio de la dirección y que estén programadas
     *
     * @param peticion un objeto de PaActUbicacionDTO con la información necesaria
     *                 para el filtro
     * @return un objeto de tipo GenericoDTO con la lista de direcciones
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerPaActUbicacionPorIdActividadyDireccionProgramadas(PaActUbicacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que obtiene la ponderacion de tareas por proyecto de inversion y
     * vigencia con la nueva tabla de Seguimiento
     *
     * @param idProyInversion ID proyecto de inversion a filtrar
     * @param vigencia        Vigencia a filtrar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions excepcion general excepcion general
     */
    GenericoDTO obtenerPonderacionDeTareasPorProyectoInversionVigenciaSeguimiento(Long idProyInversion, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite la consulta de todas las tareas cuyo tipo sea desagregar
     * en las nuevas tablas de Seguimiento
     *
     * @param idProyInversion          ID proyecto inversion a filtrar
     * @param vigencia                 ID vigencia a filtrar
     * @param idTipoTarea              ID tipo de tarea a filtrar
     * @param idLsEstadoTarea          ID listas simple estado tarea
     * @param idPlanValidacionAnterior ID planificacion historica a filtrar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions excepcion general excepcion general
     */
    GenericoDTO obtenerPonderacionDeTareasDesagregar(Long idProyInversion, Long vigencia, Long idTipoTarea, Long idLsEstadoTarea, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Método que permite consultar todas los grupos etarios de una ubicación
     * con las nuevas tablas de Seguimiento
     *
     * @param peticion con el identificador de la ubicación y de la
     *                 actividad
     * @return Una lista con todos los grupos etarios encontradas
     * @throws SpddExceptions excepcion general excepcion general
     */
    GenericoDTO obtenerGrupoEtarioPorIdUbicacion(PaActUbiEtarioDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Todos Pa Cronograma Programa Por Id Tarea
     *
     * @param idTarea                  Long que representa el identificador de la tarea
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return objeto de tipo PaCronogramaProgramSegDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaCronogramaProgramSegDTO consultarTodosPaCronogramaProgramaPorIdTarea(Long idTarea, Long idPlanValidacionAnterior) throws SpddExceptions;


    /**
     * Método que permite consultar todas los datos de PaIndSegumientoDTO
     * con las nuevas tablas de Seguimiento
     *
     * @param idIndicador              con el identificador del indicador
     * @param idValidacion             ID plan validacion a filtrar
     * @param idPlanValidacionAnterior ID planificacion historica a filtrar
     * @return Una objeto de la tabla PaIndSegumientoDTO
     * @throws SpddExceptions excepcion general excepcion general
     */
    PaIndSeguimientoDTO consultarPorIndicador(Long idIndicador, Long idValidacion, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los PaIndicadorAnualiza por idPaIndicador con calculos de alcaldia
     *
     * @param idPaIndicador            ID indicador a filtrar
     * @param vigencia                 vigencia a filtrar
     * @param idPlanValidacionAnterior ID historico planificacion a filtrar
     * @return Generico con resultados obtenidos
     * @throws SpddExceptions excepcion general excepcion general
     */
    GenericoDTO obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorAlcaldia(Long idPaIndicador, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Obtiene el seguimiento de PAIndicadorAnualiza por calculos de alcaldía
     *
     * @param idPlanDesarrollo         id plan de desarrollo
     * @param vigencia                 vigencia a consultar
     * @param idPlanValidacionAnterior ID historico planificacion a filtrar
     * @return Generico con datos encontrados
     * @throws SpddExceptions excepcion general excepcion general
     */
    GenericoDTO obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigenciaAlcaldia(Long idPlanDesarrollo, Long vigencia, Long idPlanValidacionAnterior) throws SpddExceptions;

    /**
     * Elimina el seguimiento de magnitudes y recursos por ubicación y planificación asociada
     *
     * @param idUbicacion     ID ubicación asociada
     * @param idPlanificacion ID planificación asociada
     * @throws SpddExceptions excepcion general excepcion general
     * @throws JsonProcessingException error procesar json
     */
    void eliminarSeguimientoMagnitudesPorUbicacionYPlanificacion(Long idUbicacion, Long idPlanificacion) throws SpddExceptions, JsonProcessingException;

    /**
     * Elimina el seguimiento de magnitudes y recursos por ubicación y planificación asociada
     * siempre que no tenga registros asociados
     *
     * @param idUbicacion     ID ubicación asociada
     * @param idPlanificacion ID planificación asociada
     * @param idUbiEtario     ID grupo etario a filtrar
     * @return Respuesta de eliminacion
     * @throws SpddExceptions excepcion general excepcion general
     */
    GenericoDTO eliminarSeguimientoPoblacionPorUbicacionYPlanificacion(Long idUbicacion, Long idPlanificacion, Long idUbiEtario) throws SpddExceptions;

    /**
     * Actualiza el estado del PA indicador a Finalizado por Cumplimiento
     *
     * @param idPaIndicador ID indicador a filtrar
     * @return Generico con respuesta de actualizacion
     * @throws SpddExceptions excepcion general excepcion general
     */
    GenericoDTO actualizarEstadoPAIndicadorFinalizadoCumplimiento(Long idPaIndicador) throws SpddExceptions;

    /**
     * Método que permite la comunicacion entre appData y appCore para consultar
     * todos los registros de proyectos de inversion asociados a Plan de accion
     * de manera historica
     * <p>
     * Nota: este metodo consultar informacion presupuestal de los proyectos de
     * inversion (compromisos-EjecucionReservas-Giros)
     *
     * @param peticion objeto de tipo PaProyInvAsociadoDTO con la informacion
     *                 necesario para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion encontrada
     * @throws SpddExceptions excepcion general excepcion general
     */
    GenericoDTO consultarTodosBpProyectosInversionAsociadosAPAHistorico(PaProyInvAsociadoDTO peticion) throws SpddExceptions;
}
