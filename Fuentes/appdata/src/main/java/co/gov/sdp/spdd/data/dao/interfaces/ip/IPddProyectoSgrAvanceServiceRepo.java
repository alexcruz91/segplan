package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddProyectoSgrAvance;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Proyecto Sgr Avance de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 27/10/2020
 */
public interface IPddProyectoSgrAvanceServiceRepo
        extends IOperacionesBasicasFacade<PddProyectoSgrAvance, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los pdd Proyecto Sgr Avance por id Proy Sgr
     * @param idProySgr Long que representa el ID proyecto SGR a filtrar
     * @return Lista de tipo PddProyectoSgrAvance que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddProyectoSgrAvance> obtenerTodosPddProyectoSgrAvancePorIdProySgr(Long idProySgr)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los pdd Proyecto Sgr Avance por id Nivel Atributo
     * @param idAtributo Long que contiene el id del Atributo para filtrar la consulta
     * @return Lista de tipo PddProyectoSgrAvance que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddProyectoSgrAvance> obtenerTodosPddProyectoSgrAvancePorIdNivelAtributo(Long idAtributo)
            throws SpddExceptions;

}
