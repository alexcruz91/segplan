package co.gov.sdp.spdd.data.irepositorio.ip;

import java.util.List;
import java.io.Serializable;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddObraConcreta;
import co.gov.sdp.spdd.data.model.ip.PddProblematica;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Problematica de la BD
 * @author Juan David
 * @version 1.0 19/03/20
 */
@Transactional
@Repository
public interface IPddProblematicaRepo extends CrudRepository<PddProblematica, Long>, Serializable {

	/**
	 * Metodo para validar si la llave de negocio existe.
	 * @param idCompromiso Long que representa el identificador del pddCompromiso por el cual se quiere buscar o filtar
	 * @param problematica String que contiene la problematica necesaria para realizar la consulta
	 * @return un objeto de tipo PddProblematica con la iformacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pr FROM PddProblematica pr WHERE pr.idCompromiso.idCompromiso= :idCompromiso AND pr.problematica= :problematica")
	public PddProblematica validarIdCompromisoYProblematica(@Param("idCompromiso") Long idCompromiso,
			@Param("problematica") String problematica) throws SpddExceptions;

	/**
	 * Metodo que permite consultar Por Id Compromiso
	 * @param idCompromiso Long que representa el identificador del pdd Compromiso por el cual se piensa buscar o filtrar
	 * @return una lista de PddProblematica con la informacion correspondiente
	 */
	@Query("Select pr From PddProblematica pr where pr.idCompromiso.idCompromiso= :idCompromiso")
	public List<PddProblematica> consultarPorIdCompromiso(@Param("idCompromiso") Long idCompromiso);
}
