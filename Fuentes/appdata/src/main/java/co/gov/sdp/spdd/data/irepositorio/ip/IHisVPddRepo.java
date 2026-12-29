package co.gov.sdp.spdd.data.irepositorio.ip;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.HisVPdd;

/**
 * Interface repo que esta relacionado que llama la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en operaciones DML
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Repository
public interface IHisVPddRepo extends CrudRepository<HisVPdd, Long> {

	/**
	 * Metodo que permite guadar la versión en las tablas historicas
	 * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para realizar el guardado
	 * @param version          String que contiene la version para realizar el guardado
	 */
	@Procedure(name = "sp_spdd_his_v_pddcompleto")
	void guardarHistorico(@Param("p_idplandesarrollo") Long idPlanDesarrollo, @Param("p_version") String version);

	/**
	 * Metodo que permite restaurar una versión en las tablas originales
	 * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para realizar el guardado
	 * @param version          String que contiene la version para realizar el guardado
	 */
	@Procedure(name = "sp_spdd_his_reverse_pdd")
	void copiaAPlanDeAccion(@Param("p_idplandesarrollo") Long idPlanDesarrollo, @Param("p_version") String version);

	/**
	 * Metodo que permite obtener todas las versiones asociadas a un PDD
	 * @param idPlanDesarrollo identificador del plan de desarrollo
	 * @return List de HisVPdd con la lista requerida
	 */
	@Query("SELECT hpdd FROM HisVPdd hpdd WHERE hpdd.idPlanDesarrollo = :idPlanDesarrollo")
	public List<HisVPdd> obtenerVersionesAsociadasAPDDPorIdPDD(@Param("idPlanDesarrollo") Long idPlanDesarrollo);

	/**
	 * Metodo que permite obtener un hisPdd por id y version
	 * @param id      Long que contiene el id del plan de desarrollo para realizar el guardado
	 * @param version String que contiene la version para realizar el guardado
	 * @return objeto de tipo HisVPdd que contiene los his pdd filtrados
	 */
	@Query("SELECT hpdd FROM HisVPdd hpdd WHERE hpdd.idPlanDesarrollo = :id AND hpdd.version = :version")
	public HisVPdd consultarHisPddPorIdYversion(@Param("id") Long id, @Param("version") String version);

}