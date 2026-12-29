package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFileArbol;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;
/**
 * Interface de service repo que esta relacionado a BpProyInvFileArbol que contiene la declaracion 
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 16/06/2020
 */
public interface IBpProyInvFileArbolServiceRepo extends IOperacionesBasicasFacade<BpProyInvFileArbol, Long>, Serializable {

	/**
	 * Metodo que permite obtener todos los archivos asociados por proyecto de inversión 
	 * @param idProyecto Long identificador del proyecto de inversión 
	 * @return una lista BpProyInvFileArbol con todos los archivos asociados a un proyecto de inversión
	 */
	public List<BpProyInvFileArbol> obtenerArchivosPorIdProyectoInversion(Long idProyecto);
	
	/**
	 * Metodo que permite obtener el archivo asociado al PI mas actual con el consecutivo mayor
	 * @param idProyInversion Long que representa el identificador del PI
	 * @return objeto de tipo BpProyInvFileArbol
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public BpProyInvFileArbol obtenerUltimoArchivoPorIdProyectoInversion(Long idProyInversion) throws SpddExceptions;

}
