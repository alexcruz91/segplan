package co.gov.sdp.spdd.data.irepositorio.ip;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.HisVPddNivel;

/**
 * Interface de Nivel repo que esta relacionado que llama la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en operaciones DML
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Transactional
@Repository
public interface IHisVPddNivelRepo extends CrudRepository<HisVPddNivel, Long> , Serializable{

	/**
	 * Metodo que permite obtener His V Pdd Nivel Por Id Plan Desarrollo
	 * @param idHisPlanDesarrollo Long que contiene el id para filtrar la consulta
	 * @return una lista de los his V del plan de desarrollo Nivel filtrados
	 */
	@Query("SELECT p FROM HisVPddNivel p WHERE p.idHisPlanDesarrollo.idHisPlanDesarrollo = :idHisPlan ORDER BY p.codNivel ASC")
	public List<HisVPddNivel>  obtenerHisVPddNivelPorIdPlanDesarrollo(@Param("idHisPlan") Long idHisPlanDesarrollo);
	
}
