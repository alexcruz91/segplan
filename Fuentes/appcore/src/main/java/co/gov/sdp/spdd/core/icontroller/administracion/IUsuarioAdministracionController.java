package co.gov.sdp.spdd.core.icontroller.administracion;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.UsuarioEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.UsuariosDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz del controlador UsuarioAdministracionController donde se establece
 * los metodos a usar en el proyecto
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
public interface IUsuarioAdministracionController {

    /**
     * Metodo que consulta un usuario
     *
     * @param peticion DTO con datos a consultar
     * @return resultado obtenido
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     */
    GenericoDTO consultarUsuario(UsuariosDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite obtener los usuarios por rol, tener en cuenta que si no se le envia la entidad traera los usuarios internos, y si
     * se le envia la entidad entonces treara los externos. Se debe enviar tambien la aplicacion y los nombres de rol concatenados por ','
     *
     * @param peticion objeto de tipo UsuariosDTO que contiene la informacion necesaria.
     * @return resultado obtenido
     */
    GenericoDTO consultarUsuarioPorRol(UsuariosDTO peticion);

    /**
     * Metodo que permite obtener los registros de la relacion entre usuario y entidad, ya que un usuario
     * se le puede relacionar varias entidades
     *
     * @param peticion Objeto de tipo UsuarioEntidadDTO con la informacion por la cual se quiere paginar o filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspodiente al filtro o paginado
     */
    GenericoDTO consultarTodosUsuarioEntidadFiltrado(UsuarioEntidadDTO peticion);

    /**
     * Metodo que permite obtener los registros de la relacion entre usuario y entidad, ya que un usuario
     * se le puede relacionar varias entidades, excluye la entidad principal del usuario
     *
     * @param peticion Objeto de tipo UsuarioEntidadDTO con la informacion por la cual se quiere paginar o filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspodiente al filtro o paginado
     */
    GenericoDTO consultarTodosUsuarioEntidadFiltradoSoloAsignadas(UsuarioEntidadDTO peticion);

}
