package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotDTO;
import co.gov.sdp.spdd.data.model.ip.Pot;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado al Pot que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Bryan Muños
 * @version 1.0 24/04/2020
 */
public interface IPotServiceRepo extends IOperacionesBasicasFacade<Pot, Long> {

    /**
     * Metodo que permite filtrar por algun campo en especifico de Pdd
     * @param peticion objeto de tipo PotDTO que contiene la informacion para filtrar.
     * @param inicio   long que indica la pagina
     * @param limite   Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     */
    FiltroDTO filtrarPorCampo(PotDTO peticion, Long inicio, Integer limite);

    /**
     * Metodo que permite obtener Por Codigo
     * @param codigoPot Long que contiene el codigo pot por el cual se va a filtrar la consulta
     * @return objeto de tipo pot que contiene la informacion filtrada
     */
    Pot obtenerPorCodigo(Long codigoPot);

    /**
     * Metodo que permite obtener el POT por estado
     * @param estado String que representa el estado del por por el cual se quiere filtar (Vigente | Finalizado)
     * @return una lista con la informacion correspondiente
     */
    List<Pot> obtenerTodosPorEstado(String estado);

    /**
     * Metodo que permite obtener los codigos por ordenados por codigo Pot
     * @return Lista de tipo pot que cotiene todos los elementos ordenados por codigo pot
     */
    List<Pot> obtenerTodosOrdenadosPorCodigoPot();
}
