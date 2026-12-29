package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaAfsPlanValidacion;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Afs Plan Validacion que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 13/11/2020
 */
public interface IPaAfsPlanValidacionServiceRepo
        extends IOperacionesBasicasFacade<PaAfsPlanValidacion, Long>, Serializable {

    /**
     * Metodo que permite consultar un PaAfsPlanValidacion por el idPlanificacion y el codigoEntidad
     * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
     * @param codigoEntidad   String que contiene el codigo de la Entidad necesario para realizar la consulta
     * @return un objeto de tipo PaAfsPlanValidacion que contiene la informacion filtrada
     */
    PaAfsPlanValidacion obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(Long idPlanificacion,
                                                                               String codigoEntidad);

    /**
     * Metodo que permite obtener Version Pa Afs Validacion Por Codigo Entidad Y Id Planificacion
     * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
     * @param codigoEntidad   String que contiene el codigo de la Entidad necesario para realizar la consulta
     * @return una lista de tipo PaAfsPlanValidacion que contiene la informacion filtrar
     */
    List<PaAfsPlanValidacion> obtenerVersionPaAfsValidacionPorCodigoEntidadYIdPlanificacion(Long idPlanificacion, String codigoEntidad);

    /**
     * Metodo que consulta los plan validacion por id planificacion
     * @param idPlanificacion Long que representa el id de la planificacion asociada
     * @return una lista de tipo PaAfsPlanValidacion que contiene la informacion filtrar
     */
    List<PaAfsPlanValidacion> obtenerPorIdPlanificacion(Long idPlanificacion);

    /**
     * Metodo que permite obtener Por Id Tema Id Planificacion
     * @param idTema          Long que contiene el  id del Tema para filtrar la consulta
     * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
     * @return una lista de tipo PaAfsPlanApertura que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPlanValidacion> obtenerPorIdTemaIdPlanificacion(Long idTema, Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite consultar un PaAfsPlanValidacion por el idPlanificacion y el codigoEntidad
     * que tenga informacion en PA
     * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
     * @param codigoEntidad   String que contiene el codigo de la Entidad necesario para realizar la consulta
     * @return un objeto de tipo PaAfsPlanValidacion que contiene la informacion filtrada
     */
    PaAfsPlanValidacion obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacionConInformacionPA(
            Long idPlanificacion, String codigoEntidad) throws SpddExceptions;
}
