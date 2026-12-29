package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaCrpDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaCrp;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Crp que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 02/02/2021
 */
public interface IPaCrpServiceRepo extends IOperacionesBasicasFacade<PaCrp, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los PaCrp por idProyInversion
     * @param peticion objeto de PaCrpDTO PddDTO que contiene la informacion para filtrar.
     * @param inicio   long que indica la pagina
     * @param limite   Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    FiltroDTO obtenerTodosPaCrpPorIdProyInversionFiltrado(PaCrpDTO peticion, Long inicio, Integer limite)
            throws SpddExceptions;

}
