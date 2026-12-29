package co.gov.sdp.spdd.core.icontroller.administracion.ls;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ListaSimpleDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface que tiene todos los metodos a implementar del controlador
 *
 * @author BryanMunoz
 * @version 1.0 26/02/2020
 */
public interface IListaSimpleController {

    /**
     * Metodo que crea una lista simple
     *
     * @param listaSimpleDTO objeto dto a crear en la bd
     * @return un objeto con un mensaje y un codigo respuesta
     * @throws SpddExceptions excepcion general de Segplan
     */
    ListaSimpleDTO crearListSimple(ListaSimpleDTO listaSimpleDTO) throws SpddExceptions;

    /**
     * Metodo que modifica una lista simple de la bd
     *
     * @param listaSimpleDTO objetoa modificar
     * @return un objeto con un mensaje y un codigo de respuesta
     * @throws SpddExceptions excepcion general de Segplan
     */
    ListaSimpleDTO modificarListaSimple(ListaSimpleDTO listaSimpleDTO) throws SpddExceptions;

    /**
     * Metodo que trae todas las listas registradas
     *
     * @param peticion son los datos a filtrar
     * @return un tipo ListaSimple en una lista
     */
    GenericoDTO paginado(ListaSimpleDTO peticion);

    /**
     * Metodo que sirve para obtener la informacion por id
     *
     * @param id Long que contiene el id para filtrar la consulta
     * @return un dto que contiene un listado con la informacion filtrada
     */
    ListaSimpleDTO obtenerPorId(Long id);

    /**
     * Consulta la lista simple por nombre
     *
     * @param nombre nombre a consultar
     * @return lista obtenida
     */
    ListaSimpleDTO obtenerPorNombre(String nombre);
}
