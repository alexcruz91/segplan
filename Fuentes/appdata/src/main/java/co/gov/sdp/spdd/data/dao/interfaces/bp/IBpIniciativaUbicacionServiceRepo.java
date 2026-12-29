package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpIniciativaUbicacion;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpAIniciativaUbicacion que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author bryanmunoz
 * @version 1.0 16/04/2020
 */
public interface IBpIniciativaUbicacionServiceRepo extends IOperacionesBasicasFacade<BpIniciativaUbicacion, Long> {

	/**
	 * Metodo que permite obtener todos los registros de las ubicaciones por Iniciativa
	 * @param idIniciativa Long que representa el indificador de la Iniciativa
	 * @return una lista de elementos de BpIniciativaUbicacion
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public List<BpIniciativaUbicacion> obtenerUbicacionPorIniciativa(Long idIniciativa) throws SpddExceptions;

	/**
	 * Metodo que permite eliminar todos los registros ubicaciones relacionados
	 * @param entities List que representa los elementos de BpIniciativaUbicacion
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public void eliminarTodosUbicaciones(List<BpIniciativaUbicacion> entities) throws SpddExceptions;
	
	/**
	 * Metodo que permite obtener una BpIniciativaUbicacion por medio de su llave de unicidad
	 * @param idTerritorializacion Long que representa el identificador de la territorializacion
	 * @param idIniciativa         Long que represneta el identificador de la iniciativa
	 * @return un objeto de tipo BpIniciativaUbicacion
	 */
	public BpIniciativaUbicacion obtenerPorIdTerritorializacionYIdIniciativa(Long idTerritorializacion, Long idIniciativa);
}
