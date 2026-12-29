package co.gov.sdp.spdd.data.irepositorio.pa;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaCrp;

/**
 * Interface repo que esta relacionado al Pa Crp Repo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Nicolas Zuluaga
 * @version 1.0 02/02/21
 */
@Transactional
@Repository
public interface IPaCrpRepo extends CrudRepository<PaCrp, Long>, Serializable {

	/**
	 * Metodo que permite obtener todos los PaCrp por idProyInversion
	 * @param idProyInversion Long que representa el identificador del proyecto de inversion
	 * @return una lista de PaCrp con la informacio correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pc FROM PaCrp pc WHERE pc.idProyInversion.idProyInversion= :idProyInversion")
	public List<PaCrp> obtenerTodosPaCrpPorIdProyInversion(@Param("idProyInversion") Long idProyInversion)
			throws SpddExceptions;

}
