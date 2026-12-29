package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaAfsPlanApertura;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Afs Plan Apertura que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 15/10/2020
 */
public interface IPaAfsPlanAperturaServiceRepo
        extends IOperacionesBasicasFacade<PaAfsPlanApertura, Long>, Serializable {

    /**
     * Metodo que permite obtener un plan apertura por vigencia y planificacion
     * @param vigencia        Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @return un objeto de tipo PaAfsPlanApertura que contiene la informacion filtrada
     */
    PaAfsPlanApertura obtenerPorVigencia(Long vigencia, Long idPlanificacion);

    /**
     * Metodo que permite obtener una lista de plan de apertura por la planificacion
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @return una lista de tipo PaAfsPlanApertura que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPlanApertura> obtenerPorPlanificacion(Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que me permite obtener los palnesApertura por codigoEntidadYPlanificacion
     * @param codigoEntidad   string que representa el codigo de la entidad para filtrar la consulta
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @return objeto de tipo PaAfsPlanApertura que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaAfsPlanApertura obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(String codigoEntidad, Long idPlanificacion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener Version Pa Afs Plan Apertura Por Codigo Entidad Y Planificacion
     * @param codigoEntidad   string que representa el codigo de la entidad para filtrar la consulta
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @return una lista de tipo PaAfsPlanApertura que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPlanApertura> obtenerVersionPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(String codigoEntidad, Long idPlanificacion)
            throws SpddExceptions;

    /**
     * Metodo que me permite obtener los palnesApertura por codigoEntidad
     * @param codigoEntidad string que representa el codigo de la entidad para filtrar la consulta
     * @return una lista de tipo PaAfsPlanApertura que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPlanApertura> obtenerPorEntidad(String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener Por Id Tema Id Planificacion
     * @param idTema          Long que contiene el  id del Tema para filtrar la consulta
     * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
     * @return una lista de tipo PaAfsPlanApertura que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaAfsPlanApertura> obtenerPorIdTemaIdPlanificacion(Long idTema, Long idPlanificacion) throws SpddExceptions;

    /**
     * Obtiene la lista de plan apertura de POAI vigente de acuerdo a una entidad
     *
     * @param codigoEntidad codigo entidad a filtrar
     * @param reglaProceso  regla de negocio del proceso a filtrar
     * @param anio vigencia a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general Segplan
     */
    List<PaAfsPlanApertura> obtenerPaAfsPlanAperturaVigentePorCodigoEntidadVigenciaYProceso(
            String codigoEntidad, String reglaProceso, Long anio) throws SpddExceptions;
}
