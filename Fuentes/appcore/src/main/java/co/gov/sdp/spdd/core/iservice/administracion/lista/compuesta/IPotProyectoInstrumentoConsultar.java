package co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PotProyectoInstrumentoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que maneja los metodos asociados con consultar un
 * potProyectoInstrumento
 *
 * @author Bryan Munoz
 * @version 1.0 09/11/2020
 */
public interface IPotProyectoInstrumentoConsultar {

    /**
     * Metodo que obtiene todos los potProyectoInstrumento
     *
     * @return una lista con todos los potProyectoInstrumentos en la bd
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosProyectoInstrumento() throws SpddExceptions;

    /**
     * Metodo que sirve para obtener el paginado
     *
     * @param peticion objeto de tipo dto que contiene la informacion necesaria para realizar la consulta
     * @return un dto que contiene el paginado filtrado
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPaginado(PotProyectoInstrumentoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appData y appCore para consultar todos lo PotProyectoInstrumento agrupados
     * por PotProyecto y concatenados sus PotInstrumentos
     *
     * @return un objeto GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodosPotProyectoInstrumentoAgrupadosPorPotProyecto() throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appData y appCore para consultar un PotProyectoInstrumento por medio de su
     * PotProyecto, es decir concatenando los PotInstrumentos
     *
     * @param idPotProyecto Long que representa el identificador del potProyecto por el cual se va a agrupar
     * @return un objeto de tipo PotProyectoInstrumentoDTO
     * @throws SpddExceptions excepcion general de Segplan
     */
    PotProyectoInstrumentoDTO consultarPotProyectoInstrumentoAgrupadoPorIdPotProyecto(Long idPotProyecto) throws SpddExceptions;
}
