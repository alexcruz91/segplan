package co.gov.sdp.spdd.data.irepositorio.ip;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.ip.PddTechoHacienda;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Techo Hacienda de la BD
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
public interface IPddTechoHaciendaRepo extends CrudRepository<PddTechoHacienda, Long> {

	/**
	 * Metodo que permite obtener Techo Hacienda Por PD
	 * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
	 * @return una lista de tipo PddTechoHacienda que contiene la informacion requerida
	 */
	@Query("SELECT th FROM PddTechoHacienda th WHERE th.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo ORDER BY th.codigoEntidad, th.vigencia")
	public List<PddTechoHacienda> obtenerTechoHaciendaPorPD(@Param("idPlanDesarrollo") Long idPlanDesarrollo);

	/**
	 * Metodo que permite validar Techo Hacienda Por Pdd Entidad Y Vigencia
	 * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
	 * @param codigoEntidad    String que representa el codigo de la entidad para filtrar la consulta
	 * @param vigencia         String que representa el año o vigencia por la cual se quiere filtrar
	 * @return un objeto de tipo PddTechoHacienda que contiene la validacion requerida
	 */
	@Query("SELECT th FROM PddTechoHacienda th WHERE th.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo AND th.codigoEntidad.codigoEntidad= :codigoEntidad AND th.vigencia= :vigencia")
	public PddTechoHacienda validarTechoHaciendaPorPddEntidadYVigencia(@Param("idPlanDesarrollo") Long idPlanDesarrollo,
			@Param("codigoEntidad") String codigoEntidad, @Param("vigencia") String vigencia);

	/**
	 * Metodo que permite validar si el techo Hacienda de un pdd tiene anualizaciones.
	 * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
	 * @return una lista de tipo PddTechoHacienda que contiene la informacion requerida
	 */
	@Query("SELECT th FROM PddTechoHacienda th WHERE th.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	public List<PddTechoHacienda> validarAsociacionesTechoHacienda(@Param("idPlanDesarrollo") Long idPlanDesarrollo);

}
