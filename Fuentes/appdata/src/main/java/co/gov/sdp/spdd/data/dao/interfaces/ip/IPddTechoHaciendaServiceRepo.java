package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddTechoHacienda;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Techo Hacienda de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
public interface IPddTechoHaciendaServiceRepo extends IOperacionesBasicasFacade<PddTechoHacienda, Long> {

    /**
     * Metodo que permite obtener Techo Hacienda Por PD
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return una lista de tipo PddTechoHacienda que contiene la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddTechoHacienda> obtenerTechoHaciendaPorPD(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite validar Techo Hacienda Por Pdd Entidad Y Vigencia
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param codigoEntidad    string que representa el codigo de la entidad para filtrar la consulta
     * @param vigencia         String que representa el año o vigencia por la cual se quiere filtrar
     * @return un objeto de tipo PddTechoHacienda que contiene la validacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddTechoHacienda validarTechoHaciendaPorPddEntidadYVigencia(Long idPlanDesarrollo, String codigoEntidad,
                                                                String vigencia) throws SpddExceptions;

    /**
     * Metodo que permite validar si el techo Hacienda de un pdd tiene anualizaciones.
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return lista de tipo PddTechoHacienda que contiene la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddTechoHacienda> validarAsociacionesTechoHacienda(Long idPlanDesarrollo) throws SpddExceptions;

}
