package co.gov.sdp.spdd.data.dao.interfaces.ip;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddSubtemaTransversalDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddSubtemaTransversal;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Subtema Transversal de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 16/07/2020
 */
public interface IPddSubtemaTransversalServiceRepo extends IOperacionesBasicasFacade<PddSubtemaTransversal, Long> {

    /**
     * Metodo que permite filtrar por algun campo en especifico de Pdd
     * @param pddSubtemaTransversalDTO objeto de tipo PddSubtemaTransversalDTO que contiene la informacion para filtrar.
     * @param inicio                   long que indica la pagina
     * @param limite                   Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     * @throws SpddExceptions Excepcion general de Segplan
     */
    FiltroDTO filtrarPorCampo(PddSubtemaTransversalDTO pddSubtemaTransversalDTO, Long inicio, Integer limite) throws SpddExceptions;

    /**
     * Metodo que permite obtener Por Descripcion Y IdTema
     * @param descripcion String que contiene la descripcion para filtrar la consulta
     * @param idTema      Long que contiene el  id del Tema para filtrar la consulta
     * @return un objeto de tipo PddSubtemaTransversal que contien el informacion requerida
     */
    PddSubtemaTransversal obtenerPorDescripcionYIdTema(String descripcion, Long idTema);
}
