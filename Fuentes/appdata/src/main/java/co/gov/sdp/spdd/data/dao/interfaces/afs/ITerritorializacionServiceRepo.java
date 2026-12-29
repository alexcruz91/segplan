package co.gov.sdp.spdd.data.dao.interfaces.afs;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.TerritorializacionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.Territorializacion;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interfaz de servicio repositorio para manejar las consultas basicas a la base
 * de datos de la entidad ProyectosInversionUsuario
 *
 * @author nicolas Zuluaga
 * @version 1.0 09/09/2020
 */
public interface ITerritorializacionServiceRepo
		extends IOperacionesBasicasFacade<Territorializacion, Long>, Serializable {

	/**
	 * Metodo que permite filtrar por algun campo en especifico de Territorializacion
	 * @param territorializacionDTO objeto DTO de tipo TerritorializacionDTO que contiene la informacion para filtrar.
	 * @param inicio                long que indica la pagina
	 * @param limite                Integer que indica la cantidad de elementos a filtrar
	 * @return un objeto de tipo FiltroDTO con la informacion filtrada
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public FiltroDTO filtrarPorCampo(TerritorializacionDTO territorializacionDTO, Long inicio, Integer limite)
			throws SpddExceptions;

	/**
	 * Metodo de peticion que permite obtener informacion de localizacion teniendo encuenta localidad, barrio, Upz
	 * @param idLsBarrio    Long que representa el identificador Ls del barrio
	 * @param idLsUpz       Long que representa el identificador Ls de la Upz
	 * @param idLsLocalidad Long que representa el identificador Ls de la Localidad
	 * @return un objeto de tipo Territorializacion
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public Territorializacion buscarPorLsBarrioYLsUpzYLsLocalidad(Long idLsBarrio, Long idLsUpz, Long idLsLocalidad)
			throws SpddExceptions;

	/**
	 * Metodo de peticion que permite obtener informacion de localizacion teniendo encuenta vereda, UPL, Localidad
	 * @param idLsVereda    Long que representa el identificador Ls de la vereda
	 * @param idLsUpr       Long que representa el identificador Ls de la Upr
	 * @param idLsLocalidad Long que representa el identificador Ls de la Localidad
	 * @return un objeto de tipo Territorializacion
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public Territorializacion buscarPorLsVeredaYLsUpr(Long idLsVereda, Long idLsUpr, Long idLsLocalidad)
			throws SpddExceptions;

	/**
	 * Metodo de peticion que permite obtener informacion de localizacion teniendo encuenta el nombre de la Localidad
	 * @param localidad String que representa la Localidad
	 * @return un objeto de tipo Territorializacion
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public List<Territorializacion> buscarPorLocalidad(String localidad) throws SpddExceptions;

	/**
	 * Metodo de peticion que permite obtener informacion de localizacion teniendo encuenta el id de la Localidad
	 * @param idLocalidad Long que representa el identificador Ls de la Localidad
	 * @return un objeto de tipo Territorializacion
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public List<Territorializacion> obtenerPorIdLocalidad(Long idLocalidad) throws SpddExceptions;
	
	/**
	 * Metodo que permite obtener todos los identificadores de las UPR relacionadas a la localidad
	 * @param idLocalidad Long que representa el identificador de la localidad
	 * @return una lista de Longs que representa los identificadores de las UPR
	 */
	public List<Long> obtenerTodosIdLsUprPorIdLocalidad(Long idLocalidad);
	
	/**
	 * Metodo que permite obtener todos los identificadores de las UPZ relacionadas a la localidad
	 * @param idLocalidad Long que representa el identificador de la localidad
	 * @return una lista de Longs que representa los identificadores de las UPZ
	 */
	public List<Long> obtenerTodosIdLsUpzPorIdLocalidad(Long idLocalidad);
	
	

}
