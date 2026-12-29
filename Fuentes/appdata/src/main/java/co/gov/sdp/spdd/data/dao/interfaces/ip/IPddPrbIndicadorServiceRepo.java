package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbIndicadorDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddPrbIndicador;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Prb Indicador de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Juan David
 * @version 1.0 20/03/2020
 */
public interface IPddPrbIndicadorServiceRepo extends IOperacionesBasicasFacade<PddPrbIndicador, Long> {

    /**
     * Metodo que permite obtener la lista de PrbIndicador filtrado y paginados
     * @param pddPrbIndicadorDTO objeto que contiene la informacion para filtrar y paginar
     * @param inicio             Long que representa el inicio de la paginacion
     * @param limite             Integer que representa el final de la paginacion
     * @return un filtroDTO con la informacion correspondiente
     */
    FiltroDTO obtenerTodosFiltrado(PddPrbIndicadorDTO pddPrbIndicadorDTO, Long inicio, Integer limite);

    /**
     * Metodo que permite obtener Prb Indicador Por Problematica
     * @param id Long que contiene el id para filtrar la consulta
     * @return lista de los prb indicadores filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddPrbIndicador> obtenerPrbIndicadorPorProblematica(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Por Indicidicador Y Problematica
     * @param idIndicador    Long que contiene el id del Indicador para filtrar la consulta
     * @param idProblematica Long que representa el identificador de la problematica para filtrar la consulta
     * @return objeto de tipo PddPrbIndicador que contiene la informacion filtrada
     */
    PddPrbIndicador consultarPorIndicidicadorYProblematica(Long idIndicador, Long idProblematica);

}
