package co.gov.sdp.spdd.data.dao.interfaces.afs;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.UsuarioEntidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.UsuarioEntidad;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interfaz de servicio repositorio para manejar las consultas basicas a la base
 * de datos de la entidad UsuarioEntidad
 *
 * @author Raul Londono
 * @version 1.0 07/02/2020
 */
public interface IUsuarioEntidadServiceRepo extends IOperacionesBasicasFacade<UsuarioEntidad, Long>, Serializable  {
	
	/**
	 * Metodo que permite filtrar por algun campo en especifico de Usuario Entidad
	 * @param usuarioEntidadDTO     objeto DTO de tipo usuarioEntidadDTO que contiene la informacion para filtrar.
	 * @param inicio                long que indica la pagina
	 * @param limite                Integer que indica la cantidad de elementos a filtrar
	 * @return un objeto de tipo FiltroDTO con la informacion filtrada
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public FiltroDTO filtrarPorCampo(UsuarioEntidadDTO usuarioEntidadDTO, Long inicio, Integer limite)
			throws SpddExceptions;
	
	/**
	 * Metodo que direcciona para obtener los mensajes por usuario
	 *
	 * @param usuario String que representa al usuario que desea obtener mensajes
	 * @return una lista tipo GenericoDTO con un codigo y mensaje de respuesta
	 */
	public List<UsuarioEntidad> obtenerPorUsuario(String usuario);

}
