package co.gov.sdp.spdd.data.irepositorio.afs;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.afs.Consecutivo;

/**
 * Interface de repo que esta relacionado a Consecutivo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Raul Londono Murillo
 * @version 1.0 27/11/19
 */
@Transactional
@Repository
public interface IConsecutivoRepo extends CrudRepository<Consecutivo, Long>, Serializable {

	/**
	 * Metodo que permite obtener los consecutivo para los PDL
	 * @param idPlan  Long que representa el identificador del plan de desarrollo del cual se quiere obtener los consecutivos
	 * @param entidad String que contiene la entidad para filtrar la consulta
	 * @param nombre  String que representa el nombre de quien requiere el consecutivo, en este caso PDL
	 * @return un objeto de tipo consecutivo con la informacion correspondiente
	 */
	@Query("SELECT c From Consecutivo c WHERE c.idPlanDesarrollo.idPlanDesarrollo= :idPlan AND c.codigoEntidad.codigoEntidad= :ent AND c.nombre= :nombre")
	public Consecutivo obtenerConsecutivo(@Param("idPlan") Long idPlan, @Param("ent") String entidad,
			@Param("nombre") String nombre);
	
	/**
	 * Metodo que permite obtener los consecutivo para los PDL
	 * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo del cual se quiere obtener los consecutivos
	 * @param nombre           String que representa el nombre de quien requiere el consecutivo, en este caso PDL
	 * @return un objeto de tipo consecutivo con la informacion correspondiente
	 */
	@Query("SELECT c From Consecutivo c WHERE c.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo AND LOWER(c.nombre)= LOWER(:nombre) AND c.codigoEntidad.codigoEntidad is null")
	public Consecutivo obtenerConsecutivoParaPDL(@Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("nombre") String nombre);
	
	/**
	 * Metodo que permite obtener los consecutivos para BP
	 * @param nombre String que representa el nombre del consecutivo
	 * @return un objeto de tipo consecutivo con la informacion correspondiente
	 */
	@Query("SELECT c from Consecutivo c where c.nombre = :nombre")
	public Consecutivo obtenerConsecutivoParaBp(@Param("nombre") String nombre);
}
