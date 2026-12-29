package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddMrIndicadorSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Mr Indicador Seg de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 23/10/2020
 */
public interface IPddMrIndicadorSegServiceRepo
		extends IOperacionesBasicasFacade<PddMrIndicadorSeg, Long>, Serializable {

	/**
	 * Metodo que permite obtener todos los PddMrIndicadorSeg por idIndMr
	 * @param idIndMr Long que representa el identificador de MrIndicador
	 * @return una lista con elementos tipo PddMrIndicadorSeg con la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	List<PddMrIndicadorSeg> obtenerTodosPddMrIndicadorSegPorIdIndMr(Long idIndMr) throws SpddExceptions;

}
