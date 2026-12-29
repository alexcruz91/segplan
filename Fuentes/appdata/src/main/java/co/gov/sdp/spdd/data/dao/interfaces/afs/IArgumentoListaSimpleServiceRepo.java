package co.gov.sdp.spdd.data.dao.interfaces.afs;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.dto.ArgumentoListaSimpleDTO;
import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 *  Interfaz de servicio repositorio para manejar las consultas basicas a la base
 *  de datos de la entidad Argumento Lista Simple
 *
 *  @author Raul Londono Murillo
 *  @version 1.0 07/02/2020
 */
public interface IArgumentoListaSimpleServiceRepo extends IOperacionesBasicasFacade<ArgumentoListaSimple, Long>, Serializable  {

 	/**
	 * Metodo que se encarga de obtener una lista simple de los argumentos referenciads por ID_LISTA_SIMPLE
	 * @param id Long que representa el argumento por id
	 * @return Una lista de ArgumentoListaSimple con todos los registros correspondientes
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public List<ArgumentoListaSimple> obtenerArgumentoPorLista(Long id) throws SpddExceptions;

	/**
	 * Metodo que se encarga de obtener una lista simple de los argumentos referenciads por nombre
	 * @param nombre String que representa el argumento por nombre
	 * @return Una lista de ArgumentoListaSimple con todos los registros correspondientes
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public List<ArgumentoListaSimple> obtenerArgumentoPorNombre(String nombre) throws SpddExceptions;

	/**
	 * Metodo que se encarga de obtener una lista simple de los argumentos referenciads por nombre y llave
	 * @param llave String que representa el argumento por llave
	 * @param nombre String que representa el argumento por nombre
	 * @return Una lista de ArgumentoListaSimple con todos los registros correspondientes
	 * @throws SpddExceptions excepcion general de Segplan
	 */

	public List<ArgumentoListaSimple> obtenerArgumentoSinPoai(String nombre, String llave) throws SpddExceptions;

	/**
	 * Metodo que se encarga de obtener los datosde un DTO filtrado por campo
	 * @param argumento archivoProcesadoDTO contiene las especificaciones del archivo
	 * @param inicio    archivo de tipo long contiene  inicio de lista
	 * @param limite    archivo de tipo integer que contiene fin de lista
	 * @return un objeto de tipo filtrarPorCampo con la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public FiltroDTO filtrarPorCampo(ArgumentoListaSimpleDTO argumento, Long inicio, Integer limite)throws SpddExceptions;
	

	/**
	 * Metodo que se encarga de obtener los datosde un DTO filtrado por campo
	 * @param idListaSimple archivo de long long contiene  inicio de lista
	 * @param argumento archivo de tipo String que contiene fin de lista
	 * @return Una lista de id ListaSimple con todos los registros correspondientes
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public ArgumentoListaSimple buscarIdListaSimple(Long idListaSimple, String argumento) throws SpddExceptions;

	/**
	 * Metodo que permite consultar o buscar los ArgumentosListaSimple que representa las tematicas que estan relacionadas con un plan de desarrollo
	 * @param idPlan Long que representa el identificador del plan de desarrollo del cual se necesitan las tematicas
	 * @return una lista de ArgumentoListaSimple que representa la lista de tematicas correspondiente al plan de desarrollo
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public List<ArgumentoListaSimple> obtenerArgumentoPorIdPdd(Long idPlan) throws SpddExceptions;
	

	/**
	 * Metodo que permite consultar o buscar los ArgumentosListaSimple que representa las tematicas que estan relacionadas con un plan de desarrollo
	 * @param idArgumento Long que representa el ide el argumento del plan de desarrollo del cual se necesitan las tematicas
	 * @return una lista de ArgumentoListaSimple que representa la lista de tematicas correspondiente al plan de desarrollo
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public ArgumentoListaSimple obtenerPorId(Long idArgumento) throws SpddExceptions;

	/**
	 * Metodo que permite obtener el ID_LS_ETNICO de condicion poblacional por id poblacion
	 *
	 * @param idPoblacion     lista de tipo Long que representa el identificador de la Poblacion
	 * @param idProyInversion lista de tipo Long que representa el identificador del proyecto inversion
	 * @return un objeto de tipo GenericoDTO con la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
    List<ArgumentoListaSimple> obtenerTodosArgumentoCondicionPoblacionalPorIdLsEtarioYProyectos(
			List<Long> idPoblacion, List<Long> idProyInversion) throws SpddExceptions;

    /**
	 * Metodo que sirve para obtener el argumento de lista simple por el campo de resultado
	 * @param resultado string que corresponde al valor por el cual se piensa buscar
	 * @return un objeto de tipo ArgumentoistaSimple con la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	//public ArgumentoListaSimple obtenerPorResultadoYNombreListaSimple(String resultado, String nombreListaSimple) throws SpddExceptions;
	
	/**
	 * Metodo que sirve para obtener el argumento de lista simple por el campo argumento y el identificador de lista simple
	 * @param argumento string que corresponde al valor por el cual se piensa buscar
	 * @param nombreListaSimple String que representa el nombre de la lista simple
	 * @return un objeto de tipo ArgumentoistaSimple con la informacion correspondiente
	 */
	//public ArgumentoListaSimple obtenerPorArgumentoYNombreListaSimple(String argumento, String nombreListaSimple);
}
