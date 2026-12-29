package co.gov.sdp.spdd.data.irepositorio.ip;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.PddProblematiLzUpzUpr;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Problemati Lz Upz Upr de la BD
 * @author Nicolas Zuluaga
 * @version 1.0 01/02/21
 */
@Transactional
@Repository
public interface IPddProblematiLzUpzUprRepo extends CrudRepository<PddProblematiLzUpzUpr, Long>, Serializable {
	
	/**
	 * Metodo que permite obtener todas las PddProblematiLzUpzUpr por el identificador de la problematica
	 * @param idProblematica Long que representa el identificador de la problematica
	 * @return una lista de PddProblematiLzUpzUpr
	 */
	@Query("SELECT puu FROM PddProblematiLzUpzUpr puu WHERE puu.idProblematicaSubLocal.idProblematica.idProblematica = :idProblematica")
	public List<PddProblematiLzUpzUpr> obtenerTodosPorIdProblematica(@Param("idProblematica") Long idProblematica);
	
	/**
	 * Metodo que permite obtener el registro de PddProblematiLzUpzUpr por el identificador de la llave de unicidad
	 * @param idProblematicaSubLocal Long que representa el identificador de la problematica Sublocal para filtrar la consulta
	 * @param idLsUprUpz             Long que contiene el id ls Upr Upz para filtrar la consulta
	 * @return un objeto de tipo PddProblematiLzUpzUpr que contie la informacion filtrada
	 */
	@Query("SELECT puu FROM PddProblematiLzUpzUpr puu WHERE puu.idProblematicaSubLocal.idProblematicaSubLocal = :idProblematicaSubLocal AND puu.idLsUprUpz.idArgumento = :idLsUprUpz")
	public PddProblematiLzUpzUpr obtenerPorIdProblematicaSublocalYIdLsUprUpz(@Param("idProblematicaSubLocal") Long idProblematicaSubLocal, @Param("idLsUprUpz") Long idLsUprUpz);
	
	/**
	 * Metodo que permite obtener el registro de PddProblematiLzUpzUpr por el identificador de su foranea
	 * @param idProblematicaSubLocal Long que representa el identificador de la problematica Sublocal para filtrar la consulta
	 * @return un lista de tipo PddProblematiLzUpzUpr que contiene la informacion filtrada
	 */
	@Query("SELECT puu FROM PddProblematiLzUpzUpr puu WHERE puu.idProblematicaSubLocal.idProblematicaSubLocal = :idProblematicaSubLocal")
	public List<PddProblematiLzUpzUpr> obtenerTodosPorIdProblematicaSublocal(@Param("idProblematicaSubLocal") Long idProblematicaSubLocal);

}
