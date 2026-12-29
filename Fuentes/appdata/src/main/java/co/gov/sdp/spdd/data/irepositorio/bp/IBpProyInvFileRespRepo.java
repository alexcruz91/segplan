package co.gov.sdp.spdd.data.irepositorio.bp;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.bp.BpProyInvFileResp;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv File Resp de la BD
 * @author eleal@sumset.com
 * @version 1.0 22/07/20
 */
@Transactional
@Repository
public interface IBpProyInvFileRespRepo extends CrudRepository<BpProyInvFileResp, Long> {
	
	/**
	 * Metodo que permite obtener una lista de BpProyInvFileResp por medio del identificador del proyecto de inversion ascendentemente
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion
	 * @return una lista de BpProyInvFileResp
	 */
	@Query("SELECT bpfr FROM BpProyInvFileResp bpfr WHERE bpfr.idProyInversion.idProyInversion = :idProyInversion ORDER BY bpfr.consecutivo ASC")
	public List<BpProyInvFileResp> obtenerTodosPorIdProyInversion(@Param("idProyInversion") Long idProyInversion);

	/**
	 * Metodo que permite obtener el ProyInvFileResp asociado a un proyecto de inversion
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion
	 * @return un objeto de tipo BpProyInvFileResp con la informacion filtrada
	 */
	@Query("SELECT file FROM BpProyInvFileResp file WHERE file.idProyInversion.idProyInversion = :idProyInversion")
	public BpProyInvFileResp obtenerProyInvFileRespPorIdroyInv(Long idProyInversion);

}
