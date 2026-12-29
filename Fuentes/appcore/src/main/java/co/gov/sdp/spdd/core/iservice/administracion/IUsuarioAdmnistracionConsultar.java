package co.gov.sdp.spdd.core.iservice.administracion;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.UsuarioEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.UsuariosDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz para implementar todos las funcionalidades de consulta para el
 * modulo de admnistracion
 *
 * @author Bryan munoz
 * @version 1.0 19/10/2020
 */
public interface IUsuarioAdmnistracionConsultar {

    /**
     * Medoto para consultar usuario a traves de un parametro especifico
     *
     * @param peticion contiene un dto con un filtro para consultar el usuario
     * @return un objeto de tipo dto con la informacion filtrada
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    GenericoDTO consultarUsuario(UsuariosDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite obtener los registros de la relacion entre usuario y entidad, ya que un usuario
     * se le puede relacionar varias entidades
     *
     * @param peticion Objeto de tipo UsuarioEntidadDTO con la informacion por la cual se quiere paginar o filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspodiente al filtro o paginado
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosUsuarioEntidadFiltrado(UsuarioEntidadDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener los usuarios por rol, tener en cuenta que si no se le envia la entidad traera los usuarios internos, y si
     * se le envia la entidad entonces treara los externos. Se debe enviar tambien la aplicacion y los nombres de rol concatenados por ','
     *
     * @param peticion objeto de tipo UsuariosDTO que contiene la informacion necesaria.
     * @return un dto que contiene el listado de todos los usuario encontrados a partir de un rol
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarUsuarioPorRol(UsuariosDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite obtener los usuarios por rol, tener en cuenta que si no se le envia la entidad traera los usuarios internos, y si
     * se le envia la entidad entonces treara los externos. Se debe enviar tambien la aplicacion y los nombres de rol concatenados por ','
     * Excluye la entidad principal del usuario
     *
     * @param peticion objeto de tipo UsuariosDTO que contiene la informacion necesaria.
     * @return un dto que contiene el listado de todos los usuarios consultados a partir del filtro de asignadas
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodosUsuarioEntidadFiltradoSoloAsignadas(UsuarioEntidadDTO peticion) throws SpddExceptions;
}
