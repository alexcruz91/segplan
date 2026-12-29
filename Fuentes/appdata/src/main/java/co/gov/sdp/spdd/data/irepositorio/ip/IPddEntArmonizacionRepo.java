package co.gov.sdp.spdd.data.irepositorio.ip;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddEntArmonizacion;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Ent Armomizacion de la BD
 * @author Nicolas Zuluaga
 * @version 1.0 27/10/20
 */
@Repository
public interface IPddEntArmonizacionRepo extends CrudRepository<PddEntArmonizacion, Long> {
	/**
	 * Metodo que permite consultar para una entidad el registro de la tabla SPDD_PDD_ENT_ARMONIZACION que tenga el ESTADO en 1
	 * @param codigoEntidad    String que representa a la entidad para filtrar la consulta
	 * @param idPlanDesarrollo Long que representa el ID del plan de desarrollo para filtrar la consulta
	 * @param estado           Short que cotiene el estado para filtrar la consulta
	 * @return un objeto de tipo PddEntArmonizacion que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT item FROM PddEntArmonizacion item WHERE item.codigoEntidad.codigoEntidad = :codigoEntidad AND item.estado = :estado AND item.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo")
	public PddEntArmonizacion obtenerPddEntArmonizacionConEstadoAbiertoPorCodigoEntidad(
			@Param("codigoEntidad") String codigoEntidad, @Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("estado") Short estado) throws SpddExceptions;

	/**
	 * Metodo que permite obtener Todos Por Estado
	 * @param estado Short que cotiene el estado para filtrar la consulta
	 * @return un lista que contiene todos los pdd amornizacion filtrados
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT item FROM PddEntArmonizacion item WHERE item.estado = :estado")
	public List<PddEntArmonizacion> obtenerTodosPorEstado(@Param("estado") Short estado) throws SpddExceptions;

	/**
	 * Metodo que permite obtener todas los registros de PddEntArmonizacion filtrados por entidad y plan de desarrollo
	 * @param codigoEntidad    String que representa el codigo de la Entidad para realizar la consulta
	 * @param idPlanDesarrollo Long que contiene le id del plan de desarrollo para filtrar la consulta
	 * @return un objeto de tipo PddEntArmonizacion que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT item FROM PddEntArmonizacion item WHERE item.codigoEntidad.codigoEntidad = :codigoEntidad AND item.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo")
	public PddEntArmonizacion obtenerPorCodigoEntidadYIdPlanDesarrollo(
			@Param("codigoEntidad") String codigoEntidad, @Param("idPlanDesarrollo") Long idPlanDesarrollo) throws SpddExceptions;
	
	/**
	 * Metodo que permite obtener todas los registros de PddEntArmonizacion filtrados por plan de desarrollo
	 * @param idPlanDesarrollo Long que representa el plan de desarrollo por el cual se quiere filtrar
	 * @return una lista de PddEntArmonizacion que contiene la informacion filtrada
	 */
	@Query("SELECT item FROM PddEntArmonizacion item WHERE item.idPlanDesarrollo.idPlanDesarrollo = :idPlanDesarrollo")
	public List<PddEntArmonizacion> obtenerTodosPorIdPlanDesarrollo(@Param("idPlanDesarrollo") Long idPlanDesarrollo);
}
