package co.gov.sdp.spdd.data.irepositorio.pa;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaPOAIProyecto;

/**
 * Interface repo que esta relacionado al Pa POAI Proyecto que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Nicolas Zuluaga
 * @version 1.0 25/11/20
 */

@Transactional
@Repository
public interface IPaPOAIProyectoRepo extends CrudRepository<PaPOAIProyecto, Long>, Serializable {

	/**
	 * Metodo que permite obtener la consulta que obtiene todos PaPOAIProyecto por idProyInversion
	 * @param idProyInversion Long que representa el identificador de un proyecto de inversion
	 * @return una lista de tipo PaPOAIProyecto que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT ppp FROM PaPOAIProyecto ppp WHERE ppp.idProyInversion.idProyInversion =:idProyInversion")
	public List<PaPOAIProyecto> obtenerTodosPaPOAIProyectoPorIdProyInversion(
			@Param("idProyInversion") Long idProyInversion) throws SpddExceptions;

	/**
	 * Metodo que permite obtener la consulta que obtiene todos PaPOAIProyecto por idProyInversion y vigencia
	 * @param idProyInversion Long que representa el identificador de un proyecto de inversion
	 * @param vigencia        Long que representa el año o vigencia por la cual se quiere filtrar
	 * @return una lista de tipo PaPOAIProyecto que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT ppp FROM PaPOAIProyecto ppp WHERE ppp.idProyInversion.idProyInversion =:idProyInversion AND ppp.vigencia =:vigencia")
	public List<PaPOAIProyecto> obtenerTodosPaPOAIProyectoPorIdProyInversionYVigencia(
			@Param("idProyInversion") Long idProyInversion, @Param("vigencia") Long vigencia) throws SpddExceptions;
}
