package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpProyInvCompApp;
import co.gov.sdp.spdd.data.model.bp.BpProyInvComponente;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpProyInvCompApp que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 27/07/2020
 */
public interface IBpProyInvCompAppServiceRepo extends IOperacionesBasicasFacade<BpProyInvCompApp, Long>, Serializable{

	
	/**
	 * Metodo que permite obtener todos los registros por BpProyInv
	 * @param idProyectoInversion Long que representa el indentificador del BpProyectoInversion
	 * @return List de BpProyInvCompApp con la informacion requerida
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public List<BpProyInvCompApp> obtenerTodosBpProyInvCompAppPorIdProyectoInversion(Long idProyectoInversion) throws SpddExceptions;
	
}
