package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.io.Serializable;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFileFormula;
import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpProyInvFileFormula que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 09/07/2020
 */
public interface IBpProyInvFileFormulaServiceRepo extends IOperacionesBasicasFacade<BpProyInvFileFormula, Long>, Serializable {


	/**
	 * Metodo que permite obtener el BpProyInvFileFormula asociado a un proyecto de inversion
	 * @param idProyInversion Long que representa el identificador del proyecto de inversión
	 * @return un objeto de tipo BpProyInvFileFormula con la informacion filtrada
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public BpProyInvFileFormula obtenerBpProyectoInversionPorIdProyInv(Long idProyInversion) throws SpddExceptions;

	/**
	 * Metodo que permite obtener el ProyInvFileFormula asociado a un proyecto de inversion
	 * @param idProyInversion Long que representa el identificador del proyecto de inversión
	 * @return un objeto de tipo BpProyInvFileFormula con la informacion filtrada
	 */
	BpProyInvFileFormula obtenerProyInvFileFormulaPorIdroyInv(Long idProyInversion);


}
