package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddMetaResultadoSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a una Meta Resultado Seg de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 23/10/2020
 */
public interface IPddMetaResultadoSegServiceRepo
        extends IOperacionesBasicasFacade<PddMetaResultadoSeg, Long>, Serializable {

    /**
     * Metodo que permite obtener todos pddMetaResultadoSEg por idMetaResultado
     * @param idMetaResultado Long que contiene el id para filtrar la consulta
     * @return listado de todos los Pdd Meta Resultado Seg filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMetaResultadoSeg> obtenerTodosPddMetaResultadoSegPorIdMetaResultado(Long idMetaResultado)
            throws SpddExceptions;

}
