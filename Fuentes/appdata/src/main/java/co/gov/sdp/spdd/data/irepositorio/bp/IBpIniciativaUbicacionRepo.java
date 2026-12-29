package co.gov.sdp.spdd.data.irepositorio.bp;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.bp.BpIniciativaUbicacion;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp iniciativa Ubicacion de la BD
 * @author Bryan Munoz
 * @version 1.0 14/25/20
 */
public interface IBpIniciativaUbicacionRepo extends CrudRepository<BpIniciativaUbicacion, Long> {

	/**
	 * Metodo que permite obtener una BpIniciativaUbicacion por medio de su llave de unicidad usa el parametro idIniciativa
	 * @param idIniciativa Long que represneta el identificador de la iniciativa
	 * @return un objeto de tipo BpIniciativaUbicacion
	 */
	@Query("SELECT u FROM BpIniciativaUbicacion u WHERE u.idIniciativa.idIniciativa= :idIniciativa")
	List<BpIniciativaUbicacion> obtenerUbicacionesPorIniciativas(@Param("idIniciativa") Long idIniciativa);
	
	/**
	 * Metodo que permite obtener una BpIniciativaUbicacion por medio de su llave de unicidad
	 * @param idTerritorializacion Long que representa el identificador de la territorializacion
	 * @param idIniciativa         Long que represneta el identificador de la iniciativa
	 * @return un objeto de tipo BpIniciativaUbicacion
	 */
	@Query("SELECT u FROM BpIniciativaUbicacion u WHERE u.idTerritorializacion.idTerritorializacion = :idTerritorializacion AND u.idIniciativa.idIniciativa= :idIniciativa")
	public BpIniciativaUbicacion obtenerPorIdTerritorializacionYIdIniciativa(@Param("idTerritorializacion") Long idTerritorializacion, @Param("idIniciativa") Long idIniciativa);
}
