package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaCiudadanaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPoblacionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPoblacion;
import co.gov.sdp.spdd.data.model.bp.BpProyInvProducto;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpProyInvPoblacion que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 06/06/2020
 */
public interface IBpProyInvPoblacionServiceRepo
		extends IOperacionesBasicasFacade<BpProyInvPoblacion, Long>, Serializable {

	/**
	 * Metodo que permite obtener todos BpProyInvPoblacion por el identificador del proyecto paginados
	 * @param idProyectoInversion Long que representa el identificador del proyecto
	 * @param paginador           objeto de tipo pageable que contiene la informacion para paginar
	 * @return un objeto de tipo BpProyInvPoblacion con la informacion correspondiente
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	Page<BpProyInvPoblacion> obtenerTodosGruposEtarios(Long idProyectoInversion,
			Pageable paginador) throws SpddExceptions;

	/**
	 * Metodo que consulta un grupo etario por proyecto de inversion
	 * @param idProyectoInversion Long que representa el identificador del proyecto
	 * @return una lista de tipo BpProyInvPoblacion con los resultados obtenidos
	 * @throws SpddExceptions excepcion general
	 */
	List<BpProyInvPoblacion> obtenerGrupoEtarioPorIdProyectoInversion(Long idProyectoInversion) throws SpddExceptions;

	/**
	 * Metodo que permite validar unicidad con las llaves ingresadas como parametro
	 * @param idLsEtario Long que representa el identificador del argumento de lista simple de grupo etario
	 * @param idProyInv  Long que representa el identificador del proyecto
	 * @return un objeto de tipo BpProyInvPoblacion con la informacion correspondiente
	 */
	BpProyInvPoblacion obtenerPorIdLsEtarioYIdProyInv(Long idLsEtario, Long idProyInv);

}
