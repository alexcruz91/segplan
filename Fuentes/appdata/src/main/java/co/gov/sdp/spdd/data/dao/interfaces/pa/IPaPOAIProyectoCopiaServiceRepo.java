package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaPOAIProyectoCopia;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa POAI Proyecto Copia que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 25/11/2020
 */

public interface IPaPOAIProyectoCopiaServiceRepo
        extends IOperacionesBasicasFacade<PaPOAIProyectoCopia, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los PaPOAIProyectoCopia por idPOAIProyecto
     * @param idPOAIProyecto Long que contiene el id PO AI Proyecto para filtrar la consulta
     * @return una lista de tipo PaPOAIProyectoCopia que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaPOAIProyectoCopia> obtenerTodosPaPOAIProyectoCopiaPorIdPOAIProyecto(Long idPOAIProyecto)
            throws SpddExceptions;

}
