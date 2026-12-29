package co.gov.sdp.spdd.data.irepositorio.bp;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.bp.BpProyInvEspecif;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv Especif de la BD
 * @author eleal@sumset.com
 * @version 1.0 28/05/20
 */
@Transactional
@Repository
public interface IBpProyInvEspecifRepo extends CrudRepository<BpProyInvEspecif, Long> {
	
	/**
	 * Metodo que permite obtener un BpProyInvEspecif por la unicidad del campo especifico y el idProyInversion
	 *
	 * @param especifico          String que representa la descripcion del objetivo especifico
	 * @param idProyInversion     Long que representa el identificador del proyecto de inversion
	 * @param idObjetivoDescartar Long que representa el identificador de objetivo a descartar
	 * @return Un objeto de tipo BpProyInvEspecif con la informacion correspondiente.
	 */
	@Query("SELECT pie FROM BpProyInvEspecif pie WHERE pie.idProyObjEspecif <> :idObjetivoDescartar AND LOWER(TRIM(pie.especifico)) = LOWER(TRIM(:especifico)) AND pie.idProyInversion.idProyInversion = :idProyecto")
	public BpProyInvEspecif obtenerPorEspecificoYIdProyInversion(
			@Param("especifico") String especifico, @Param("idProyecto") Long idProyInversion,
			@Param("idObjetivoDescartar") Long idObjetivoDescartar);
	
	/**
	 * Metodo que permite obtener todos los BpProyInvEspecif correspondientes a un proyecto de inversion
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion
	 * @return una lista de BpProyInvEspecif con la informacion correspondiente
	 */
	@Query("SELECT pie FROM BpProyInvEspecif pie WHERE pie.idProyInversion.idProyInversion = :idProyecto ORDER BY pie.idProyObjEspecif ASC")
	public List<BpProyInvEspecif> obtenerTodosPorIdProyInversion(@Param("idProyecto") Long idProyInversion);

}
