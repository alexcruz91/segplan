package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddEntArmonizacion;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Ent Armonizazion de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 27/10/2020
 */
public interface IPddEntArmonizacionServiceRepo extends IOperacionesBasicasFacade<PddEntArmonizacion, Long> {

    /**
     * Metodo que permite obtener Pdd Ent Armonizacion Con Estado Abierto Por Codigo Entidad
     * @param codigoEntidad    String que representa a la entidad para filtrar la consulta
     * @param idPlanDesarrollo Long que representa el ID del plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo PddEntArmonizacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddEntArmonizacion obtenerPddEntArmonizacionConEstadoAbiertoPorCodigoEntidad(String codigoEntidad, Long idPlanDesarrollo)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Por Estado
     * @param estado Short que cotiene el estado para filtrar la consulta
     * @return un lista que contiene todos los pdd amornizacion filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddEntArmonizacion> obtenerTodosPorEstado(Short estado) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pdd Ent Armonizacion Por Codigo Entidad Y Id Plan Desarrollo
     * @param codigoEntidad    String que representa el codigo entidad para filtrar la consulta
     * @param idPlanDesarrollo Long que representa el ID del plan de desarrollo para filtrar la consulta
     * @return objeto de tipo PddEntArmonizacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddEntArmonizacion obtenerPddEntArmonizacionPorCodigoEntidadYIdPlanDesarrollo(String codigoEntidad, Long idPlanDesarrollo)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todas los registros de PddEntArmonizacion filtrados por plan de desarrollo
     * @param idPlanDesarrollo Long que representa el plan de desarrollo por el cual se quiere filtrar
     * @return una lista de PddEntArmonizacion
     */
    List<PddEntArmonizacion> obtenerTodosPorIdPlanDesarrollo(Long idPlanDesarrollo);

}
