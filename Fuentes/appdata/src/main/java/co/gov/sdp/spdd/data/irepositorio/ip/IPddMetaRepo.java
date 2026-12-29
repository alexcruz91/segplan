package co.gov.sdp.spdd.data.irepositorio.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddMeta;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Meta de la BD
 * @author Alexander Leal
 * @version 1.0 26/02/20
 */
@Repository
public interface IPddMetaRepo extends CrudRepository<PddMeta, Long>, Serializable {
	
	/**
	 * Metodo que permite consultar Metas Compromiso Estrategico
	 * @param idEspecifico Long quee contiene el id especifico para filtrar la consulta
	 * @return una lista que contiene las metas de compromiso estrategico filtradas
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pm FROM PddMeta pm WHERE pm.idEspecifico.idEspecifico = :idEspecifico")
	public List<PddMeta> consultarMetasCompromistoEstrategico(@Param("idEspecifico") Long idEspecifico) throws SpddExceptions;
	
	/**
	 * Metodo que permite consultar Metas por meta, id tipo meta y id especifico
	 * @param meta       String que contiene la meta a validar
	 * @param especifico Long que contiene el especifico a validar
	 * @param idTipoMeta Long que representa el identificador del tipo de meta
	 * @return un objeto de tipo PddMeta que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pm FROM PddMeta pm WHERE pm.meta= :meta AND pm.idEspecifico.idEspecifico= :especifico AND pm.idTipoMetaLs.idArgumento= :idTipoMeta")
	public PddMeta consultarPddMetaPorMetaYIdTipoMetaYIdEspecifico(@Param("meta") String meta, @Param("especifico") Long especifico,@Param("idTipoMeta") Long idTipoMeta) throws SpddExceptions;
	
}
