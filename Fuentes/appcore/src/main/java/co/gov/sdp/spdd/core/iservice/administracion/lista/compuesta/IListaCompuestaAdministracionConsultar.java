package co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ListaCompuestaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz para implementar todos las funcionalidades de consulta para el
 * modulo de admnistracion
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
public interface IListaCompuestaAdministracionConsultar {

    /**
     * Metodo para obtener la lista de todos los proyectos de inversion
     *
     * @return Objeto Generico que contiene la lista de todos los proyectos de
     * inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerListaCompuestaTodos() throws SpddExceptions;

    /**
     * Metodo para obtener una lista por id
     *
     * @param idListaCompuesta id de la lista compuesta que se desea obtener
     * @return un objeto tipo dto con un codgio y mensaje de respuesta
     * @throws SpddExceptions excepcion general de Segplan
     */
    ListaCompuestaDTO obtenerLista(Long idListaCompuesta) throws SpddExceptions;

    /**
     * Metodo para obtener el paginado de la lista compuesta
     *
     * @param peticion dto que contiene la informacion para la consulta
     * @return un dto que contiene el paginado de la lista compuesta filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPaginado(ListaCompuestaDTO peticion) throws SpddExceptions;
}
