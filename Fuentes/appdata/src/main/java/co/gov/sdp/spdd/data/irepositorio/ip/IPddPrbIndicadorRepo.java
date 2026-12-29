package co.gov.sdp.spdd.data.irepositorio.ip;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.PddPrbIndicador;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Prb Indicador de la BD
 * @author Juan David
 * @version 1.0 20/03/20
 */
@Repository
public interface IPddPrbIndicadorRepo extends CrudRepository<PddPrbIndicador, Long> {

	/**
	 * Metodo que permite consultar por problematica
	 * @param idProblematica Long que representa el identificador de la problematica
	 * @return una lista de PddPrbIndicador con la informacion correspondiente
	 */
	@Query("SELECT pi FROM PddPrbIndicador pi WHERE pi.idProblematica.idProblematica= :id")
	List<PddPrbIndicador> buscarPorProblematica(@Param("id") Long idProblematica);

	/**
	 * Metodo que permite consultar por problematica y por indicador
	 * @param idIndicador    Long que contiene el id del Indicador para filtrar la consulta
	 * @param idProblematica Long que representa el identificador de la problematica
	 * @return un objeto de tipo PddPrbIndicador con la informacion correspondiente
	 */
	@Query("SELECT pi FROM PddPrbIndicador pi WHERE pi.idProblematica.idProblematica= :idProblematica AND idIndicador.idIndicador= :indicador")
	PddPrbIndicador buscarPorIndicadorYProblematica(@Param("indicador") Long idIndicador,	@Param("idProblematica") Long idProblematica);

}
