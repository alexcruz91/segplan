package co.gov.sdp.spdd.data.irepositorio.ip;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.PddProblematicaSubLocal;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Problematica Sub Local de la BD
 * @author Nicolas Zuluaga
 * @version 1.0 01/02/21
 */
@Transactional
@Repository
public interface IPddProblematicaSubLocalRepo extends CrudRepository<PddProblematicaSubLocal, Long>, Serializable {
	
	/**
	 * Metodo que permite consultar todos los registros de PddProblematicaSubLocal correspondientes a un identificador de una problematica
	 * @param idProblematica Long que representa el identificador de la problematica
	 * @return una lista de PddProblematicaSubLocal
	 */
	@Query("SELECT psl FROM PddProblematicaSubLocal psl WHERE psl.idProblematica.idProblematica = :idProblematica")
	public List<PddProblematicaSubLocal> obtenerTodosPorIdProblematica(@Param("idProblematica") Long idProblematica);
	
	/**
	 * Metodo que permite consultar el registro de PddProblematicaSubLocal correspondientes a un identificador de una problematica
	 * y el identificador del argumento de lista simple de sublocalizacion
	 * @param idProblematica Long que representa el identificador de la problematica
	 * @param idLsSublocalizacion Long que representa el identificador del argumetno de lista simple
	 * @return una lista de PddProblematicaSubLocal
	 */
	@Query("SELECT psl FROM PddProblematicaSubLocal psl WHERE psl.idProblematica.idProblematica = :idProblematica AND psl.idLsSublocalizacion.idArgumento = :idLsSublocalizacion")
	public PddProblematicaSubLocal obtenerPorIdProblematicaYidLsSublocalizacion(@Param("idProblematica") Long idProblematica, @Param("idLsSublocalizacion") Long idLsSublocalizacion);
}
