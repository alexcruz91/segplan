package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFinanciaDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFinancia;
import co.gov.sdp.spdd.data.model.bp.BpProyInvIniciativa;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpProyInvFinancia que contiene la declaracion 
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 06/06/2020
 */
public interface IBpProyInvFinanciaServiceRepo extends IOperacionesBasicasFacade<BpProyInvFinancia, Long>, Serializable {

	/**
	 * Metodo que permite obtener los BpProyInvAporte por el identificador del proyecto
	 * @param idProyInversion Long que representa el identificador del proyecto
	 * @param paginador       Objeto de tipo pageable que contiene la informacion para paginar
	 * @return una lista de tipo BpProyInvFinancia con la informacion correspondiente
	 */
	Page<BpProyInvFinancia> obtenerPorIdTodosProyInvFiancia(Long idProyInversion, Pageable paginador);
	
	
	/**
	 * Metodo que permite obtener los ProyInvFinancia por el Id de proyecto de inversion y por idLsFuente
	 * @param idLsFUente id del argumento ls asociado
	 * @param idProyectoInv id del proyecto de inversion
	 * @return BpProyInvFinanciaDTO con la informacion determinada
	 */
	BpProyInvFinancia consultarProyInvFinanciaPorIdLSFuYIdProy(Long idLsFUente, Long idProyectoInv);
	
	/**
	 * Metodo que permite consultar los ProyInvFinancia por el Idfuente
	 * @param idFuente Long que representa el identificador de la fuente
	 * @return BpProyInvFinanciaDTO con la informacion determinada
	 */
	BpProyInvFinancia consultarProyInvFinanciaPorId(Long idFuente);
}
