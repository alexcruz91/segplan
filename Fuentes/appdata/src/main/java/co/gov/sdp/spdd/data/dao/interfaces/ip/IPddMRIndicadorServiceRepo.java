package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMRIndicadorDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddMRIndicador;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Mr Indicador de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Bryan Muños
 * @version 1.0 24/04/2020
 */
public interface IPddMRIndicadorServiceRepo extends IOperacionesBasicasFacade<PddMRIndicador, Long> {

    /**
     * Metodo que obtiene todos los indicadores de un meta resultado
     * @param peticion objeto de tipo PddMRIndicadorDTO que contiene informacon para filtrar la consulta
     * @param inicio   Long que representa el inicio del paginado
     * @param limite   Integer que representa el final del paginado
     * @return un objeto de filtroDTO con la informacion filtrada y paginada
     * @throws SpddExceptions excepcion general de Segplan
     */
    FiltroDTO obtenerTodosIndicadoresPorMetaResultado(PddMRIndicadorDTO peticion, Long inicio, Integer limite)
            throws SpddExceptions;

    /**
     * Metodo que permite validar Indicador Meta Resultado
     * @param idIndicador     Long que contiene el id del Indicador para filtrar la consulta
     * @param idMetaResultado long que contiene el id del PddMrPdl para filtrar la consulta
     * @return objeto de tipo PddMRIndicador que contiene la validacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMRIndicador validarIndicadorMetaResultado(Long idIndicador, Long idMetaResultado) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Por Id Meta Resultado
     * @param idMetaResultado long que contiene el id del PddMrPdl para filtrar la consulta
     * @return lista que contiene todos los pdd MR indicadores
     */
    List<PddMRIndicador> obtenerTodosPorIdMetaResultado(Long idMetaResultado);

    /**
     * Metodo que permite obtener Todos Ordenados ASC
     * @return lista con los pdd MR indicadores ordenados
     */
    List<PddMRIndicador> obtenerTodosOrdenadosASC();


}
