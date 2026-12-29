package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbPoblacionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddPrbPoblacion;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Prb Poblacion de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Juan David
 * @version 1.0 19/03/2020
 */
public interface IPddPrbPoblacionServiceRepo extends IOperacionesBasicasFacade<PddPrbPoblacion, Long> {

    /**
     * Metodo que permite validar Reglas Poblacion
     * @param descripcion    String que contiene la descripcion de la regla
     * @param idProblematica Long que representa el identificador de la problematica para filtrar la consulta
     * @return un objeto de tipo PddPrbPoblacion que contiene la validacion de la regla
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddPrbPoblacion validarReglasPoblacion(String descripcion, Long idProblematica) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pdd Prb Poblacion Por Id Problematica
     * @param peticion objeto de tipo PddPrbPoblacionDTO que contiene informacion para el filtro de la consulta
     * @param inicio   Long que representa la pagina de inicio para el paginado
     * @param limite   Integer que representa el liminte de registros para el paginado
     * @return un filtroDto que contiene el total y la lista paginada
     * @throws SpddExceptions excepcion general de Segplan
     */
    FiltroDTO obtenerPddPrbPoblacionPorIdProblematica(PddPrbPoblacionDTO peticion, Long inicio, Integer limite) throws SpddExceptions;

}
