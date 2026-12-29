package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFileRespDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFileResp;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpProyInvFileResp que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 22/07/2020
 */
public interface IBpProyInvFileRespServiceRepo extends IOperacionesBasicasFacade<BpProyInvFileResp, Long>, Serializable {

	/**
	 * Metodo que permite obtener todos los BpProyInvFileResp de acuerdo a los filtros aplicados
	 * @param bpProyInvFileRespDTO objeto de tipot BpProyInvFileRespDTO que contiene la informacion para filtrar
	 * @param inicio Long que representa el inicio de la paginacion
	 * @param limite Integer que representa el final de la paginacion
	 * @return un objeto de tipo FiltroDTO con la informacion filtrada
	 */
	public FiltroDTO obtenerTodosFiltrado(BpProyInvFileRespDTO bpProyInvFileRespDTO, Long inicio, Integer limite);
	
	/**
	 * Metodo que permite obtener una lista de BpProyInvFileResp por medio del identificador del proyecto de inversion ascendentemente
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion
	 * @return una lista de BpProyInvFileResp
	 */
	public List<BpProyInvFileResp> obtenerTodosPorIdProyInversion( Long idProyInversion);

	/**
	 * Metodo que permite obtener el ProyInvFileResp asociado a un proyecto de inversion
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion
	 * @return un objeto de tipo BpProyInvFileResp con la informacion filtrada
	 */
	public BpProyInvFileResp obtenerProyInvFileRespPorIdroyInv(Long idProyInversion);
}
