package co.gov.sdp.spdd.core.pa.icontroller.papoai;

import co.gov.sdp.nhspdd.common.dto.pa.*;
import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface del controlador que expone los servicios al cliente del módulo POAI
 * de PA
 *
 * @author Juan David Trujillo
 * @version 1.0 24/11/2020
 */
public interface IPOAIController {

    /**
     * Metodo que permite obtener todos PaAfsPOAI por idPlanDesarrollo
     *
     * @param peticion dto que contiene la el id del plan de desarrollo y la vigencia
     * @return un dto con un listado de todos los PaAfsPOAI filtrados
     */
    GenericoDTO obtenerTodosPaAfsPOAIPorIdPddYVigencia(PaAfsPOAIDTO peticion);

    /**
     * Metodo que permite obtener un PaAfsPOAIGlobal por idPAPOAI y codigoEntidad
     *
     * @param peticion dto que contiene idPAPOAI y codigoEntidad para realizar la consulta
     * @return un dto que contiene  un listado con todos los PaAfsPOAIGlobal filtrados
     */
    PaAfsPOAIGlobalDTO obtenerPaAfsPOAIGlobalPorIdPAPOAIYCodigoEntidad(PaAfsPOAIGlobalDTO peticion);

    /**
     * Metodo que permite consultar los PaAfsPOAI por filtro
     *
     * @param paAfsPOAIDTO dto que contiene informacion necesaria para filtrar la consulta
     * @return un dto que contiene un listado de los PaAfsPOAI filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPaAfsPOAIfiltrado(PaAfsPOAIDTO paAfsPOAIDTO) throws SpddExceptions;

    /**
     * Metodo que permite registrar un PaAfsPOAI
     *
     * @param peticion dto que contiene la informacion de un nuevo PaAfsPOAI
     * @return un dto que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaAfsPOAIDTO registrarPaAfsPOAI(PaAfsPOAIDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos PaPOAIProyecto por idProyInversion
     *
     * @param idProyInversion Long que contiene el id del proyecto inversion para realizar la consulta
     * @return un dto que contiene un listado de lodos los PaPOAIProyecto  filtrados
     */
    GenericoDTO obtenerTodosPaPOAIProyectoPorIdProyInversion(Long idProyInversion);

    /**
     * Metodo que permite obtener PaActividadAsociada por idProyInversion
     *
     * @param peticion dto que contiene el idProyInversion
     * @return un dto que contiene un listado de lodos las Actividades PaPOAI  filtradas
     */
    GenericoDTO obtenerActividadesPaPOAIPorIdProyInversionYAnio(PaActividadAsociadaDTO peticion);

    /**
     * Metodo que permite obtener el valor distribuido de POAI por idProyInversion y
     * vigencia
     *
     * @param peticion dto que contiene el idProyInversion y vigencia para realizar la consulta
     * @return un dto que contiene el valor distribuido de POAI
     */
    BpProyectoInversionDTO obtenerValorDistribuidoPOAIPorIdProyInversionYVigencia(BpProyectoInversionDTO peticion);

    /**
     * Metodo que permite obtener el valor distribuido de POAI por plan de
     * desarrollo y entidad
     *
     * @param peticion dto que contiene el plan de desarrollo y entidad para realizar la consulta
     * @return un dto que contiene el valor distribuido de POAI filtrado
     */
    BpProyectoInversionDTO obtenerValorDistribuidoPOAIPorIdPddYCodigoEntidad(BpProyectoInversionDTO peticion);

    /**
     * Metodo que permite obtener la ubicación de la inversión por actividad
     * seleccionada.
     *
     * @param peticion un dto que contiene la actividad seleccionada para realizar la consulta
     * @return un dto con la ubicacion de la inversion filtrada
     */
    GenericoDTO obtenerUbicacionInversionMPDPaPOAIPorIdPaActividadYAnio(PaActividadAsociadaDTO peticion);

    /**
     * Metodo que permite obtener todos los PaAfsPOAIGlobal
     *
     * @return un dto que contiene un listado con todos losPaAfsPOAIGlobal
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPaAfsPOAIGlobal() throws SpddExceptions;

    /**
     * Metodo que permite copiar la version POAI
     *
     * @param peticion contiene informacion necesaria para realizar la consulta
     * @return un dto con la copia de la version POAI
     */
    RespuestaDTO copiarVersionPOAI(BpProyectoInversionDTO peticion);

    /**
     * Metodo que permite registrar un PaPOAIProyecto
     *
     * @param peticion contiene informacion necesaria para realizar la consulta
     * @return un dto que contiene el idPaPOAIProyecto
     */
    GenericoDTO obteneridPaPOAIProyecto(PaPOAIProyectoDTO peticion);

    /**
     * Metodo que permite validar el POAI
     *
     * @param peticion contiene informacion necesaria para realizar la consulta
     * @return un dto que contiene el POAI
     */
    RespuestaDTO validarPOAI(BpProyectoInversionDTO peticion);

