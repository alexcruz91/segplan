package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpIniciativaCondicion;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpAIniciativaCondicion que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author bryanmunoz
 * @version 1.0 14/05/2020
 */
public interface IBpIniciativaCondicionServiceRepo extends IOperacionesBasicasFacade<BpIniciativaCondicion, Long> {

	/**
	 * Metodo que permite obtener todos los registros relacionados de la Iniciativa
	 * @param idIniciativa Long que representa el indificador de la Iniciativa
	 * @return una lista de elementos de BpIniciativaCondicion
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public List<BpIniciativaCondicion> obtenerCondicionesPorIniciativa(Long idIniciativa) throws SpddExceptions;

	/**
	 * Metodo que permite eliminar todas las condiciones de las Iniciativas
	 * @param listaCondiciones List que representa los elementos de BpIniciativaCondicion
	 */
	public void eliminarTodasLasCondicionesInciativas(List<BpIniciativaCondicion> listaCondiciones);
	
	/**
	 * Metodo que permite obtener una BpIniciativaCondicion por medio de su llave de unicidad
	 * @param idLsCondicion Long que representa el identificador del argumetno de lista simple de condicion
	 * @param idIniciativa  Long que rerepsenta el identificador de la iniciativa
	 * @return un objeto de tipo BpIniciativaCondicion
	 */
	public BpIniciativaCondicion obtenerPorIdLsCondicionYIdIniciativa(Long idLsCondicion, Long idIniciativa);
}
