package co.gov.sdp.spdd.data.irepositorio.bp;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.bp.BpProyInvGrupo;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv Grupo de la BD
 * @author Nicolas Zuluaga
 * @version 1.0 25/08/20
 */
@Transactional
@Repository
public interface IBpProyInvGrupoRepo extends CrudRepository<BpProyInvGrupo, Long> {

	/**
	 * Metodo que permite obtener todos los proyecttos de inversion por el idProyInversion
	 * @param idProyInversion Long que representa el identificador del proyecto
	 * @return una lista de tipo BpProyInvGrupo con la informacion correspondiente
	 */
	@Query("SELECT pig FROM BpProyInvGrupo pig WHERE pig.idProyInversion.idProyInversion= :idProyInversion ")
	public List<BpProyInvGrupo> obtenerPorIdProyInversion(@Param("idProyInversion") Long idProyInversion);

}
