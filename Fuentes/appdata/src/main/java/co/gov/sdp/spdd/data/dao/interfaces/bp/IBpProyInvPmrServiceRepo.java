package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPmrDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvObraPot;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPmr;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpProyInvPmr que contiene la declaracion 
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 12/06/2020
 */
public interface IBpProyInvPmrServiceRepo extends IOperacionesBasicasFacade<BpProyInvPmr, Long>, Serializable {
	
	/**
	 * Metodo que permite obtener todas las relaciones entre proyecto de inversion y MRIndicador filtrados por sus campos
	 * @param bpProyInvPmrDTO objeto DTO de tipo BpProyInvPmrDTO que contiene la informacion para filtrar
	 * @param inicio          Long que representa la pagina de inicio para el paginado
	 * @param limite          Integer que representa el liminte de registros para el paginado
	 * @return un objeto de tipo FiltroDTO con la informacion filtrada
	 */
	FiltroDTO obtenerTodosFiltrado(BpProyInvPmrDTO bpProyInvPmrDTO, Long inicio, Integer limite);
	
	/**
	 * Metodo que permite obtener un BpProyInvPmr por medio de los campos de unicidad de idIndMr e idProyInversion
	 * @param idIndMr         Long que representa el identificador de MrIndicador
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion
	 * @return un objeto de tipo BpProyInvPmr con la informacion correspondiente.
	 */
	BpProyInvPmr obtenerPorIdIndMrYIdProyInversion(Long idIndMr, Long idProyInversion);
	
	/**
	 * Metodo que permite obtener todos los BpProyInvPmr por el identificador del proyecto de inversion
	 * @param idProyInversion Long que representa el identificador proyecto de inversion
	 * @return una lista de BpProyInvPmr con la iformacion correspondiente
	 */
	List<BpProyInvPmr> obtenerTodosPorIdProyInversion(Long idProyInversion);
	
	/**
	 * Metodo que permite eliminar de la BD todos los BpProyInvPmr pasados en la lista como parametro
	 * @param listaBpProyInvPmr lista de BpProyInvPmr que se desea elimimar
	 */
	void eliminarTodos(List<BpProyInvPmr> listaBpProyInvPmr);
}
