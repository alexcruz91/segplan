package co.gov.sdp.spdd.data.dao.interfaces.afs;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.Entidad;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interfaz de servicio repositorio para manejar las consultas basicas a la base
 * de datos de la entidad Entidad
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
public interface IEntidadServiceRepo extends IOperacionesBasicasFacade<Entidad, String>, Serializable  {

	/**
	 * Metodo que se encarga de obtener todos los registros de alcaldias locales
	 * @param idArgumento Long que representa el identificador del consultarAlcaldiasLocales
	 * @return Una lista de AlcaldiasLocales con todos los registros correspondientes
	 */
	public List<Entidad> consultarAlcaldiasLocales(Long idArgumento);

	/**
	 * Metodo que se encarga de obtener todos las entidades
	 *
	 * @return Una lista de entidades con todos los registros correspondientes
	 */
	public List<Entidad> consultarTodos();
	
	/**
	 * Metodo que permite obtener todas las entidades que NO tengan la clasificacion pasada como parametro
	 * @param idLsClasificacion Long que representa el identificador de lel argumento de lista simple por el cual se quiere filtrar
	 * @return una lsita de entidades con todos los registros correspondientes
	 */
	public List<Entidad> obtenerTodasDiferentesAIdLsClasificacion(Long idLsClasificacion);

	/**
	 * Metodo que se encarga de obtener todos los registros de las entidades Distritales filtrada
	 *
	 * @param idLsClasificacion Long que representa el identificador de lel argumento de lista simple por el cual se quiere filtrar
	 * @param temaTransversal   List Lista de temas transversales
	 * @param idPdd             Long que representa el id del PDD
	 * @return Una lista de entidades con todos los registros correspondientes
	 */
	public List<Entidad> obtenerEntidadesDistritalesTemaTransversal(Long idLsClasificacion, List<Long> temaTransversal, Long idPdd);

	/**
	 * Metodo que se encarga de obtener todos los registros de las entidades Alcaldias filtrada
	 *
	 * @param idLsClasificacion Long que representa el identificador de lel argumento de lista simple por el cual se quiere filtrar
	 * @param temaTransversal   List Lista de temas transversales
	 * @param idPdd             Long que representa el id del PDD
	 * @return Una lista de entidades con todos los registros correspondientes
	 */
	public List<Entidad> obtenerEntidadesAlcaldiasTemaTransversal(Long idLsClasificacion, List<Long> temaTransversal, Long idPdd);

	/**
	 * Metodo que se encarga de obtener todos los registros de las entidades filtrada
	 *
	 * @param temaTransversal   List Lista de temas transversales
	 * @param idPdd             Long que representa el id del PDD
	 * @return Una lista de entidades con todos los registros correspondientes
	 */
	public List<Entidad> obtenerTodasEntidadesTemaTransversal(List<Long> temaTransversal, Long idPdd);

	/**
	 * Metodo que se encarga de obtener todos los registros de las entidades filtrada por Sector
	 * @param idLsClasificacion Long que representa el identificador de lel argumento de lista simple por el cual se quiere filtrar
	 * @param sector            String que representa el sector por el cual se quiere filtrar
	 * @return Una lista de entidades con todos los registros correspondientes
	 */
	public List<Entidad> obtenerEntidadesPorClasificacionSector(Long idLsClasificacion, String sector);

	/**
	 * Metodo que se encarga de obtener todos los registros de las entidades Distritales filtrada por Sector
	 * @param idLsClasificacion Long que representa el identificador de lel argumento de lista simple por el cual se quiere filtrar
	 * @param sector            String que representa el sector por el cual se quiere filtrar
	 * @return Una lista de entidades con todos los registros correspondientes
	 */
	public List<Entidad> obtenerEntidadesDistritalesPorClasificacionSector(Long idLsClasificacion, String sector);

	/**
	 * Metodo que se encarga de obtener todos los registros de las entidades filtrada por Politica publica
	 * @param politicaPublica  List Lista de elementos de politica publica
	 * @param idPdd            Long que representa el id del PDD
	 * @return Una lista de entidades con todos los registros correspondientes
	 */
	public List<Entidad> obtenerTodasEntidadesPorPoliticaPulicaIdPdd(List<Long> politicaPublica, Long idPdd);

	/**
	 * Metodo que se encarga de obtener todos los registros de las entidades iguales al idLsClasificacion
	 * @param idLsClasificacion Long que representa el identificador de lel argumento de lista simple por el cual se quiere filtrar
	 * @return Una lista de entidades con todos los registros correspondientes
	 */
	List<Entidad> obtenerTodasEntidadIgualesAIdLsClasificacion(Long idLsClasificacion);

	/**
	 * Metodo que permite obtener todas las entidades relacionadas a las PotObra de ultimo nivel del Pot en estado pasado como parametro
	 * @param estado String que representa el estado del pot
	 * @return una lista de Entidad
	 */
	public List<Entidad> obtenerTodasRelacionadasAPotObraDeUltimoNivelDePotEnEstado(String estado);
	
	/**
	 * Metodo que permite obtener todas las entidades que no tengan null los campos idLsClasificacion, idLsAsociacion, y idBancoProyecto
	 * @return Una lista de entidades con todos los registros correspondientes
	 */
	public List<Entidad> obtenerTodosNoNullIdBancoProyectoIdLsClasificacionIdLsAsociacion();
	
	/**
	 * Metodo que permite obtener todas las entidades ordenadas de forma descendente
	 * @return Una lista de entidades con todos los registros correspondientes
	 */
	public List<Entidad> listarTodasLasEntidadesDesc();

	/**
	 * Metodo que permite obtener todas las diferentes Id ls Clasificacion
	 * @param idClasificacion Long que representa el id de la clasificacion
	 * @param equipamientos	  List Lista que representa los equipamientos
	 * @param idPdd           Long que representa el id del PDD
	 * @return Una lista de Id ls Clasificacion con todos los registros correspondientes
	 */
	public List<Entidad> obtenerTodasDiferentesAIdLsClasificacionYPorEquipamiento(Long idClasificacion, List<Long> equipamientos,Long idPdd);

	/**
	 * Metodo que permite obtener todas las iguales Id ls Clasificacion
	 * @param idClasificacion Long que representa el id de la clasificacion
	 * @param equipamientos	  List Lista que representa los equipamientos
	 * @param idPdd           ong que representa el id del PDD
	 * @return una lista de Id ls Clasificacion con todos los registros correspondientes
	 */
	public List<Entidad> obtenerTodasIgualesAIdLsClasificacionYPorEquipamiento(Long idClasificacion, List<Long> equipamientos, Long idPdd);
}
