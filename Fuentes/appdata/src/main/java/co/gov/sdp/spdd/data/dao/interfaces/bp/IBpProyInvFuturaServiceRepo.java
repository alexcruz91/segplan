package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFutura;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpProyInvFutura que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 01/07/2020
 */
public interface IBpProyInvFuturaServiceRepo extends IOperacionesBasicasFacade<BpProyInvFutura, Long>, Serializable{

	/**
	 * Metodo que permite obtener los registros asociados a un BpProyectoInversion
	 * @param idProyectoInversion Long que representa el indentificador del Proyecto de Inversion
	 * @return List de ProyectoInversion con la informacion requerida
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	List<BpProyInvFutura> obtenerTodosPorIdProyectoInversion(Long idProyectoInversion) throws SpddExceptions;

	/**
	 * Metodo que permite obtener un BpProyInvFutura por id del proyecto y por numero
	 * @param idProyInversion Long que representa el indentificador del Proyecto de Inversion
	 * @param numero          Long que respresenta el numero del pddNivelAtributo de primer nivel que se quiere buscar
	 * @return una lista de tipo BpProyInvFutura con la informacion correspondiente
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	BpProyInvFutura consultarBpProyInvFUturaPorNumeroYIDproyInv(Long idProyInversion, Long numero) throws SpddExceptions;
}
