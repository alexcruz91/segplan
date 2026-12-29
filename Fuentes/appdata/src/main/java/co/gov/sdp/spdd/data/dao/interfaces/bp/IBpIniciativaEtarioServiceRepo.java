package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpIniciativaEtario;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpAIniciativaEtario que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author bryanmunoz
 * @version 1.0 16/04/2020
 */
public interface IBpIniciativaEtarioServiceRepo extends IOperacionesBasicasFacade<BpIniciativaEtario, Long> {

	/**
	 * Metodo que permite obtener todos los registros grupo por Iniciativa
	 * @param idIniciativa Long que representa el indificador de la Iniciativa
	 * @return una lista de elementos de BpIniciativaEtario
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	List<BpIniciativaEtario> obtenerGrupoPorIniciativa(Long idIniciativa) throws SpddExceptions;

	/**
	 * Metodo que permite eliminar todos los registros relacionados
	 * @param listaUbicaciones List que representa los elementos de BpIniciativaEtario
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	void eliminarTodos(List<BpIniciativaEtario> listaUbicaciones) throws SpddExceptions;
	
	/**
	 * Metodo que permite obtenre una BpIniciativaEtario por medio de su llave de unicidad
	 * @param idLsEtario   Long que representa el identificador del argumento de lista simple de grupo etario
	 * @param idIniciativa Long que representa el identificador de la iniciativa
	 * @return un objeto de tipo BpIniciativaEtario
	 */
	BpIniciativaEtario obtenerPorIdLsEtarioYIdIniciativa(Long idLsEtario, Long idIniciativa);
}
