package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddSubtemaEntidad;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Subtema Entidad de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 16/07/2020
 */
public interface IPddSubtemaEntidadServiceRepo extends IOperacionesBasicasFacade<PddSubtemaEntidad, Long> {

    /**
     * Metodo que permite obtener Por Id Subtema
     * @param idSubtema Long que contiene el  id del Subtema para filtrar la consulta
     * @return una lista de tipo PddSubtemaEntidad que contiene la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddSubtemaEntidad> obtenerPorIdSubtema(Long idSubtema) throws SpddExceptions;

    /**
     * Metodo que permite obtener Por Id Subtema Y Codigo Entidad
     * @param idSubtema     Long que contiene el id del Subtema para filtrar la consulta
     * @param codigoEntidad String que contiene el codigo de la Entidad para filtrar la consulta
     * @return un objeto de tipo PddSubtemaEntidad que contiene la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddSubtemaEntidad obtenerPorIdSubtemaYCodigoEntidad(Long idSubtema, String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener Entidad Por Id Tema
     * @param idTema Long que contiene el id del Tema para filtrar la consulta
     * @return una lista de tipo PddSubtemaEntidad que contiene la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddSubtemaEntidad> obtenerEntidadPorIdTema(Long idTema) throws SpddExceptions;
}
