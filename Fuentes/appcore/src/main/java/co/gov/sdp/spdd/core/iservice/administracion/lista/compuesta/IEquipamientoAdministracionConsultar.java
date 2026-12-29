package co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.EquipamientoDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz para implementar todos las funcionalidades de consulta para el
 * modulo de admnistracion
 *
 * @author Raul Londono Murillo
 * @version 1.0 23/05/2020
 */
public interface IEquipamientoAdministracionConsultar {

    /**
     * Metodo para obtener la lista de todos los equipamientos
     *
     * @return Objeto Generico que contiene la lista de todos los equimientos
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEquipamientoTodos() throws SpddExceptions;

    /**
     * Metodo que sirve para obtener el paginado
     *
     * @param peticion objeto de tipo dto que contiene informacion necesaria para realizar la consulta
     * @return un dto que contiene el paginado del modulo de administracion
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    GenericoDTO obtenerPaginado(EquipamientoDTO peticion) throws SpddExceptions, JsonProcessingException;

}
