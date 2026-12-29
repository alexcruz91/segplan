package co.gov.sdp.spdd.data.irepositorio.pa;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaPOAIInconsistencia;

/**
 * Interface repo que esta relacionado al Pa POAI Inconsistencia que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Nicolas Zuluaga
 * @version 1.0 21/10/20
 */

@Transactional
@Repository
public interface IPaPOAIInconsistenciaRepo extends CrudRepository<PaPOAIInconsistencia, Long>, Serializable {

	
	/**
	 * Metodo que permite generar las inconsistencias POAI
	 * @param idProyInversion  Long que representa el identificador de un proyecto de inversion
	 * @param codigoEntidad    String que representa el codigo de la entidad para filtrar la consulta
	 * @param idPdd            Long que representa el identificador del plan de desarrollo por el cual se quiere hacer la busqueda
	 * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
	 * @param primeraEjecucion Int 1 si es primera ejecución dentro del flujo, 0 si es mas de una
	 * @throws SpddExceptions excepcion general de Segplan
	 * 
	 */
	@Procedure(name = "sp_spdd_inconsistencia_poai")
	void inconsistenciasPOAI(@Param("p_idproyinversion") Long idProyInversion, @Param("p_codigoentidad") String codigoEntidad,
			@Param("p_idpdd") Long idPdd,@Param("p_vigencia") Long vigencia, @Param("p_primera_ejecucion") int primeraEjecucion)
			throws SpddExceptions;
	
	/**
	 * Metodo que permite obtener todos los PaPOAIInconsistencia ordenados de forma descendente
	 * @return una lista de tipo PaPOAIInconsistencia que contiene la informacion requerida
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT ppi FROM PaPOAIInconsistencia ppi ORDER BY ppi.consecutivo DESC")
	public List<PaPOAIInconsistencia> obtenerTodosPaPOAIInconsistenciaOrdenados() throws SpddExceptions;

	/**
	 * Metodo que permite obtener todos los PaPOAIInconsistencia por idPOAIProyecto
	 * @param idPOAIProyecto Long que contiene el id PO AI Proyecto para filtrar la consulta
	 * @return una lista de tipo PaPOAIInconsistencia que contiene la informacion requerida
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT ppi FROM PaPOAIInconsistencia ppi WHERE ppi.idPOAIProyecto.idPOAIProyecto=:idPOAIProyecto")
	public List<PaPOAIInconsistencia> obtenerTodosPaPOAIInconsistenciaPorIdPOAIProyecto(
			@Param("idPOAIProyecto") Long idPOAIProyecto) throws SpddExceptions;
	
	
}
