package co.gov.sdp.spdd.core.icontroller.administracion;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ProyectosInversionUsuarioDTO;
import co.gov.sdp.nhspdd.common.dto.UsuariosDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface para definir los endpoints de los proyectos de inversion para el
 * modulo de administracion
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
public interface IProyectoInversionAdministracionController {

    /**
     * Metodo para asignar un proyecto de inversion a un usuario
     *
     * @param peticion Objeto DTO que contiene la informacion del usuario a
     *                 asignarle el proyecto de inversion y el proyecto de inversion
     *                 a asignar
     * @return Objeto DTO que contiene la informacion del proyecto de inversion y el
     * usuario asignado si la peticion se realiza satisfactoriamente, sino,
     * se enviara el objeto vacio con el respectivo mensaje de error
     * @throws JsonProcessingException excepcion validar JSON
     * @throws SpddExceptions          excepcion general
     */
    ProyectosInversionUsuarioDTO asignarProyectoInversion(ProyectosInversionUsuarioDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo para crear un proyecto de inversion
     *
     * @param peticion Objeto DTO que contiene la informacion del proyecto de
     *                 inversion
     * @return Objeto DTO que contiene la informacion del proyecto de inversion
     * creado si la peticion se realiza satisfactoriamente, sino, se enviara
     * el objeto vacio con el respectivo mensaje de error
     * @throws JsonProcessingException excepcion validar JSON
     * @throws SpddExceptions          excepcion general
     */
    ProyectoInversionDTO crearProyectoInversion(ProyectoInversionDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo para remover una signacion de un proyecto de inversion para un usuario
     *
     * @param peticion Objeto DTO que contiene la informacion del usuario al cual
     *                 removerle la asignacion el proyecto de inversion y el
     *                 proyecto de inversion a remover
     * @return Objeto DTO que contiene la informacion del usuario y el proyecto de
     * inversion removido si la peticion se realiza satisfactoriamente,
     * sino, se enviara el objeto vacio con el respectivo mensaje de error
     * @throws SpddExceptions excepcion general
     */
    ProyectosInversionUsuarioDTO removerAsignacionProyectoInversion(ProyectosInversionUsuarioDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que trae la lista completa de proyectos de inversion que el usuario
     * tiene asignado
     *
     * @param peticion usuario para consultar
     * @return Objeto DTO generico que contiene la lista de los proyectos de
     * inversion que el usuario tiene asignado
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerProyectosInversionAsignados(UsuariosDTO peticion) throws SpddExceptions;

    /**
     * Metodo que trae la lista de los proyectos de inversion que el usuario puede
     * ver
     *
     * @return Objeto DTO generico que contiene la lista de los proyectos de
     * inversion que el usuario puede ver
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerProyectosInversionDisponibles() throws SpddExceptions;

    /**
     * Metodo que trae la lista completa de proyectos de inversion que el usuario
     * puede ver
     *
     * @return Objeto DTO generico que contiene la lista de los proyectos de
     * inversion que el usuario puede ver
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerProyectosInversionTodos() throws SpddExceptions;

    /**
     * Metodo que permite obtener un proyecto de inversion por medio de su identificador
     *
     * @param id Long que representa el identificador del proyecto de inversion
     * @return Proyecto inversion encontrado
     */
    ProyectoInversionDTO consultarProyectoInversionPorId(Long id);
}
