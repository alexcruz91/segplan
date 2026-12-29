package co.gov.sdp.spdd.data.irepositorio.bp;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.bp.BpProyInvEspecif;
import co.gov.sdp.spdd.data.model.bp.BpProyInvLocaliza;
import co.gov.sdp.spdd.data.model.bp.BpProyInvMetaPlan;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv Meta Plan de la BD
 * @author eleal@sumset.com
 * @version 1.0 28/05/20
 */
@Transactional
@Repository
public interface IBpProyInvMetaPlanRepo extends CrudRepository<BpProyInvMetaPlan, Long> {

	/**
	 * Metodo que permite obtener todos los BpProyInvMetaPlan por objetivo especifico
	 * @param idProyObjEspecif Long que representa el identificador del objetivo especifico por el cual se va a filtra
	 * @return una lista de BpProyInvMetaPlan con la informacion correspondiente
	 */
	@Query("SELECT pimp FROM BpProyInvMetaPlan pimp WHERE pimp.idProyObjEspecif.idProyObjEspecif = :idObjetivoEspecifico " +
			"ORDER BY pimp.idMetaProducto.idMetaProducto")
	public List<BpProyInvMetaPlan> obtenerTodosPorIdProyObjEspecif(@Param("idObjetivoEspecifico") Long idProyObjEspecif);
	
	/**
	 * Metodo que permite obtener un BpProyInvMetaPlan correspondiente a los identificadores del objetivo especifico y meta producto
	 * @param idProyObjEspecif Long que representa el identificador del objetivo especifico
	 * @param idMetaProducto   Long que representa el identificador del meta producto
	 * @return un objeto de tipo BpProyInvMetaPlan con la informacion correspondiente
	 */
	@Query("SELECT pimp FROM BpProyInvMetaPlan pimp WHERE pimp.idProyObjEspecif.idProyObjEspecif = :idObjetivoEspecifico AND pimp.idMetaProducto.idMetaProducto = :idMetaProducto")
	public BpProyInvMetaPlan obtenerPorIdProyObjEspecifYIdMetaProducto(@Param("idObjetivoEspecifico") Long idProyObjEspecif, @Param("idMetaProducto") Long idMetaProducto);

	/**
	 * Metodo que permite obtener los meta pla por el id del meta producto
	 * @param idMetaProducto Long que representa el identificador del meta producto
	 * @return un objeto de tipo BpProyInvMetaPlan con la informacion correspondiente
	 */
	@Query("SELECT pimp FROM BpProyInvMetaPlan pimp WHERE pimp.idMetaProducto.idMetaProducto = :idMetaProducto")
	public List<BpProyInvMetaPlan> obtenerTodosPorIdMetaProducto(@Param("idMetaProducto") Long idMetaProducto);
	
	/**
	 * Metodo que permite obtener todos los metaPlan relacionados a un proyecto de inversion
	 * @param idProyInversion Long que representa el proyecto de inversion del cual se quieren obtener los meta plan
	 * @return una lista de BpProyInvMetaPlan
	 */
	@Query("SELECT pimp FROM BpProyInvMetaPlan pimp WHERE pimp.idProyObjEspecif.idProyInversion.idProyInversion = :idProyInversion")
	public List<BpProyInvMetaPlan> obtenerTodosPorIdProyInversion(@Param("idProyInversion") Long idProyInversion);


	/**
	 * Obtiene las asociaciones de MP y objetivo descartando la que se envia por parámetro
	 *
	 * @param idProyObjEspecif ID objetivo especifico a filtrar
	 * @param idMetaProducto   ID MP a filtrar
	 * @param idProyMetaPlan   ID relacion a descartar
	 * @return resultados obtenidos
	 */
	@Query("SELECT c FROM BpProyInvMetaPlan c WHERE c.idProyObjEspecif.idProyObjEspecif = :idProyObjEspecif AND c.idMetaProducto.idMetaProducto = :idMetaProducto " +
			"AND c.idProyMetaPlan <> :idProyMetaPlan")
    List<BpProyInvMetaPlan> consultarTodosBpProyInvMetaPlanPorIdProyObjEspecifYMP(
			@Param("idProyObjEspecif") Long idProyObjEspecif, @Param("idMetaProducto") Long idMetaProducto, @Param("idProyMetaPlan") Long idProyMetaPlan);
}
