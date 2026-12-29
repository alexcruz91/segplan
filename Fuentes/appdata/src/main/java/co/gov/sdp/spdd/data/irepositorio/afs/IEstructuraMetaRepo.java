package co.gov.sdp.spdd.data.irepositorio.afs;

import java.io.Serializable;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.afs.EstructuraMeta;

/**
 * Interface de repo que esta relacionado a Estructura Meta que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Raul Londono Murillo
 * @version 1.0 27/11/19
 */
@Transactional
@Repository
public interface IEstructuraMetaRepo extends CrudRepository<EstructuraMeta, Long>, Serializable  {

	/**
	 * Metodo que permite validar unidad de medida
	 * @param unidadMedida Long que representa unidad de medida idLsUnidadMedida
	 * @param verbo        Long que representa el idLsVerbo
	 * @return un objeto de tipo EstructuraMeta con la informacion correspondiente
	 */
	@Query("SELECT em FROM EstructuraMeta em WHERE em.idLsUnidadMedida.idArgumento= :unidadMedida AND em.idLsVerbo.idArgumento= :verbo")
	public EstructuraMeta validarUnidadMedidaYVerbo(@Param("unidadMedida")Long unidadMedida, @Param("verbo") Long verbo);

}
