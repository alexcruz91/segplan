package co.gov.sdp.spdd.data.irepositorio.pa;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaActUbiEquipamento;
import co.gov.sdp.spdd.data.model.pa.PaActUbicacion;
import co.gov.sdp.spdd.data.model.pa.PaActividadAsociada;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Equipamento que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Nicolas Zuluaga
 * @version 1.0 22/09/20
 */
@Transactional
@Repository
public interface IPaActUbiEquipamentoRepo extends CrudRepository<PaActUbiEquipamento, Long> {

	/**
	 * Metodo que permite obtener todos las PaActUbiEquipamento por idubicacion
	 * @param idUbicacion Long que representa la identificacion de la ubicacion
	 * @return una lista de tipo PaActUbiEquipamento que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pe FROM PaActUbiEquipamento pe where pe.idPaUbicacion.idPaUbicacion =:idUbicacion")
	public List<PaActUbiEquipamento> obtenerTodosPorIdUbicacion(@Param("idUbicacion") Long idUbicacion)
			throws SpddExceptions;

	/**
	 * Metodo que permite consultar banderas por idubicacion
	 * @param idUbicacion Long que representa la identificacion de la ubicacion
	 * @return una lista de tipo PaActUbicacion con la información correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pe FROM PaActUbicacion pe where pe.codTematica.idTematica =:idUbicacion")
	public List<PaActUbicacion> consultaBandera(@Param("idUbicacion") Long idUbicacion) throws SpddExceptions;
	
	/**
	 * Metodo que permite obtener un PaActUbiEquipamento por medio de su llave de unicidad entre equipamento y ubicacion
	 * @param idUbicacion   Long que representa el id de la ubicación
	 * @param idEquipamento Long que representa el id del equipamento
	 * @return una objeto de tipo PaActUbiEquipamento con la información correspondiente o vacia en caso contrario
	 */
	@Query("SELECT pe FROM PaActUbiEquipamento pe where pe.idPaUbicacion.idPaUbicacion = :idUbicacion and pe.idEquipamento.idEquipamento =:idEquipamento")
	public PaActUbiEquipamento consultarPorIdEquipamentoEIdUbicacion(@Param("idUbicacion") Long idUbicacion,@Param("idEquipamento") Long idEquipamento);
	
	

}
