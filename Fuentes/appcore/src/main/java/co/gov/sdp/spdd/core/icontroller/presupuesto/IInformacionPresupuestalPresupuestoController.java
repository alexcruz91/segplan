package co.gov.sdp.spdd.core.icontroller.presupuesto;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.InformacionPresupuestalDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import com.fasterxml.jackson.core.JsonProcessingException;

/**
 * Interface para definir los endpoints de las informacion presupuestal para el
 * modulo de administracion
 *
 * @author Raul Londono Murillo
 * @version 1.0 02/06/2020
 */
public interface IInformacionPresupuestalPresupuestoController {

    /**
     * Metodo para crear una informacion presupuestal
     *
     * @param peticion Objeto DTO que contiene la informacion de la informacion
     *                 presupuestal
     * @return Objeto DTO que contiene la informacion de la informacion
     * presupuestal creada si la peticion se realiza satisfactoriamente, sino,
     * se enviara el objeto vacio con el respectivo mensaje de error
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    InformacionPresupuestalDTO crearInformacionPresupuestal(InformacionPresupuestalDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo para modificar informacion presupuestal
     *
     * @param peticion Objeto DTO que contiene la informacion de la informacion
     *                 presupuestal a modificar
     * @return Objeto DTO que contiene la informacion de la informacion
     * presupuestal si la peticion se realiza satisfactoriamente, sino, se
     * enviara el objeto vacio con el respectivo mensaje de error
     * @throws SpddExceptions excepcion general de Segplan
     */
    InformacionPresupuestalDTO modificarInformacionPresupuestal(InformacionPresupuestalDTO peticion) throws SpddExceptions;

    /**
     * Metodo para eliminar informacion presupuestal
     *
     * @param idInformacionPresupuestal Long que representa el identificador de la informacion presupuestal que se desea eliminar
     * @return Objeto DTO que contiene la informacion de la informacion
     * presupuestal si la peticion se realiza satisfactoriamente, sino, se
     * enviara el objeto vacio con el respectivo mensaje de error
     */
    InformacionPresupuestalDTO eliminarInformacionPresupuestal(Long idInformacionPresupuestal);

    /**
     * Metodo que permite obtener toda la informacion resupuestal
     *
     * @param peticion un objeto de tipo InformacionPresupuestalDTO que contiene la informacion necesaria para realizar la consulta
     * @return un dto que contiene un listado con toda la informacion presupuestal
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    GenericoDTO obtenerTodos(InformacionPresupuestalDTO peticion) throws JsonProcessingException;

    /**
     * Metodo que permite obtener la infromacion presupuestal por entidad
     *
     * @param codigo Long que sirve para filrar la consulta
     * @return un dto que contiene un listado con toda la informacion presupuesta filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerInformacionPresupuestalPorEntidad(Long codigo) throws SpddExceptions;

    /**
     * Metodo que permite obtener la infromacion presupuestal por plan de desarrollo
     *
     * @param codigo Long que sirve para filrar la consulta
     * @return un dto que contiene un listado con toda la informacion presupuesta filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerInformacionPresupuestalPorPlanDesarrollo(Long codigo) throws SpddExceptions;

    /**
     * Metodo que permite obtener el archivo de informacion
     *
     * @param id Long que sirve para filrar la consulta
     * @return un dto que contiene el archivo de informacion filtrado
     */
    GenericoDTO obtenerPorArchivoInfo(Long id);
}
