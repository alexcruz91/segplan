package co.gov.sdp.spdd.core.iservice.administracion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.UsuariosDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz para implementar todos las funcionalidades de consulta para el
 * modulo de admnistracion
 *
 * @author Raul Londono Murillo
 * @version 1.0 20/06/2020
 */
public interface IProyectoInversionAdmnistracionConsultar {

    /**
     * Metodo para obtener la lista de proyectos de inversion asignados a un
     * usuario
     *
     * @param peticion Objeto DTO con los datos del usuario a buscar
     * @return Objeto Generico que contiene la lista de los proyectos asignados
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerProyectoInversionAsignados(UsuariosDTO peticion) throws SpddExceptions;

    /**
     * Metodo para obtener la lista de proyectos de inversion que se pueden
     * asignar
     *
     * @return Objeto Generico que contiene la lista de los proyectos
     * disponibles
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerProyectoInversionDisponibles() throws SpddExceptions;

    /**
     * Metodo para obtener la lista de todos los proyectos de inversion
     *
     * @return Objeto Generico que contiene la lista de todos los proyectos de
     * inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerProyectoInversionTodos() throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y appCore para obtener un proyecto de inversion por medio de su identificador
     *
     * @param id Long que representa el identificador del proyecto de inversion
     * @return dto que contien la informacion del proyecto inversion filtrado en la consutla
     * @throws SpddExceptions excepcion general de Segplan
     */
    ProyectoInversionDTO consultarProyectoInversionPorId(Long id) throws SpddExceptions;


}
