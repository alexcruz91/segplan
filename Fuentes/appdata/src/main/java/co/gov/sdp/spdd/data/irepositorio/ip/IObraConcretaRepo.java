package co.gov.sdp.spdd.data.irepositorio.ip;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddObraConcreta;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Obra Concreta de la BD
 * @author Juan David
 * @version 1.0 11/03/20
 */
@Repository
public interface IObraConcretaRepo extends CrudRepository<PddObraConcreta, Long> {

	/**
	 * Metodo que permite validar Campos de la obra concreta por id Meta
	 * @param idMeta Long que representa el identificador de la meta de resultado
	 * @return una lista de PddObraConcreta con la informacion correspondiente
	 */
	@Query("SELECT c FROM PddObraConcreta c WHERE c.idMeta.idMeta= :id")
	List<PddObraConcreta> findIdMeta(@Param("id") Long idMeta);

	/**
	 * Metodo que permite validar Campos de la obra concreta por id Meta y obra concreta
	 * @param idMeta       Long que representa el identificador de la meta de resultado
	 * @param obraConcreta String que contiene la obra concreta para realizar la validacion
	 * @return un objeto de tipo PddObraConcreta con la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT oc FROM PddObraConcreta oc WHERE oc.idMeta.idMeta= :idMeta AND oc.obraConcreta= :obraConcreta")
	public PddObraConcreta validarIdMetaYObraConcreta(@Param("idMeta") Long idMeta,
			@Param("obraConcreta") String obraConcreta) throws SpddExceptions;

	/**
	 * Metodo que permite obtener Obra Por Id Pdd
	 * @param idPdd Long que contiene el id del plan de desarrollo para filtrar la consulta
	 * @return una lista que contiene las obras filtradas
	 */
	@Query(value = "SELECT obra.* FROM spdd_pdd pdd JOIN spdd_pdd_compromiso comp ON pdd.id_plan_desarrollo=comp.id_plan_desarrollo\r\n"
			+ "JOIN spdd_pdd_comp_esp compesp ON comp.id_compromiso=compesp.id_compromiso\r\n"
			+ "JOIN spdd_pdd_meta meta ON compesp.id_especifico=meta.id_especifico\r\n"
			+ "JOIN spdd_pdd_obra_concreta obra ON meta.id_meta=obra.id_meta \r\n"
			+ "WHERE pdd.id_plan_desarrollo = ?1", nativeQuery = true)
	public List<PddObraConcreta> obtenerObraPorIdPdd(Long idPdd);

}
