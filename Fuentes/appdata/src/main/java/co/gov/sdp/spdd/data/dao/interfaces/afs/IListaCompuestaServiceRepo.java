package co.gov.sdp.spdd.data.dao.interfaces.afs;

import java.io.Serializable;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ListaCompuestaDTO;
import co.gov.sdp.spdd.data.model.afs.ListaCompuesta;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interfaz de servicio repositorio para manejar las consultas basicas a la base
 * de datos de la entidad Linea Compuesta
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
public interface IListaCompuestaServiceRepo extends IOperacionesBasicasFacade<ListaCompuesta, Long>, Serializable  {

	/**
	 * Metodo que permite filtrar por algun campo en especifico de Lista Compuesta
	 *
	 * @param listaCompuestaDTO     objeto de tipo ListaCompuestaDTO que contiene la informacion para filtrar.
	 * @param inicio                long que indica la pagina
	 * @param limite                Integer que indica la cantidad de elementos a filtrar
	 * @return un objeto de tipo FiltroDTO con la informacion filtrada
	 */
	public FiltroDTO filtrarPorCampo(ListaCompuestaDTO listaCompuestaDTO, Long inicio, Integer limite);

}
