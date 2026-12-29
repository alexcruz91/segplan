package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.bp.BpProyInvAtribPdd;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpProyInvAtribPdd que contiene la declaracion 
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 24/06/2020
 */
public interface IBpProyInvAtribPddServiceRepo extends IOperacionesBasicasFacade<BpProyInvAtribPdd, Long>, Serializable {
	
	/**
	 * Metodo que permite elimiar todos los BpProyInvAtribPdd de la lista
	 * @param listaBpProyInvAtribPdd lista de BpProyInvAtribPdd que se quieren eliminar
	 */
	public void eliminarTodos(List<BpProyInvAtribPdd> listaBpProyInvAtribPdd);
	
	/**
	 * Metodo que permite obtener todos las relaciones de AtributoNivelPdd con BpProyectoInversion por medio del proyecto de inversion
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion
	 * @return una lista de BpProyInvAtribPdd con la informacion correspondiente
	 */
	public List<BpProyInvAtribPdd> obtenerTodosPorIdProyInversion(Long idProyInversion);
	
	/**
	 * Metodo que permite obtener un BpProyInvAtribPdd por medio de su llave de unicidad entre el nivelAtributoPdd y el proyectoInversion
	 * @param idAtributoPdd   Long que represneta el identificador del nivel del atributo
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion.
	 * @return un objeto de tipo BpProyInvAtribPdd con la informacion correspondiente
	 */
	public BpProyInvAtribPdd obtenerPorIdAtributoYIdProyInversion(Long idAtributoPdd, Long idProyInversion);
	
	/**
	 * Metodo que permite obtener un BpProyInvAtribPdd relacion con el pddNivelAtributo
	 * @param idAtributoPdd Long que represneta el identificador del nivel del atributo
	 * @return una lista de BpProyInvAtribPdd con la informacion correspondiente
	 */
	public List<BpProyInvAtribPdd> obtenerTodosPorIdAtributo(Long idAtributoPdd);
}