    /**
     * Metodo que permite registrar un POAIGlobal
     *
     * @param peticion contiene informacion para registrar un nuevo POAIGlobal
     * @return un dto que contiene una respuesta de exito o fracaso
     */
    PaAfsPOAIGlobalDTO registrarPaAfsPOAIGlobal(PaAfsPOAIGlobalDTO peticion);

    /**
     * Metodo que permite obtener el año vigente del POAI
     *
     * @param peticion contiene informacion necesaria para realizar la consulta
     * @return un dto que contiene el año vigente del POAI
     */
    PaAfsPlanificacionDTO obtenerVigenciaPOAI(PaAfsPlanificacionDTO peticion);

    /**
     * Metodo que permite cambiar el estado del PaPOAIProyecto
     *
     * @param peticion un dto que contiene el id del proyecto para realizar la consulta
     * @return un dto que contiene una respuesta de exito o fracaso
     */
    PaPOAIProyectoDTO cambiarEstadoPaPOAIProyecto(PaPOAIProyectoDTO peticion);

    /**
     * Método que se encarga de eliminar la fila PaAfsPOAI de la tabla mostrada en
     * front
     *
     * @param idPaPOAI Long que sirve como identificador del registro en la tabla para realizar la consulta
     * @return un dto que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PaAfsPOAIDTO eliminarPaAfsPOAIDTOCuotaGlobal(Long idPaPOAI) throws SpddExceptions, JsonProcessingException;

    /**
     * Método que me permite modificar un PaAfsPOAIGlobal
     *
     * @param peticion contiene informacion necesaria para realizar la consulta
     * @return un dto con una respuesta de exito o fracaso
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaAfsPOAIGlobalDTO modificarPaAfsPOAIGlobal(PaAfsPOAIGlobalDTO peticion) throws SpddExceptions;

    /**
     * Método que me permite eliminar un PaAfsPOAIGlobal
     *
     * @param idPOAIGlobal Long que sirve como identificador del registro en la tabla para realizar la consulta
     * @return un dto con una respuesta de exito o fracaso
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaAfsPOAIGlobalDTO eliminarPaAfsPOAIGlobal(Long idPOAIGlobal) throws SpddExceptions;

    /**
     * Método que permite consultar PaAfsPlanificacion Validando que el usuario
     * tenga el rol, y el rol tenga las fechas activas
     *
     * @param peticion dto que contiene  el proceso y el rol para realizar la consulta
     * @return un dto que contiene un listado de PaAfsPlanificacion filtrados
     */
    PaAfsPlanificacionDTO obtenerVigenciaPaAfsPlanificacionPorProcesoYRol(PaAfsPlanificacionDTO peticion);

    /**
     * Metodo que permite obtener los registros de PaPOAIInconsistencia segun los
     * filtros y ordenamiento
     *
     * @param peticion Objeto de tipo PaPOAIInconsistenciaDTO con los
     *                 filtros y ordenamientos a tener en cuenta
     * @return un dto que contiene un listado de todos los PaPOAIInconsistencia filtrados
     */
    GenericoDTO consultarTodosPaPOAIInconsistenciaPorFiltro(PaPOAIInconsistenciaDTO peticion);

    /**
     * Obtiene los proyectos desactualizados de todas las entidades del usuario (POAI)
     *
     * @param peticion DTO con datos necesarios para la consulta
     * @return 200 si no hay proyectos desactualizados, 500 si hay proyectos desactualizados, mas el mensaje
     */
    GenericoDTO proyectosDesactualizadosFichaEbiPoai(PaProyInvAsociadoDTO peticion);

    /**
     * Metodo que permite obtener los registros de PaPOAIInconsistencia segun los
     * filtros y ordenamiento. Este metodo tiene la opcion de filtrar por varios
     * proyectos
     *
     * @param peticion Objeto de tipo PaPOAIInconsistenciaDTO con los
     *                 filtros y ordenamientos a tener en cuenta
     * @return un dto que contiene un listado con todos los PAPOAIInconsistencia filtrados
     */
    GenericoDTO consultarTodosPaPOAIInconsistenciaPorFiltroOpcionTodosProyectos(PaPOAIInconsistenciaDTO peticion);

    /**
     * Método que permite consultar PaAfsPlanificacion Validando que el proceso
     * tenga las fechas activas
     *
     * @param peticion contiene informacion necesaria para realizar la consulta
     * @return un dto que contiene PaAfsPlanificacion filtradas y validadas
     */
    PaAfsPlanificacionDTO obtenerVigenciaPaAfsPlanificacionPorProceso(PaAfsPlanificacionDTO peticion);

    /**
     * Método que me obtiene las entidades registradas en el plan apertura de planificacion
     *
     * @param idPlanDesarrollo long que contiene el id del plan de desarrollo para realizar la consulta
     * @return un dto que contiene las entidades registradas en el plan apertura de planificacion filtradas
     */
    GenericoDTO obtenerEntidadesCuotaPoaiPorPDD(Long idPlanDesarrollo);

    /**
     * genera inconsistencias poai
     *
     * @param peticion contiene informacion necesaria para realizar la cosnulta
     * @return un dto que contiene las inconsistencias poai filtradas
     */
    RespuestaDTO inconsistenciasPOAI(PaPOAIInconsistenciaDTO peticion);


}
