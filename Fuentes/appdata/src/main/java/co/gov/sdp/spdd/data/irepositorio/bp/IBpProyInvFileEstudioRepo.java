package co.gov.sdp.spdd.data.irepositorio.bp;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.bp.BpProyInvFileEstudio;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv File Estudio de la BD
 * @author eleal@sumset.com
 * @version 1.0 16/06/20
 */
@Transactional
@Repository
public interface IBpProyInvFileEstudioRepo extends CrudRepository<BpProyInvFileEstudio, Long> {
	
	/**
	 * Metodo que permite obtener todos los proyectos de  BpProyInvFileEstudio por medio de idProyInversion ordenado por consecutivo
	 * @param idProyInversion Long que represneta el identificador del nivel del atributo
	 * @return una lista de BpProyInvFileEstudio con la informacion correspondiente
	 */
	@Query("SELECT pf FROM BpProyInvFileEstudio pf where pf.idProyInversion.idProyInversion= :idProyInversion order by pf.consecutivo asc")
	public List<BpProyInvFileEstudio> obtenerTodosProyInvFileEstudioPorIdProyectoInversion(@Param("idProyInversion") Long idProyInversion);

	/**
	 * Metodo que permite obtener un BpProyInvFileResp por id estudio
	 * @param idEstudio     Long que representa el identificador estudio
	 * @return un objeto BpProyInvFileEstudio con la informacion filtrada
	 */
	@Query("SELECT pf FROM BpProyInvFileEstudio pf where pf.idEstudio = :idEstudio ")
	public BpProyInvFileEstudio obtenerBpProyInvFileEstudio(@Param("idEstudio")Long idEstudio);

}
