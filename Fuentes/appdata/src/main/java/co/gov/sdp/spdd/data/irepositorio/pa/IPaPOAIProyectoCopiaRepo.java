package co.gov.sdp.spdd.data.irepositorio.pa;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaPOAIProyectoCopia;

/**
 * Interface repo que esta relacionado al Pa POAI Proyecto Copia que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Nicolas Zuluaga
 * @version 1.0 25/11/20
 */

@Transactional
@Repository
public interface IPaPOAIProyectoCopiaRepo extends CrudRepository<PaPOAIProyectoCopia, Long>, Serializable {

	/**
	 * Metodo que permite obtener todos los PaPOAIProyectoCopia por idPOAIProyecto
	 * @param idPOAIProyecto Long que contiene el id PO AI Proyecto para filtrar la consulta
	 * @return una lista de tipo PaPOAIProyectoCopia que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pppc FROM PaPOAIProyectoCopia pppc WHERE pppc.idPOAIProyecto.idPOAIProyecto = :idPOAIProyecto")
	public List<PaPOAIProyectoCopia> obtenerTodosPaPOAIProyectoCopiaPorIdPOAIProyecto(
			@Param("idPOAIProyecto") Long idPOAIProyecto) throws SpddExceptions;

}
