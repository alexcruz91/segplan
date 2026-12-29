package co.gov.sdp.spdd.core.icontroller.administracion.ls;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ParametroGeneralDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que implementa los metodos del controlador de parametro general
 *
 * @author Bryan Munoz
 * @version 1.0 20/06/2020
 */
public interface IParametroGeneralController {

    /**
     * Metodo post para editar un parametro
     *
     * @param peticion campos a editar
     * @return un objeto tipo dto con un codigo y mensaje de respuesta
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    ParametroGeneralDTO editarParametro(ParametroGeneralDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo get para traer todos los parametros
     *
     * @param peticion objeto de tipo dto que contiene informacion necesaria para realizar la consulta
     * @return una lista tipo genericoDTO con la lista de parametros, un codgio
     * y mensaje de respuesta
     */
    GenericoDTO obtenerTodos(ParametroGeneralDTO peticion);

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener un ParametroGeneral por el nombre
     *
     * @param nombre String que represneta el nombre del parametro general
     * @return un dto que contiene un listado de ParametroGeneral filtrado
     */
    ParametroGeneralDTO consultarParametroGeneralPorNombre(String nombre);
}
