package co.gov.sdp.spdd.core.pa.icontroller.afsplanificaalerta;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanAperturaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz para realizar consultas sobre los planes de validacion y planificacion
 *
 * @author Nicolas Zuluaga
 * @version 1.0 29/07/2021
 */
public interface IAFSPlanificaAlertaController {

    /**
     * Metodo para obtener una lista de plan de apertura por el id de planificacion
     *
     * @param idPlanificacion contiene el id de la planificación para realizar la consulta
     * @return Un DTO con la informacion de el plan de apertura
     * @throws SpddExceptions excepcion general de Segplan excepcion general de Segplan
     */
    GenericoDTO obtenerPlanAperturaPorPlanificacion(Long idPlanificacion) throws SpddExceptions;

    /**
     * Método que me ayuda a traer todos lo PaAfsPlanificacion que esten asociados al pdd vigente
     *
     * @param paAfsPlanificacionDTO contiene informacion que ayuda para realizar la consulta
     * @return un dto con una lista de datos PaAfsPlanificacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPaAfsPlanificacionfiltrardo(PaAfsPlanificacionDTO paAfsPlanificacionDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los plan de validacion de afs en pa
     *
     * @return un dto que contiene un listado con todos los planes de validacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPlanValidacion() throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los plan de validacion de afs en pa por id planificacion
     *
     * @param idPlanificacion contiene el id de la planificacion para realizar la consulta
     * @return un dto que contiene un listado con todos los planes de validacion filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosPlanValidacionPorPlanificacion(Long idPlanificacion) throws SpddExceptions;


    /**
     * Metodo que permite modificar un plan de validacion
     * metodo para guardar un plan de apertura
     *
     * @param peticion contiene informacion de los estados PaAfsPlanValidacion
     * @return un dto con la respuesta de exito o fracaso PaAfsPlanValidacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaAfsPlanValidacionDTO modificarEstadoPaAfsPlanValidacion(PaAfsPlanValidacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite agregar una entidad a un plan de validacion
     *
     * @param peticion contiene la informacion de una nuevo plan de validacion
     * @return un dto con la respuesta de exito o fracaso PaAfsPlanValidacio
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaAfsPlanValidacionDTO agregarEntidadPaAfsPlanValidacion(PaAfsPlanValidacionDTO peticion) throws SpddExceptions;

    /**
     * Método que me registra una PaAfsPlanificacion
     *
     * @param peticion contiene la informacion de un nuevo PaAfsPlanificacion
     * @return un dto con la respuesta de exito o fracaso PaAfsPlanificacionDTO
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaAfsPlanificacionDTO registrarPaAfsPlanificacion(PaAfsPlanificacionDTO peticion) throws SpddExceptions;

    /**
     * metodo que permite actualizar una planificacion
     *
     * @param peticion contiene la informacion actualizada sobre el PaAfsPlanificacion existente
     * @return un dto con la respuesta de exito o fracaso PaAfsPlanificacionDTO
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaAfsPlanificacionDTO actualizarPaAfsPlanificacion(PaAfsPlanificacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite guardar un nuevo plan de apertura
     *
     * @param peticion contiene la informacion de un nuevo plan de apertura
     * @return un dto con la respuesta de exito o fracaso PaAfsPlanAperturaDTO
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaAfsPlanAperturaDTO guardarPlanApertura(PaAfsPlanAperturaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar PaAfsPlanValidacionDTO a partir de una planificacion y un codigo entidad
     *
     * @param idPlanificacion contiene el id de la planificacion para realizar la consulta
     * @param codigoEntidad   contiene el codigo de entidad para realizar la consulta
     * @return un dto que contiene la informacion del PaAfsValidacion filtrado
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaAfsPlanValidacionDTO obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(Long idPlanificacion, String codigoEntidad) throws SpddExceptions;


    /**
     * Método que permite consultar la lista de planificaciones de forma ordenada descendentemente
     * por medio del campo de consecutivo
     *
     * @return un dto que contiene un listado de todas las planificaiones ordenadas por consecutivo
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodasLasPlanificacionesOrdenadasConsecutivoDesc() throws SpddExceptions;

    /**
     * Método que me permite validar el select de tipo proceso para el registro de planificaciones
     *
     * @param idPlanDesarrollo contiene el id del plan de desarrollo para realizar la consulta
     * @param idLsTipoPlan     contiene el id del tipo de plan para realizar la consulta
     * @return un dto que contiene un listado del select de tipo de proceso, filtrado por los ids
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO validacionSelectTipoProcesoPlanificacion(Long idPlanDesarrollo, Long idLsTipoPlan) throws SpddExceptions;

    /**
     * Metodo general para la exportación de reportes
     *
     * @param parametros parametros necesarios para la consulta
     * @return un objeto de tipo PaAfsPlanificacionDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions excepcion general segplan
     */
    PaAfsPlanificacionDTO obtenerUltimaPlanificacionPorFiltros(PaAfsPlanificacionDTO parametros) throws SpddExceptions;
}
