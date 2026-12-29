package co.gov.sdp.spdd.data.irepositorio.bp;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.bp.BpProyInvViabilidad;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv Tipo de la BD
 * @author Bryan Munoz
 * @version 1.0 03/04/20
 */
@Transactional
@Repository
public interface IBpProyInvViabilidadRepo extends CrudRepository<BpProyInvViabilidad, Long> {
	
	/**
	 * Metodo que permite obtener la BpProyInvViabilidad por el identificador del proyecto de inversion
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion
	 * @return un objeto de tipo BpProyInvViabilidad
	 */
	@Query("SELECT bpv FROM BpProyInvViabilidad bpv WHERE bpv.idProyInversion.idProyInversion = :idProyInversion " +
			"and bpv.esCabeza is NULL " +
			"AND bpv.idViabilidad = (SELECT MAX(m.idViabilidad) FROM BpProyInvViabilidad m WHERE m.idProyInversion.idProyInversion = :idProyInversion AND m.esCabeza IS NULL) " +
			"ORDER BY bpv.idViabilidad")
	BpProyInvViabilidad obtenerPorIdProyInversion(@Param("idProyInversion") Long idProyInversion);
	
	/**
	 * Metodo que permite obtener la BpProyInvViabilidad por el identificador del proyecto de inversion realizada por una cabeza
	 * de sector
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion
	 * @return un objeto de tipo BpProyInvViabilidad
	 */
	@Query("SELECT bpv FROM BpProyInvViabilidad bpv where bpv.idProyInversion.idProyInversion = :idProyInversion and bpv.esCabeza = 1" +
			"AND bpv.idViabilidad = (SELECT MAX(m.idViabilidad) FROM BpProyInvViabilidad m where m.idProyInversion.idProyInversion = :idProyInversion and m.esCabeza = 1)")
	BpProyInvViabilidad obtenerPorIdProyInversionCabeza(@Param("idProyInversion") Long idProyInversion);
}
