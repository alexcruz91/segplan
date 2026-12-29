package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFileEstudioDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFileEstudio;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpProyInvFileEstudio que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 09/07/2020
 */
public interface IBpProyInvFileEstudioServiceRepo extends IOperacionesBasicasFacade<BpProyInvFileEstudio, Long>, Serializable {
	
	/**
	 * Metodo que permite obtener todos los BPproyInvFileEstudio filtrados
	 * @param bpProyInvFileEstudio objeto DTO de tipo BpProyInvFileEstudioDTO que contiene la informacion para filtrar
	 * @param inicio               Long que representa la pagina de inicio para el paginado
	 * @param limite               Integer que representa el liminte de registros para el paginado
	 * @return un objeto de tipo FiltroDTO con la informacion filtrada
	 */
	FiltroDTO obtenerTodosFiltrado(BpProyInvFileEstudioDTO bpProyInvFileEstudio, Long inicio, Integer limite);

	/**
	 * Metodo que permite obtener todos los BpProyInvFileEstudio por id de proyecto de inversion
	 * @param idProyInversion id de proyecto de inversion
	 * @return una lista con todos los BpProyInvFileEstudio asociados a un proyecto de inversion
	 */
	List<BpProyInvFileEstudio> obtenerTodosPorIdProyInversion(Long idProyInversion);

	/**
	 * Metodo que permite obtener un BpProyInvFileResp por id estudio
	 * @param idEstudio     Long que representa el identificador estudio
	 * @return un objeto BpProyInvFileEstudio con la informacion filtrada
	 */
	BpProyInvFileEstudio obtenerBpProyInvFileEstudio(Long idEstudio);
}
