package co.gov.sdp.spdd.data.irepositorio.bp;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.bp.BpProyInvMpInd;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Proy Inv Mp Ind de la BD
 * @author eleal@sumset.com
 * @version 1.0 03/07/20
 */
@Transactional
@Repository
public interface IBpProyInvMpIndRepo extends CrudRepository<BpProyInvMpInd, Long> {
	
	/**
	 * Metodo que permite obtener todos los BpProyInvMpInd por medio del identificodor del meta plan
	 * @param idProyMetaPlan Long que representa el identificador de la meta plan relacionada a un objetivo especifico
	 * @return una lista de BpProyInvMpInd con la informacion correspondiente
	 */
	@Query("SELECT pimpi FROM BpProyInvMpInd pimpi WHERE pimpi.idProyMetaPlan.idProyMetaPlan = :idProyMetaPlan")
	public List<BpProyInvMpInd> obtenerTodosPorIdProyMetaPlan(@Param("idProyMetaPlan")Long idProyMetaPlan);
	
	/**
	 * MEtodo que permite obtener un BpProyInvMpInd por medio del identificador de proyectoMetaPlan y el identificador de MetaProductoIndicador
	 * @param idProyMetaPlan Long que representa el identificador de la relacion entre proyecto estrategico y meta plan (metaProducto)
	 * @param idMetaProdInd  Long que representa el identificador de la relacion entre metaProducto e indicador
	 * @return un objeto de tipo BpProyInvMpInd con la iformacion correspondiente.
	 */
	@Query("SELECT pimpi FROM BpProyInvMpInd pimpi WHERE pimpi.idProyMetaPlan.idProyMetaPlan = :idProyMetaPlan AND pimpi.idMetaProdInd.idMetaProdInd = :idMetaProdInd")
	public BpProyInvMpInd obtenerPorIdProyMetaPlanYIdMetaProdInd(@Param("idProyMetaPlan")Long idProyMetaPlan, @Param("idMetaProdInd") Long idMetaProdInd);

	/**
	 * Metodo que permite obtener todos los BpProyInvMpInd por medio del identificador de proyectoMetaPlan
	 * @param idMetaProdInd Long que representa el identificador de la relacion entre metaProducto e indicador
	 * @return una lista de tipo lista ProyInvMpInd con la iformacion correspondiente.
	 */
	@Query("SELECT pimpi FROM BpProyInvMpInd pimpi WHERE pimpi.idMetaProdInd.idMetaProdInd = :idMetaProdInd")
	public List<BpProyInvMpInd> obtenerTodosPorIdMetaProdInd(@Param("idMetaProdInd") Long idMetaProdInd);
}
