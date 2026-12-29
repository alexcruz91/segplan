package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpProyInvGrupo;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpProyInvGrupo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author nicolas Zuluaga
 * @version 1.0 25/08/2020
 */
public interface IBpProyInvGrupoServiceRepo extends IOperacionesBasicasFacade<BpProyInvGrupo, Long>, Serializable{

	/**
	 * Método que me obtiene La lista de BpProyInvGrupo asociados al proyecto de inversion
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion
	 * @return Lista de BpProyInvGrupo obtenida
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	List<BpProyInvGrupo> obtenerPorIdProyInversion(Long idProyInversion)throws SpddExceptions;

}
