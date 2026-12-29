package co.gov.sdp.spdd.core.pa.iservice.papoai;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.text.ParseException;

/**
 * Interface que contiene la declaración de metodos de consultar del servicio de
 * PA
 *
 * @author Nicolas Zuluaga
 * @version 1.0 24/11/2020
 */
public interface IPaPOAIConsultarService {

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos PaAfsPOAI por idPlanDesarrollo
     *
     * @param peticion DTO con los datos a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosPaAfsPOAIPorIdPddYVigencia(PaAfsPOAIDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * un PaAfsPOAIGlobal por idPAPOAI y codigoEntidad
     *
     * @param peticion DTO con datos a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    PaAfsPOAIGlobalDTO obtenerPaAfsPOAIGlobalPorIdPAPOAIYCodigoEntidad(PaAfsPOAIGlobalDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar los PaAfsPOAI por filtro
     *
     * @param paAfsPOAIDTO DTO a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPaAfsPOAIfiltrado(PaAfsPOAIDTO paAfsPOAIDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * todos PaPOAIProyecto por idProyInversion
     *
     * @param idProyInversion DTO con datos a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosPaPOAIProyectoPorIdProyInversion(Long idProyInversion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * las actividades de POAI por idProyInversion
     *
     * @param peticion DTO con datos a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerActividadesPaPOAIPorIdProyInversionYAnio(PaActividadAsociadaDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * el valor distribuido de POAI por idProyInversion y vigencia
     *
     * @param peticion DTO con datos a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    BpProyectoInversionDTO obtenerValorDistribuidoPOAIPorIdProyInversionYVigencia(
            BpProyectoInversionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * el valor distribuido de POAI por plan de desarrollo y entidad
     *
     * @param peticion DTO con datos a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    BpProyectoInversionDTO obtenerValorDistribuidoPOAIPorIdPddYCodigoEntidad(BpProyectoInversionDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que pemite la comunicación entre el appData y el appCore para obtener
     * la ubicación de la inversión por la actividad seleccionada
     *
     * @param peticion DTO con datos a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerUbicacionInversionMPDPaPOAIPorIdPaActividadYAnio(PaActividadAsociadaDTO peticion)
            throws SpddExceptions;

    /**
     * Permite obtener todos PaAfsPOAIGlobal
     *
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosPaAfsPOAIGlobal() throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para validar
     * las reglas de un POAI
     *
     * @param peticion DTO con datos a validar
     * @return resultado obtenido
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validacion JSON
     */
    RespuestaDTO validarPOAI(BpProyectoInversionDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para obtener
     * el año vigente del POAI
     *
     * @param peticion DTO con datos a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     * @throws ParseException excepcion de validacion de conversion de data
     */
    PaAfsPlanificacionDTO obtenerVigenciaPOAI(PaAfsPlanificacionDTO peticion)
            throws SpddExceptions, ParseException;

    /**
     * Método que permite consultar PaAfsPlanificacion Validando que el usuario
     * tenga el rol, y el rol tenga las fechas activas
     *
     * @param peticion DTO con datos a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     * @throws ParseException excepcion de validacion de conversion de data
     */
    PaAfsPlanificacionDTO obtenerVigenciaPaAfsPlanificacionPorProcesoYRol(PaAfsPlanificacionDTO peticion)
            throws SpddExceptions, ParseException;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para obtener
     * los registros de PaPOAIInconsistencia segun los filtros y ordenamiento
     *
     * @param peticion Objeto de tipo PaPOAIInconsistenciaDTO con los
     *                 filtros y ordenamientos a tener en cuenta
     * @return un dto que contiene un listado con todos los PaPOAIInconsistencia filtrados
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPaPOAIInconsistenciaPorFiltro(PaPOAIInconsistenciaDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para obtener
     * los registros de PaPOAIInconsistencia segun los filtros y ordenamiento, este
     * metodo tiene la opcion de buscar por varios proyectos al mismo tiempo
     *
     * @param peticion Objeto de tipo PaPOAIInconsistenciaDTO con los
     *                 filtros y ordenamientos a tener en cuenta
     * @return un dto que contiene un listado con todos los PaPOAIInconsistencia filtrados
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarTodosPaPOAIInconsistenciaPorFiltroOpcionTodosProyectos(PaPOAIInconsistenciaDTO peticion)
            throws SpddExceptions;

    /**
     * Método que permite consultar PaAfsPlanificacion Validando que el proceso
     * tenga las fechas activas
     *
     * @param peticion DTO con datos a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     * @throws ParseException excepcion de validacion de conversion de data
     */
    PaAfsPlanificacionDTO obtenerVigenciaPaAfsPlanificacionPorProceso(PaAfsPlanificacionDTO peticion)
            throws SpddExceptions, ParseException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore obtener
     * todos los PaActUbicacionHis por idPaUbicacion
     *
     * @param idPaActividad ID a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosPaActUbicacionHisPorIdPaActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que permite hacerle una prueba a POAI
     *
     * @param id Long que contiene el id para realizar la consulta
     * @return ojeto de tipo pruebaPOAI que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO pruebaPOAI(Long id) throws SpddExceptions;

    /**
     * Método que me obtiene las entidades registradas en el plan apertura de
     * planificacion
     *
     * @param idPlanDesarrollo ID a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerEntidadesCuotaPoaiPorPDD(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * genera inconsistencias POAI
     *
     * @param peticion DTO con datos a filtrar
     * @return respuesta obtenida
     * @throws SpddExceptions excepcion general
     */
    RespuestaDTO inconsistenciasPOAI(PaPOAIInconsistenciaDTO peticion)
            throws SpddExceptions;

    /**
     * Obtiene los proyectos desactualizados de todas las entidades del usuario (POAI)
     *
     * @param peticion DTO con datos necesarios para la consulta
     * @return resultado obtenido 200 si no hay proyectos desactualizados, 500 si hay proyectos desactualizados, mas el mensaje
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO consultarProyectosDesactualizadosFichaEbiPoai(PaProyInvAsociadoDTO peticion) throws SpddExceptions;
}
