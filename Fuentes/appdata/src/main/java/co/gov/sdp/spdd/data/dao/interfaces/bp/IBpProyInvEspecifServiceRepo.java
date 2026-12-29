package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.spdd.data.model.bp.BpProyInvEspecif;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpProyInvEspecif que contiene la declaracion 
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 28/05/2020
 */
public interface IBpProyInvEspecifServiceRepo  extends IOperacionesBasicasFacade<BpProyInvEspecif, Long>, Serializable {
	
	/**
     * Metodo que permite obtener un BpProyInvEspecif por la unicidad del campo especifico y el idProyInversion
     *
     * @param especifico          string que representa la descripcion del objetivo especifico
     * @param idProyInversion     Long que representa el identificador del proyecto de inversion
     * @param idObjetivoDescartar Long que representa el identificador de objetivo a descartar
     * @return Un objeto de tipo BpProyInvEspecif con la informacion correspondiente.
     */
	public BpProyInvEspecif obtenerPorEspecificoYIdProyInversion(String especifico, Long idProyInversion, Long idObjetivoDescartar);
	
	/**
	 * Metodo que permite obtener todos los BpProyInvEspecif correspondientes a un proyecto de inversion
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion
	 * @return una lista de BpProyInvEspecif con la informacion correspondiente
	 */
	public List<BpProyInvEspecif> obtenerTodosPorIdProyInversion(Long idProyInversion);

}
