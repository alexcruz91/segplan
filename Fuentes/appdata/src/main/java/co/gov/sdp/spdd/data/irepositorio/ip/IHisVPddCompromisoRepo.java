package co.gov.sdp.spdd.data.irepositorio.ip;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.HisVPddCompromiso;

/**
 * Interface de Compromiso repo que esta relacionado que llama la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en operaciones DML
 * @author Alexander Leal
 * @version 1.0 26/02/20
 */
@Transactional
@Repository
public interface IHisVPddCompromisoRepo extends CrudRepository<HisVPddCompromiso, Long>, Serializable {

	/**
	 * Metodo que se encarga de obtener todos los registros que hay en BD de la tabla spdd_his_v_pdd pero y se relaciona
	 * con spdd_his_v_pdd_compromiso teniendo en cuenta el parametro idHisVPdd
	 * @param idHisVPdd Long que representa el identificador del compromiso
	 * @return Una lista de HisVPddCompromiso con todos los registros correspondientes
	 */
	@Query(value = "SELECT compromiso.* FROM spdd_his_v_pdd pdd JOIN  spdd_his_v_pdd_compromiso compromiso ON pdd.id_his_plan_desarrollo=compromiso.id_his_plan_desarrollo WHERE pdd.id_his_plan_desarrollo=?1", nativeQuery = true)
	public List<HisVPddCompromiso> obtenerTodosHisVPddCompromisoPorIdHisVPdd(Long idHisVPdd);

}
