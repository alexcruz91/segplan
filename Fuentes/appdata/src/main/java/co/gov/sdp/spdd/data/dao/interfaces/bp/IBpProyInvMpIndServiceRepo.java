package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.bp.BpProyInvMpInd;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpProyInvMpInd que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author eleal@sumset.com
 * @version 1.0 03/07/2020
 */
public interface IBpProyInvMpIndServiceRepo  extends IOperacionesBasicasFacade<BpProyInvMpInd, Long>, Serializable {

	/**
	 * Metodo que permite obtener todos los BpProyInvMpInd por medio del identificodor del meta plan
	 * @param idProyMetaPlan Long que representa el identificador de la meta plan relacionada a un objetivo especifico
	 * @return una lista de BpProyInvMpInd con la informacion correspondiente
	 */
	List<BpProyInvMpInd> obtenerTodosPorIdProyMetaPlan(Long idProyMetaPlan);
	
	/**
	 * Metodo que permite eliminar todos los BpProyInvMpInd que se pasana en la lista
	 * @param lista lista de objeto de tipo BpProyInvMpInd que se desean eliminar
	 */
	void eliminarTodosPoridProyMetaPlan(List<BpProyInvMpInd> lista);
	
	/**
	 * Metodo que permite obtener un BpProyInvMpInd por medio del identificador de proyectoMetaPlan y el identificador de MetaProductoIndicador
	 * @param idProyMetaPlan Long que representa el identificador de la relacion entre proyecto estrategico y meta plan (metaProducto)
	 * @param idMetaProdInd  Long que representa el identificador de la relacion entre metaProducto e indicador
	 * @return un objeto de tipo BpProyInvMpInd con la iformacion correspondiente.
	 */
	BpProyInvMpInd obtenerPorIdProyMetaPlanYIdMetaProdInd(Long idProyMetaPlan, Long idMetaProdInd);

	/**
	 * Metodo que permite obtener todos los BpProyInvMpInd por idMetaProdInd
	 * @param idMetaProdInd Long que representa el identificador de la relacion entre metaProducto e indicador
	 * @return una lista de BpProyInvMpInd con la informacion correspondiente
	 */
	List<BpProyInvMpInd> obtenerTodosPorIdMetaProdInd(Long idMetaProdInd);
	
}
