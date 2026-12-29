package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.bp.BpProyInvAtribPdl;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpProyInvAtribPdd que contiene la declaracion 
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 24/06/2020
 */
public interface IBpProyInvAtribPdlServiceRepo extends IOperacionesBasicasFacade<BpProyInvAtribPdl, Long>, Serializable {
	
	/**
	 * Metodo que permite elimiar todos los BpProyInvAtribPdl de la lista
	 * @param listaBpProyInvAtribPdl lista de BpProyInvAtribPdl que se quieren eliminar
	 */
	public void eliminarTodos(List<BpProyInvAtribPdl> listaBpProyInvAtribPdl);
	
	/**
	 * Metodo que permite obtener todos las relaciones de AtributoNivelPdl con BpProyectoInversion por medio del proyecto de inversion
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion
	 * @return una lista de BpProyInvAtribPdl con la informacion correspondiente
	 */
	public List<BpProyInvAtribPdl> obtenerTodosPorIdProyInversion(Long idProyInversion);
	
	/**
	 * Metodo que permite obtener un BpProyInvAtribPdd por medio de su llave de unicidad entre el nivelAtributoPdd y el proyectoInversion
	 * @param idAtributoPdl   Long que represneta el identificador del nivel del atributo
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion.
	 * @return un objeto de tipo BpProyInvAtribPdd con la informacion correspondiente
	 */
	public BpProyInvAtribPdl obtenerPorIdAtributoYIdProyInversion(Long idAtributoPdl, Long idProyInversion);
	
	/**
	 * Metodo que permite obtener un BpProyInvAtribPdl por medio de su relacion con pdlNiveAtributo
	 * @param idAtributoPdl Long que represneta el identificador del nivel del atributo
	 * @return una lista de BpProyInvAtribPdl con la informacion correspondiente
	 */
	public List<BpProyInvAtribPdl> obtenerTodosPorIdAtributo(Long idAtributoPdl);
}
