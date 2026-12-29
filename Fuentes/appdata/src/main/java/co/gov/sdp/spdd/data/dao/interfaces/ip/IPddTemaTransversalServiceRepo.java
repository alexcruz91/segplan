package co.gov.sdp.spdd.data.dao.interfaces.ip;


import java.util.List;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddTemaTransversalDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddTemaTransversal;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Tema Transversal de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 16/07/2020
 */
public interface IPddTemaTransversalServiceRepo extends IOperacionesBasicasFacade<PddTemaTransversal, Long> {

    /**
     * Metodo que permite filtrar por algun campo en especifico de Pdd Tema Transversal
     * @param pddTemaTransversalDTO objeto de tipo PddTemaTransversalDTO que contiene la informacion para filtrar.
     * @param inicio                long que indica la pagina
     * @param limite                Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     * @throws SpddExceptions Excepcion general de Segplan
     */
    FiltroDTO filtrarPorCampo(PddTemaTransversalDTO pddTemaTransversalDTO, Long inicio, Integer limite) throws SpddExceptions;

    /**
     * Metodo que permite obtener Por Descripcion Y Id del Plan de Desarrollo
     * @param descripcion      String que contiene la decripcion para filtrar la consulta
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo  para filtrar la consulta
     * @return un objeto de tipo PddTemaTransversal que contiene el pdd filtrado
     */
    PddTemaTransversal obtenerPorDescripcionYIdPlanDesarrollo(String descripcion, Long idPlanDesarrollo);

    /**
     * Metodo que permite obtener todos los temas transversales de una entidad
     * @param codigoEntidad String identificador de la entidad de la cual se quieren consultar sus temas transversales
     * @param idPdd         long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return una lista de PddTemaTransversal que pertenecen a la entidad
     */
    List<PddTemaTransversal> obtenerTemasPorCodigoEntidadYPDD(String codigoEntidad, Long idPdd);

    /**
     * Metodo que permite obtener Temas Por Id Pdd
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo  para filtrar la consulta
     * @return una lista de tipo PddTemaTransversal que contiene la informacion filtrada
     */
    List<PddTemaTransversal> obtenerTemasPorIdPdd(Long idPlanDesarrollo);
}
