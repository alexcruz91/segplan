package co.gov.sdp.spdd.data.irepositorio.bp;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.bp.BpIniciativaCondicion;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp iniciativa Condicion de la BD
 * @author Bryan Munoz
 * @version 1.0 14/25/20
 */
public interface IBpIniciativaCondicionRepo extends CrudRepository<BpIniciativaCondicion, Long> {

	/**
	 * Metodo que permite obtener una BpIniciativaCondicion por medio de su llave de unicidad
	 * @param idIniciativa Long que rerepsenta el identificador de la iniciativa
	 * @return una lista de tipo BpIniciativaCondicion
	 */
	@Query("SELECT ic FROM BpIniciativaCondicion ic WHERE ic.idIniciativa.idIniciativa= :idIniciativa")
	List<BpIniciativaCondicion> obtenerCondicionPorIniciativa(@Param("idIniciativa") Long idIniciativa);
	
	/**
	 * Metodo que permite obtener una BpIniciativaCondicion por medio de su llave de unicidad
	 * @param idLsCondicion Long que representa el identificador del argumetno de lista simple de condicion
	 * @param idIniciativa  Long que rerepsenta el identificador de la iniciativa
	 * @return un objeto de tipo BpIniciativaCondicion
	 */
	@Query("SELECT ic FROM BpIniciativaCondicion ic WHERE ic.idLsCondicion.idArgumento = :idLsCondicion AND ic.idIniciativa.idIniciativa= :idIniciativa")
	public BpIniciativaCondicion obtenerPorIdLsCondicionYIdIniciativa(@Param("idLsCondicion") Long idLsCondicion, @Param("idIniciativa") Long idIniciativa);
}
