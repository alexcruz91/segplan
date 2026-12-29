package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpProyInvComponente;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpProyInvComponente que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 23/06/2020
 */
public interface IBpProyInvComponenteServiceRepo extends IOperacionesBasicasFacade<BpProyInvComponente, Long>, Serializable{

	/**
	 * Metodo que permite obtener los registros asociados a un BpProyecto inversion
	 * @param idProyectoInversion Long que representa el identificador del proyecto de inversion
	 * @return List de BpProyInvComponente con la informacion requerida
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public List<BpProyInvComponente> obtenerTodosPorIdProyectoInversion(Long idProyectoInversion) throws SpddExceptions;

	
	/**
	 * Metodo que permite obtener un objeto de tipo BpProyInvComponente por id de proyecto de inversion,
	 * por producto y por actividad
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion
	 * @param idProducto      Long que representa el identificador del producto MGA
	 * @param idActividad     Long que representa el identificador de la actividad MGA
	 * @param idLsInsumo      Long que representa el identificador de Ls Insumo
	 * @return un objeto de tipo BpProyInvComponente con la informacion determinada
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public BpProyInvComponente obtenerPorIdProyectoPorIdProductoPorIdActividad(Long idProyInversion, Long idProducto, Long idActividad,Long idLsInsumo) throws SpddExceptions;

	/**
	 * Metodo que permite obtener la lista de componentes de inversión sin guardar asociadas a un proyecto de inversión
	 * @param idProyInversion Long que representa el identificador de un proyecto de inversión
	 * @return una lista con los componentes sin guardar
	 */
	public List<BpProyInvComponente> obtenerTodosPorIdProyectoInversionSinGuardar(Long idProyInversion);

	/**
	 * Obtiene los componentes de inversión asociados a una actividad
	 *
	 * @param idActividad ID BP actividad a filtrar
	 * @return resultados obtenidos
	 */
    List<BpProyInvComponente> consultarBpProyInvComponentePorIdActividad(Long idActividad);
}
