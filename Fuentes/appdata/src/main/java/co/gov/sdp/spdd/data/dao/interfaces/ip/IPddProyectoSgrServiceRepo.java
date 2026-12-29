package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddProyectoSgr;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Proyecto Sgr de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 27/10/2020
 */
public interface IPddProyectoSgrServiceRepo extends IOperacionesBasicasFacade<PddProyectoSgr, Long>, Serializable {

    /**
     * Metodo que permite obtener todos pddProyectoSgr por idNivelAtributo
     * @param idNivelAtributo Long que contiene el id del nivel atributo para filtrar la consulta
     * @return lista de tipo PddProyectoSgr que contiene los elementos filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddProyectoSgr> obtenerTodosPddProyectoSgrPorIdNivelAtributo(Long idNivelAtributo)
            throws SpddExceptions;
}
