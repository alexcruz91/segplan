package co.gov.sdp.spdd.core.icontroller.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PotProyectoInstrumentoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import com.fasterxml.jackson.core.JsonProcessingException;

/**
 * Interface que tiene todos los metodos del controlador PotProyectoInstrumento
 *
 * @author Bryan Munoz
 * @version 1.0 10/11/2022
 */
public interface IPotProyectoInstrumentoController {

    /**
     * Metodo que obtiene todos los potProyectoInstrumento que hay en la bd
     *
     * @param peticion objeto de tipo dto que contiene la informacion necesaria para realizar la consulta
     * @return una lista con todos los potProyectoInstrumento
     */
    GenericoDTO obtenerTodos(PotProyectoInstrumentoDTO peticion);

    /**
     * Metodo que registra un proyecto instrumento en la bd
     *
     * @param potProyectoInstrumentoDTO objeto con campos a registrar en la bd
     * @return un objeto dto con un codigo y mensaje de respuesta
     * @throws JsonProcessingException excepcion al validar JSON
     */
    PotProyectoInstrumentoDTO registrarProyectoInstrumento(PotProyectoInstrumentoDTO potProyectoInstrumentoDTO) throws JsonProcessingException;

    /**
     * Metodo que modifica un proyecto instrumento de la bd
     *
     * @param potProyectoInstrumentoDTO objeto con campos a modificar de la bd
     * @return un objeto dto con un codigo y mensaje de respuesta
     */
    PotProyectoInstrumentoDTO modificarProyectoInstrumento(PotProyectoInstrumentoDTO potProyectoInstrumentoDTO);

    /**
     * Metodo que obtiene los instrumentos de POT
     *
     * @return resultados obtenidos
     */
    GenericoDTO obtenerPotInstrumento();

    /**
     * Obtiene las obras POT
     *
     * @return resultados obtenidos
     */
    GenericoDTO obtenerPotObra();

    /**
     * MEtodo que permite la comunicacion entre appData y appCore para consultar todos lo PotProyectoInstrumento agrupados
     * por PotProyecto y concatenados sus PotInstrumentos
     *
     * @return un objeto GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerTodosPotProyectoInstrumentoAgrupadosPorPotProyecto() throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appData y appCore para consultar un PotProyectoInstrumento por medio de su
     * PotProyecto, es decir concatenando los PotInstrumentos
     *
     * @param idPotProyecto Long que representa el identificador del potProyecto por el cual se va a agrupar
     * @return un objeto de tipo PotProyectoInstrumentoDTO
     */
    PotProyectoInstrumentoDTO consultarPotProyectoInstrumentoAgrupadoPorIdPotProyecto(Long idPotProyecto);

    /**
     * Metodo que permite registrar un PotProyectoInstrumento con los PotProyecto concatenados
     *
     * @param peticion objeto de tipo PotProyectoInstrumentoDTO con la informacion a registrar
     * @return un objeto de tipo PotProyectoInstrumentoDTO
     */
    PotProyectoInstrumentoDTO registrarPotProyectoInstrumentoAgrupadosPorPotProyecto(PotProyectoInstrumentoDTO peticion);

    /**
     * Metodo que permite modficar un PotProyectoInstrumento con los PotProyecto concatenados
     *
     * @param peticion objeto de tipo PotProyectoInstrumentoDTO con la informacion a modificar
     * @return un objeto de tipo PotProyectoInstrumentoDTO
     */
    PotProyectoInstrumentoDTO modificarPotProyectoInstrumentoAgrupadosPorPotProyecto(PotProyectoInstrumentoDTO peticion);

}
