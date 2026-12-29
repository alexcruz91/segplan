package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaPOAIProyecto;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa POAI Proyecto que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 25/11/2020
 */
public interface IPaPOAIProyectoServiceRepo extends IOperacionesBasicasFacade<PaPOAIProyecto, Long>, Serializable {

    /**
     * Metodo que permite obtener la consulta que obtiene todos PaPOAIProyecto por idProyInversion
     * @param idProyInversion Long que representa el identificador de un proyecto de inversion
     * @return una lista de tipo PaPOAIProyecto que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaPOAIProyecto> obtenerTodosPaPOAIProyectoPorIdProyInversion(Long idProyInversion)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener la consulta que obtiene todos PaPOAIProyecto por idProyInversion y vigencia
     * @param idProyInversion Long que representa el identificador de un proyecto de inversion
     * @param vigencia        Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaPOAIProyecto que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaPOAIProyecto> obtenerTodosPaPOAIProyectoPorIdProyInversionYVigencia(Long idProyInversion,
                                                                               Long vigencia) throws SpddExceptions;
}
