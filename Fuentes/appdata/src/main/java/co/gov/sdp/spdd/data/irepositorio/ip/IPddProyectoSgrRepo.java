package co.gov.sdp.spdd.data.irepositorio.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddProyectoSgr;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Proyecto Sgr de la BD
 * @author Nicolas Zuluaga
 * @version 1.0 27/10/20
 */
@Repository
public interface IPddProyectoSgrRepo extends CrudRepository<PddProyectoSgr, Long>, Serializable {

	/**
	 * Metodo que permite obtener todos pddProyectoSgr por idNivelAtributo
	 * @param idNivelAtributo Long que contiene el id del nivel atributo para filtrar la consulta
	 * @return una lista de tipo PddProyectoSgr que contiene los elementos filtrados
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT ps FROM PddProyectoSgr ps WHERE ps.idAtributo.idAtributo= :idNivelAtributo")
	public List<PddProyectoSgr> obtenerTodosPddProyectoSgrPorIdNivelAtributo(
			@Param("idNivelAtributo") Long idNivelAtributo) throws SpddExceptions;

}
