package co.gov.sdp.spdd.data.irepositorio.pa;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaAfsPOAI;
import co.gov.sdp.spdd.data.model.pa.PaAfsPOAIGlobal;

/**
 * Interface repo que esta relacionado al Pa Afs POAI Global que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Nicolas Zuluaga
 * @version 1.0 24/11/20
 */
@Transactional
@Repository
public interface IPaAfsPOAIGlobalRepo extends CrudRepository<PaAfsPOAIGlobal, Long> {

	/**
	 * Metodo que permite obtener PaAfsPOAIGlobal por idPaPOAI y codigoEntidad
	 * @param idPaPOAI      Long que sirve como identificador del registro en la tabla para realizar la consulta
	 * @param codigoEntidad String que representa el codigo de la entidad para filtrar la consulta
	 * @return un objeto de tipo PaAfsPOAIGlobal que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT papoaig FROM PaAfsPOAIGlobal papoaig WHERE papoaig.idPaPOAI.idPaPOAI =:idPaPOAI AND papoaig.codigoEntidad.codigoEntidad =:codigoEntidad")
	public PaAfsPOAIGlobal obtenerPaAfsPOAIGlobalPorIdPAPOAIYCodigoEntidad(@Param("idPaPOAI") Long idPaPOAI,
			@Param("codigoEntidad") String codigoEntidad) throws SpddExceptions;
	
	/**
	 * Metodo que permite obtener todos PaAfsPOAIGlobal
	 * @return una lista de tipo PaAfsPOAIGlobal que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT poaig FROM PaAfsPOAIGlobal poaig")
	public List<PaAfsPOAIGlobal> obtenerTodosPaAfsPOAIGlobal()throws SpddExceptions;
	
	/**
	 * Metodo que permite obtener un PaAfsPOAIGlobal por plan de desarrollo, vigencia y codigo entidad
	 * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
	 * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
	 * @param codigoEntidad    String que representa el codigo de la entidad para filtrar la consulta
	 * @return un objeto de tipo PaAfsPOAIGlobal que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT papoai FROM PaAfsPOAIGlobal papoai WHERE papoai.idPaPOAI.idPlanDesarrollo.idPlanDesarrollo =:idPlanDesarrollo AND papoai.idPaPOAI.vigencia =:vigencia AND papoai.codigoEntidad.codigoEntidad =:codigoEntidad")
	public PaAfsPOAIGlobal obtenerPaAfsPOAIGlobalPorIdPlanDesarrolloVigenciaYCodigoEntidad(
			@Param("idPlanDesarrollo") Long idPlanDesarrollo, @Param("vigencia") Long vigencia,
			@Param("codigoEntidad") String codigoEntidad) throws SpddExceptions;

	/**
	 * Metodo que permite obtener todos PaAfsCuotaGlobal por el idPaPOAI
	 * @param idPaPOAI Long que sirve como identificador del registro en la tabla para filtrar la consulta
	 * @return una lista de tipo PaAfsPOAIGlobal que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT papoaig FROM PaAfsPOAIGlobal papoaig WHERE papoaig.idPaPOAI.idPaPOAI =:idPaPOAI")
	public List<PaAfsPOAIGlobal> obtenerTodosPaAFSCuotaGlobalPorIdPAPOAI(Long idPaPOAI) throws SpddExceptions;

}
