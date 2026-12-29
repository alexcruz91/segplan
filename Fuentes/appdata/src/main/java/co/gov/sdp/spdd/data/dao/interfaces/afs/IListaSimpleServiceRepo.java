package co.gov.sdp.spdd.data.dao.interfaces.afs;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ListaSimpleDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.ListaSimple;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;

/**
 * Interfaz de servicio repositorio para manejar las consultas basicas a la base
 * de datos de la entidad Lista Simple
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
public interface IListaSimpleServiceRepo extends IOperacionesBasicasFacade<ListaSimple, Long>, Serializable {

    /**
     * Metodo que permite filtrar por algun campo en especifico de Lista Simple
     *
     * @param listaSimpleDTO objeto de tipo listaSimpleDTO que contiene la informacion para filtrar.
     * @param inicio         long que indica la pagina
     * @param limite         Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general de segplan
     */
    public FiltroDTO filtrarPorCampo(ListaSimpleDTO listaSimpleDTO, Long inicio, Integer limite) throws SpddExceptions;

    /**
     * Consulta la lista simple por nombre
     *
     * @param nombre nombre a consultar
     * @return lista obtenida
     * @throws SpddExceptions excepcion general de Segplan
     */
    ListaSimple obtenerPorNombre(String nombre) throws SpddExceptions;

}
