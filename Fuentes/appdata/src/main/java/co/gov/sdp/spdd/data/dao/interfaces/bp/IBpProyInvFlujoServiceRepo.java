package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpProyInvAtribPdl;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFlujo;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPoblacion;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpProyInvFlujo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 23/06/2020
 */
public interface IBpProyInvFlujoServiceRepo extends IOperacionesBasicasFacade<BpProyInvFlujo, Long>, Serializable {

	/**
	 * Metodo que permite consultar todos los BpProyInvFlujo asociados a un BpProyInvComponente
	 * @param idBpProyInvComponente Long que representa el proyecto de inversion componente
	 * @return una lista BpProyInvFlujo con todos los archivos asociados a un proyecto de inversión
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	List<BpProyInvFlujo> obtenerTodosBpProyInvFlujoAsociadosABpProyInvComponente(Long idBpProyInvComponente) throws SpddExceptions;


	/**
	 * Metodo que permite eliminar todos los BpProyInvFlujo que se encuentren en la lista
	 * @param listaBpProyInvFlujo List lista BpProyInvFlujo con todos los archivos asociados a un proyecto de inversión
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	void eliminarTodos(List<BpProyInvFlujo> listaBpProyInvFlujo) throws SpddExceptions;

}
