package co.gov.sdp.spdd.data.irepositorio.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddMetaResultadoSeg;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Meta Resultado Seg de la BD
 * @author eleal@sumset.com
 * @version 1.0 23/10/20
 */
@Repository
public interface IPddMetaResultadoSegRepo extends CrudRepository<PddMetaResultadoSeg, Long>, Serializable {

	/**
	 * Metodo que permite obtener todos pddMetaResultadoSEg por idMetaResultado
	 * @param idMetaResultado Long que contiene el id para filtrar la consulta
	 * @return listado de todos los Pdd Meta Resultado Seg filtrados
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT mrs FROM PddMetaResultadoSeg mrs WHERE mrs.idMetaResultado.idMetaResultado= :idMetaResultado")
	public List<PddMetaResultadoSeg> obtenerTodosPddMetaResultadoSegPorIdMetaResultado(
			@Param("idMetaResultado") Long idMetaResultado) throws SpddExceptions;

}
