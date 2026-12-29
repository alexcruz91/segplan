package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;

import co.gov.sdp.spdd.data.model.bp.BpProyInvAnualiza;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFinancia;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpProyInvAnualiza que contiene la declaracion 
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 06/06/2020
 */
public interface IBpProyInvAnualizaServiceRepo extends IOperacionesBasicasFacade<BpProyInvAnualiza, Long>, Serializable {

	
	/**
	 * Metodo que permite obtener todos los BpProyInvAnualiza  segun el identificador fuente de inversion pasado como parametro
	 * @param idFuente  Long que representa el identificador dela fuente por el cual se va a filtra
	 * @param paginador Objeto de tipo pageable que contiene la informacion para paginar
	 * @return una lista de BpProyInvIniciativa
	 */
	public Page<BpProyInvAnualiza> obtenerPorIdTodosProyInvAnualiza(Long idFuente, Pageable paginador);

	/**
	 * Metodo que permite eliminar todos los ProyInvAnualiza por Id de la fuente asociada
	 * @param data lista de entidades que se desea mapear a DTO
	 */
	public void eliminarTodosPorIdFUente(List<BpProyInvAnualiza> data);

	/**
	 * Metodo que permite obtener todos los proyectos de inversion anuializados por id
	 * @param idFuente Long que representa el id de la fuente a filtrar
	 * @return una lista de BpProyInvAnualiza con la informacion correspondiente
	 */
	public List<BpProyInvAnualiza> obtenerPorIdTodosProyInvAnualizacion (Long idFuente);
}
