package co.gov.sdp.spdd.data.irepositorio.ip;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddAjusteConcejo;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Ajuste Consejo de la BD
 * @author eleal@sumset.com
 * @version 1.0 06/07/20
 */
@Repository
public interface IPddAjusteConcejoRepo extends CrudRepository<PddAjusteConcejo, Long> {

	/**
	 * Metodo que permite obtener Todos Pdd Ajuste Concejo Por Id Pdd
	 * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
	 * @return una lista que contiene todos los ajustes de pdd filtrados
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT ac FROM PddAjusteConcejo ac WHERE ac.idPlanDesarrollo.idPlanDesarrollo= :idPlanDesarrollo")
	public List<PddAjusteConcejo> obtenerTodosPddAjusteConcejoPorIdPdd(@Param("idPlanDesarrollo") Long idPlanDesarrollo) throws SpddExceptions;

}
