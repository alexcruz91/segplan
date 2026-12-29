package co.gov.sdp.spdd.data.irepositorio.bp;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.bp.BpIniciativaEtario;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp iniciativa Etario de la BD
 * @author Bryan Munoz
 * @version 1.0 14/25/20
 */
public interface IBpIniciativaEtarioRepo extends CrudRepository<BpIniciativaEtario, Long> {

/**
	 * Metodo que permite obtenre una BpIniciativaEtario por medio de su llave de unicidad usando como parametro idIniciativa
	 * @param idIniciativa Long que representa el identificador de la iniciativa
	 * @return una lista de tipo BpIniciativaEtario
	 */
	@Query("SELECT e FROM BpIniciativaEtario e WHERE e.idIniciativa.idIniciativa= :idIniciativa")
	public List<BpIniciativaEtario> obtenerGrupoEtarioPorIniciativa(@Param("idIniciativa") Long idIniciativa);
	
	/**
	 * Metodo que permite obtenre una BpIniciativaEtario por medio de su llave de unicidad
	 * @param idLsEtario   Long que representa el identificador del argumento de lista simple de grupo etario
	 * @param idIniciativa Long que representa el identificador de la iniciativa
	 * @return un objeto de tipo BpIniciativaEtario
	 */
	@Query("SELECT e FROM BpIniciativaEtario e WHERE e.idLsEtario.idArgumento = :idLsEtario AND e.idIniciativa.idIniciativa= :idIniciativa")
	public BpIniciativaEtario obtenerPorIdLsEtarioYIdIniciativa(@Param("idLsEtario") Long idLsEtario, @Param("idIniciativa") Long idIniciativa);
}
