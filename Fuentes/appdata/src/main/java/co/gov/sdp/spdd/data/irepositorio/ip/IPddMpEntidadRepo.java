package co.gov.sdp.spdd.data.irepositorio.ip;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.PddMetaResultado;
import co.gov.sdp.spdd.data.model.ip.PddMpEntidad;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Mp Entidad de la BD
 * @author Bryan Munoz
 * @version 1.0 06/05/20
 */
@Repository
public interface IPddMpEntidadRepo extends CrudRepository<PddMpEntidad, Long> {

	/**
	 * Metodo que permite obtener Todas Mp Entidad Por Meta Producto
	 * @param idMetaProducto Long que representa el id Meta Producto para filtrar la consulta
	 * @return lista que contiene todas las mp entidades filtradas
	 */
	@Query("SELECT me FROM PddMpEntidad me WHERE me.idMetaProducto.idMetaProducto= :idMetaProducto")
	List<PddMpEntidad> obtenerMpEntidadPorMetaProducto(@Param("idMetaProducto") Long idMetaProducto);

	/**
	 * Metodo que permite validar Mp Entidad Por Meta Producto Y Entidad
	 * @param codigoEntidad  String que representa el codigo de la entidad para filtrar la consulta
	 * @param idMetaProducto Long que representa el id Meta Producto para filtrar la consulta
	 * @return un objeto de tipo PddMpEntidad que contiene la validacion filtrada
	 */
	@Query("SELECT me FROM PddMpEntidad me WHERE me.codigoEntidad.codigoEntidad= :codigoEntidad AND me.idMetaProducto.idMetaProducto= :idMetaProducto")
	PddMpEntidad validarMpEntidadPorMetaProductoYEntidad(@Param("codigoEntidad") String codigoEntidad,
			@Param("idMetaProducto") Long idMetaProducto);

	/**
	 * Metodo que permite obtener Todos Pdd Mp Entidad Por Codigo Entidad
	 * @param codigoEntidad string que representa el codigo de la entidad para filtrar la consulta
	 * @return una lista que contiene todos los Pdd Mp Entidad filtrados
	 */
	@Query("SELECT me FROM PddMpEntidad me WHERE me.codigoEntidad.codigoEntidad= :codigoEntidad")
	List<PddMpEntidad> obtenerTodosPddMpEntidadPorCodigoEntidad(@Param("codigoEntidad") String codigoEntidad);

	/**
	 * Metodo que permite obtener Todos Mp Entidad Por Pdd
	 * @param idPlanDesarrollo Long que representa el ID del plan de desarrollo para filtrar la consulta
	 * @return una lista que contiene todos los mp entidad filtrados
	 */
	@Query("SELECT me FROM PddMpEntidad me WHERE me.idMetaProducto.idMetaResultado.idProbInd.idProblematica.idCompromiso.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	public List<PddMpEntidad> obtenerTodosMpEntidadPorPdd(@Param("idPlanDesarrollo") Long idPlanDesarrollo);
	
	/**
	 * Metodo que permite obtener todos los MpEntidad relacionados a la estructura del pdd por el indentificador del plan de desarrollo distrital
	 * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo distrital
	 * @return una lista de PddMpEntidad
	 */
//	@Query("SELECT me FROM PddMpEntidad me WHERE me.idMetaProducto.idMetaResultado.idProyEstrategico.idProblematica.idCompromiso.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
//	public List<PddMpEntidad> obtenerTodosDeEstructuradelPddPorIdPlanDesarrollo(@Param("idPlanDesarrollo") Long idPlanDesarrollo);
}
