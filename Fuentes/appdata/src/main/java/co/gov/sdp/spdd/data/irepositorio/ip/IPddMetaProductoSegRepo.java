package co.gov.sdp.spdd.data.irepositorio.ip;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddMetaProductoSeg;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Meta Producto Seg de la BD
 * @author Nicolas Zuluaga
 * @version 1.0 30/10/20
 */
@Repository
public interface IPddMetaProductoSegRepo extends CrudRepository<PddMetaProductoSeg, Long> {

	/**
	 * Metodo que permite obtener todos los PddMetaProductoSeg por idMetaProducto
	 * @param idMetaProducto Long que contiene el id para filtrar la consulta
	 * @return una lista que contiene todos los pdd meta producto seg filtrados
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT mps FROM PddMetaProductoSeg mps WHERE mps.idMetaProducto.idMetaProducto= :idMetaProducto")
	List<PddMetaProductoSeg> obtenerTodosPddMetaProductoSegPorIdMetaProducto(@Param("idMetaProducto") Long idMetaProducto)
			throws SpddExceptions;

	/**
	 * Metodo que consulta el seguimiento de meta producto por indicador y planificacion
	 * @param idIndMetaProducto Long que representa el ID indicador meta producto
	 * @param idPlanificacion   Long que representa el ID planificacion
	 * @return una lista que contiene todos los pdd meta producto seg filtrados
	 */
	@Query("SELECT mps FROM PddMetaProductoSeg mps WHERE mps.idPlanificacion.idPlanificacion = :idPlanificacion " +
			"AND mps.idMetaProdInd.idMetaProdInd = :idIndMetaProducto")
	List<PddMetaProductoSeg> obtenerPorIdMetaProIndicadorYPlanificacion(
    		@Param("idIndMetaProducto") Long idIndMetaProducto, @Param("idPlanificacion") Long idPlanificacion);
}
