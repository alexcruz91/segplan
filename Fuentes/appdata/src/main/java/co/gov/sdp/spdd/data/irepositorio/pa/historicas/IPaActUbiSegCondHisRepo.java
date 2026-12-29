package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiSegCondHis;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Seg Cond His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Freddy Sabogal
 * @version 1.0 28/12/21
 */
@Transactional
@Repository
public interface IPaActUbiSegCondHisRepo extends CrudRepository<PaActUbiSegCondHis, Long>, Serializable{

	/**
	 * Metodo que permite consultar Todos Pa Act Ubi Seg Cond Por Id Seg Pob His
	 * @param idSegPob                 Long que contiene el id SegPob para filtrar la consulta
	 * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
	 * @return un objeto de tipo PaActUbiSegCondHis que contiene la informacion filtrada
	 */
	@Query("SELECT pausc FROM PaActUbiSegCondHis pausc WHERE pausc.idSegPob.idSegPob.idSegPob = :idSegPob " +
			"AND pausc.idSegCond.version = :idPlanValidacionAnterior")
    List<PaActUbiSegCondHis> consultarTodosPaActUbiSegCondPorIdSegPobHis(
			@Param("idSegPob") Long idSegPob, @Param("idPlanValidacionAnterior") Long idPlanValidacionAnterior);

}
