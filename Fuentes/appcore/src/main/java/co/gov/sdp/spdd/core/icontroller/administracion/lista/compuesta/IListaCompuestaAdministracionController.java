package co.gov.sdp.spdd.core.icontroller.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ListaCompuestaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interface para definir los endpoints de los proyectos de inversion para el
 * modulo de administracion
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
public interface IListaCompuestaAdministracionController {

    /**
     * Metodo que trae la lista completa de lista compuesta que el usuario puede
     * ver
     *
     * @param peticion objeto de tipo dto que contiene la informacion necesaria para realizar la consulta
     * @return Objeto DTO generico que contiene la lista de listas compuestas
     * que el usuario puede ver
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerListaCompuestaTodos(ListaCompuestaDTO peticion) throws SpddExceptions;

    /**
     * Metetodo que sirve para obtener toda la lista compuesta filtrada por id
     *
     * @param id Long que contienen el id para realizar la consulta
     * @return un dto que contiene la lista compuesta filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    ListaCompuestaDTO obtenerPorId(Long id) throws SpddExceptions;

}
