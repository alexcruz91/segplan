package co.gov.sdp.spdd.data.irepositorio.ip;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.PddMpEntidadAnualizar;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Mp Entidad Anualizar de la BD
 * @author eleal@sumset.com
 * @version 1.0 24/06/20
 */
@Transactional
@Repository
public interface IPddMpEntidadAnualizarRepo extends CrudRepository<PddMpEntidadAnualizar, Long>, Serializable {

	/**
	 * Metodo que permite obtener Todos Por Id Mp Entidad
	 * @param idMpEntidad Long que contiene el id para filtrar la consulta
	 * @return una lista que contiene todos los elementos filtrados
	 */
	@Query("SELECT mpe FROM PddMpEntidadAnualizar mpe WHERE mpe.idMpEntidad.idMpEntidad = :mpEntidad ORDER BY mpe.vigencia ASC")
	public List<PddMpEntidadAnualizar> obtenerTodosPorIdMpEntidad(@Param("mpEntidad") Long idMpEntidad);
	
	/**
	 * Metodo de consulta que permite obtener todas las anualizaciones de las entidades asociadas a un meta producto
	 * directamente por el identificador del meta producto
	 * @param idMetaProducto  Long que representa el identificador de la meta producto
	 * @return una lista de Meta producto
	 */
	@Query("SELECT mpe FROM PddMpEntidadAnualizar mpe WHERE mpe.idMpEntidad.idMetaProducto.idMetaProducto = :idMetaProducto ORDER BY mpe.vigencia ASC")
	public List<PddMpEntidadAnualizar> obtenerTodosPorIdMetaProducto(@Param("idMetaProducto") Long idMetaProducto);

	/**
	 * Metodo que permite obtener Entidad Por Id Y Vigencia
	 * @param idMpEntidad Long que contiene el id para filtrar la consulta
	 * @param vigencia    String que representa el año o vigencia por la cual se quiere filtrar
	 * @return un objeto de tipo PddMpEntidadAnualizar que cotiene las entidades filtradas
	 */
	@Query("SELECT mpe FROM PddMpEntidadAnualizar mpe WHERE mpe.idMpEntidad.idMpEntidad = :mpEntidad and mpe.vigencia = :vigencia")
	public PddMpEntidadAnualizar obtenerEntidadPorIdYVigencia(@Param("mpEntidad") Long idMpEntidad,
			@Param("vigencia") String vigencia);

	/**
	 * Metodo que permite obtener Total Anualizacion
	 * @param idMpEntidad Long que contiene el id para filtrar la consulta
	 * @return BigDecimal que contiene el total de anualizacion filtrado
	 */
	@Query("SELECT sum(mpe.valor) FROM PddMpEntidadAnualizar mpe WHERE mpe.idMpEntidad.idMpEntidad= :idMpEntidad")
	public BigDecimal obtenerTotalAnualizacion(@Param("idMpEntidad") Long idMpEntidad);

	/**
	 * Metodo que permite validar si el mpEntidadAnualizar de un pdd tiene anualizaciones.
	 * @param idPlanDesarrollo long que cotiene el id del plan de desarrollo para filtrar la validacion
	 * @return un listado con las validaciones de las asoaciaciones filtradas
	 */
	@Query("SELECT mpe FROM PddMpEntidadAnualizar mpe WHERE mpe.idMpEntidad.idMetaProducto.idMetaResultado.idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	public List<PddMpEntidadAnualizar> validarAsociacionesMpEntidadAnualizar(@Param("idPlanDesarrollo") Long idPlanDesarrollo);
	
	/**
	 * Metodo que permite validar si el mpEntidadAnualizar de un pdd tiene anualizaciones, segunda ruta
	 * @param idPlanDesarrollo long que cotiene el id del plan de desarrollo para filtrar la validacion
	 * @return un listado con las validaciones de las asoaciaciones filtradas
	 */
	@Query("SELECT mpe FROM PddMpEntidadAnualizar mpe WHERE mpe.idMpEntidad.idMetaProducto.idMetaResultado.idProbInd.idProblematica.idCompromiso.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	public List<PddMpEntidadAnualizar> validarAsociacionesMpEntidadAnualizarDos(@Param("idPlanDesarrollo") Long idPlanDesarrollo);
	
	/**
	 * Metodo que permite validar si el mpEntidadAnualizar de un pdd tiene anualizaciones, tercera ruta
	 * @param idPlanDesarrollo long que cotiene el id del plan de desarrollo para filtrar la validacion
	 * @return un listado con las validaciones de las asoaciaciones filtradas
	 */
	@Query("SELECT mpe FROM PddMpEntidadAnualizar mpe WHERE mpe.idMpEntidad.idMetaProducto.idMetaResultado.idProbInd.idIndicador.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	public List<PddMpEntidadAnualizar> validarAsociacionesMpEntidadAnualizarTres(@Param("idPlanDesarrollo") Long idPlanDesarrollo);
	
	/**
	 * Metodo que permite validar si el mpEntidadAnualizar de un pdd tiene anualizaciones, cuarta ruta
	 * @param idPlanDesarrollo long que cotiene el id del plan de desarrollo para filtrar la validacion
	 * @return un listado con las validaciones de las asoaciaciones filtradas
	 */
	@Query("SELECT mpe FROM PddMpEntidadAnualizar mpe WHERE mpe.idMpEntidad.idMetaProducto.idMetaResultado.idIndicador.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	public List<PddMpEntidadAnualizar> validarAsociacionesMpEntidadAnualizarCuatro(@Param("idPlanDesarrollo") Long idPlanDesarrollo);
	
	/**
	 * Metodo que permite obtener la totalización de la magnitud por vigencia
	 * @param idMetaProducto Long que representa el identificador del metaProducto
	 * @param vigencia       String que representa la vigencia a solicitar
	 * @return un BigDecimal con el total de magnitud por la vigencia
	 */
	@Query("SELECT SUM (mpea.magnitud) FROM PddMpEntidadAnualizar mpea WHERE mpea.idMpEntidad.idMetaProducto.idMetaProducto=:idMetaProducto AND mpea.vigencia=:vigencia")
	public BigDecimal totalizarMagnitudPorIdMpyVigencia(@Param("idMetaProducto") Long idMetaProducto, @Param("vigencia") String vigencia);

	/**
	 * Metodo que permite obtener la totalización del valor por vigencia
	 * @param idMetaProducto Long que representa el identificador del metaProducto
	 * @param vigencia       String que representa la vigencia a solicitar
	 * @return un BigDecimal con el total del valor por la vigencia
	 */
	@Query("SELECT SUM (mpea.valor) FROM PddMpEntidadAnualizar mpea WHERE mpea.idMpEntidad.idMetaProducto.idMetaProducto=:idMetaProducto AND mpea.vigencia=:vigencia")
	public BigDecimal totalizarValorPorIdMpyVigencia(@Param("idMetaProducto") Long idMetaProducto, @Param("vigencia") String vigencia);

	
}
