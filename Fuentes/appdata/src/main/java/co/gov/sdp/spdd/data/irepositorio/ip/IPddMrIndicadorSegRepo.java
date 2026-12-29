package co.gov.sdp.spdd.data.irepositorio.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddMrIndicadorSeg;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Mr Indicador Seg de la BD
 * @author eleal@sumset.com
 * @version 1.0 23/10/20
 */
@Repository
public interface IPddMrIndicadorSegRepo extends CrudRepository<PddMrIndicadorSeg, Long>, Serializable {

	/**
	 * Metodo que permite obtener todos los PddMrIndicadorSeg por idIndMr
	 * @param idIndMr Long que representa el identificador de MrIndicador
	 * @return una lista con elementos tipo PddMrIndicadorSeg con la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pmis FROM PddMrIndicadorSeg pmis WHERE pmis.idIndMR.idIndProxy= :idIndMr")
	List<PddMrIndicadorSeg> obtenerTodosPddMrIndicadorSegPorIdIndMr(@Param("idIndMr") Long idIndMr)
			throws SpddExceptions;
}
