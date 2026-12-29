package co.gov.sdp.spdd.data.irepositorio.ip;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadPotAnualizaDTO;
import co.gov.sdp.spdd.data.model.ip.PddMpEntidadPotAnualiza;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Mp Entidad Pot Anualiza de la BD
 * @author eleal@sumset.com
 * @version 1.0 02/07/20
 */
@Transactional
@Repository
public interface IPddMpEntidadPotAnuzlizaRepo extends CrudRepository<PddMpEntidadPotAnualiza, Long> {

	/**
	 * Metodo que permite obtener Todos Por Id Mp Ent Pot
	 * @param idMpEntPot long que contiene el id para filtrar la consulta
	 * @return una lista de todos los pdd mp entidad filtrados
	 */
	@Query("SELECT mpe FROM PddMpEntidadPotAnualiza mpe WHERE mpe.idMpEntPot.idMpEntPot = :idMpEntPot order by mpe.vigencia asc")
	public List<PddMpEntidadPotAnualiza> obtenerTodosPorIdMpEntPot(@Param("idMpEntPot") Long idMpEntPot);

	/**
	 * Metodo que permite obtener Entidad Por Id Mp Ent Pot Y Vigencia
	 * @param idMpEntPot long que contiene el id para filtrar la eliminacion
	 * @param vigencia   String que representa el año o vigencia por la cual se quiere filtrar
	 * @return un objeto de tipo PddMpEntidadPotAnualiza que contiene la entidad filtrada
	 */
	@Query("SELECT mpe FROM PddMpEntidadPotAnualiza mpe WHERE mpe.idMpEntPot.idMpEntPot = :idMpEntPot and mpe.vigencia = :vigencia")
	public PddMpEntidadPotAnualiza obtenerEntidadPorIdMpEntPotYVigencia(Long idMpEntPot, String vigencia);

	/**
	 * Metodo que permite obtener Entidad Por Vigencia
	 * @param vigencia String que representa el año o vigencia por la cual se quiere filtrar
	 * @return un objeto de tipo PddMpEntidadPotAnualiza que contiene la entidad filtrada
	 */
	@Query("SELECT mpe FROM PddMpEntidadPotAnualiza mpe WHERE mpe.vigencia = :vigencia")
	public PddMpEntidadPotAnualiza obtenerEntidadPorVigencia(String vigencia);

	/**
	 * Metodo que permite validar si el mpEntidadPotAnualizar de un pdd tiene anualizaciones.
	 * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo
	 * @return una lista que contiene las validaciones filtradas
	 */
	@Query("SELECT mpe FROM PddMpEntidadPotAnualiza mpe WHERE mpe.idMpEntPot.idMpEntidad.idMetaProducto.idMetaResultado.idProyEstrategico.idPddNivel.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	public List<PddMpEntidadPotAnualiza> validarAsociacionesMpEntidadPotAnualizar(@Param("idPlanDesarrollo") Long idPlanDesarrollo);
	
	/**
	 * Metodo que permite validar si el mpEntidadPotAnualizar de un pdd tiene anualizaciones, segunda ruta
	 * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo
	 * @return una lista que contiene las validaciones filtradas
	 */
	@Query("SELECT mpe FROM PddMpEntidadPotAnualiza mpe WHERE mpe.idMpEntPot.idMpEntidad.idMetaProducto.idMetaResultado.idProbInd.idProblematica.idCompromiso.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	public List<PddMpEntidadPotAnualiza> validarAsociacionesMpEntidadPotAnualizarDos(@Param("idPlanDesarrollo") Long idPlanDesarrollo);
	
	/**
	 * Metodo que permite validar si el mpEntidadPotAnualizar de un pdd tiene anualizaciones, tres ruta
	 * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo
	 * @return una lista que contiene las validaciones filtradas
	 */
	@Query("SELECT mpe FROM PddMpEntidadPotAnualiza mpe WHERE mpe.idMpEntPot.idMpEntidad.idMetaProducto.idMetaResultado.idProbInd.idIndicador.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	public List<PddMpEntidadPotAnualiza> validarAsociacionesMpEntidadPotAnualizarTres(@Param("idPlanDesarrollo") Long idPlanDesarrollo);
	
	/**
	 * Metodo que permite validar si el mpEntidadPotAnualizar de un pdd tiene anualizaciones, cuarta ruta
	 * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo
	 * @return una lista que contiene las validaciones filtradas
	 */
	@Query("SELECT mpe FROM PddMpEntidadPotAnualiza mpe WHERE mpe.idMpEntPot.idMpEntidad.idMetaProducto.idMetaResultado.idIndicador.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	public List<PddMpEntidadPotAnualiza> validarAsociacionesMpEntidadPotAnualizarCuatro(@Param("idPlanDesarrollo") Long idPlanDesarrollo);
	
}
