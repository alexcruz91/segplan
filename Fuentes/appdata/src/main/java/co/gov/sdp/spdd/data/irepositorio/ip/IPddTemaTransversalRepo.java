package co.gov.sdp.spdd.data.irepositorio.ip;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.PddTemaTransversal;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Tema Transversal de la BD
 * @author eleal@sumset.com
 * @version 1.0 16/07/20
 */
@Repository
public interface IPddTemaTransversalRepo extends CrudRepository<PddTemaTransversal, Long>{

	/**
	 * Metodo que permite obtener Por Descripcion Y Id del Plan de Desarrollo
	 * @param descripcion      String que contiene la decripcion para filtrar la consulta
	 * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo  para filtrar la consulta
	 * @return un objeto de tipo PddTemaTransversal que contiene el pdd filtrado
	 */
	@Query("SELECT tt FROM PddTemaTransversal tt WHERE tt.descripcion = :descripcion and tt.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo")
	public PddTemaTransversal obtenerPorDescripcionYIdPlanDesarrollo(@Param("descripcion") String descripcion, @Param("idPlanDesarrollo") Long idPlanDesarrollo);


//	@Query(value ="Select DISTINCT tema.* FROM spdd_pdd_Tema_transversal tema inner join spdd_pdd_subtema_transversal subtema \r\n" +
//			"on tema.id_tema=subtema.id_tema JOIN spdd_pdd_subtema_entidad subEntidad on \r\n" +
//			"subEntidad.id_subtema=subtema.id_subtema where subEntidad.codigo_entidad = :codigoEntidad",nativeQuery = true)

	/**
	 * Metodo que permite obtener todos los temas transversales de una entidad
	 * @param codigoEntidad String identificador de la entidad de la cual se quieren consultar sus temas transversales
	 * @param idPdd         long que contiene el id del plan de desarrollo para filtrar la consulta
	 * @return una lista de PddTemaTransversal que pertenecen a la entidad
	 */
	@Query("SELECT DISTINCT tema FROM PddSubtemaEntidad subEntidad JOIN subEntidad.idSubtema subtema " +
			"JOIN subtema.idTema tema WHERE  subEntidad.codigoEntidad.codigoEntidad = :codigoEntidad " +
			"AND tema.idPlanDesarrollo.idPlanDesarrollo = :idPdd")
	List<PddTemaTransversal> obtenerTemasPorCodigoEntidadYPDD(
			@Param("codigoEntidad") String codigoEntidad, @Param("idPdd") Long idPdd);

	/**
	 * Metodo que permite obtener Temas Por Id Pdd
	 * @param idPlanDesarrollo Long que contiene el id del pdd para filtrar la informacion
	 * @return una lista de tipo PddTemaTransversal que contiene la informacion filtrada
	 */
	@Query("SELECT tt FROM PddTemaTransversal tt WHERE tt.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo")
	List<PddTemaTransversal> obtenerTemasPorIdPdd(@Param("idPlanDesarrollo") Long idPlanDesarrollo);

}
