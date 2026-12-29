package co.gov.sdp.spdd.data.irepositorio.ip;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.PddPoliticaPublica;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Politica Publica de la BD
 * @author eleal@sumset.com
 * @version 1.0 10/06/20
 */
@Transactional
@Repository
public interface IPddPoliticaPublicaRepo extends PagingAndSortingRepository<PddPoliticaPublica, Long>, Serializable {
	
	/**
	 * Metodo que permite consultar las politicas publicas que no estan relacionadas con el proyecto de inversion
	 * @param idProyInversion Long que representa el proyecto de inversion que esta relacionado con las politicas publicas
	 * @return una lista de PddPoliticaPublica con la informacion correspondiente
	 */
	@Query("SELECT pp FROM PddPoliticaPublica pp WHERE pp.idPolPub NOT IN (SELECT pipp.idPolPub.idPolPub FROM BpProyInvPolitica pipp WHERE pipp.idProyInversion.idProyInversion = :idProyectoInversion) ORDER BY pp.politica ASC")
	public List<PddPoliticaPublica> obtenerTodosSinRelacionConProyectoInversion(@Param("idProyectoInversion") Long idProyInversion);
	
	/**
	 * Metodo que permite consultar todas las politicas publicas ordenadas por el campo Politca ascendentemente
	 * @return una lista de PddPoliticaPublica con la informacion correspondiente
	 */
	@Query("SELECT pp FROM PddPoliticaPublica pp ORDER BY pp.politica ASC")
	public List<PddPoliticaPublica> obtenerTodosOrdenadosPorNombrePolitica();

	/**
	 * Metodo que permite consultar las politicas publicas por id plan de desarrollo
	 * @param idPLanDesarrollo Long que contiene le id del plan de desarrollo para filtrar la consulta
	 * @return una lista de PddPoliticaPublica con la informacion correspondiente
	 */
	@Query("SELECT DISTINCT politica FROM BpProyInvPolitica bp JOIN bp.idPolPub politica WHERE bp.idProyInversion.idPlanDesarrollo.idPlanDesarrollo = :idPLanDesarrollo ORDER BY politica.politica ASC")
	public List<PddPoliticaPublica> findPddPoliticaPublicaPorIdPlanDesarrollo(@Param("idPLanDesarrollo") Long idPLanDesarrollo);
	
}
