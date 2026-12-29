package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import co.gov.sdp.spdd.data.model.pa.historicas.PaCronograTareaActHis;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Cronogra Tarea Act His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Freddy Sabogal
 * @version 1.0 28/12/21
 */
@Transactional
@Repository
public interface IPaCronograTareaActHisRepo extends PagingAndSortingRepository<PaCronograTareaActHis, Long>, Serializable {
	/**
	 * Metodo para consultar las actividades relacionadas a un cronograma tarea
	 * @param idPaCronogramaTarea    Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
	 * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
	 * @return una lista de tipo PaCronograTareaActHis que contiene la informacion filtrada
     */
	@Query("SELECT cta FROM PaCronograTareaActHis cta WHERE cta.idPaCronogramaTarea.idTarea.idTarea= :idPaCronogramaTarea AND cta.idTareaAct.version = :idPlanAperturaAnterior")
	public List<PaCronograTareaActHis> consultarCronogramaTareaActividadPorTareaHis(
			@Param("idPaCronogramaTarea") Long idPaCronogramaTarea, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);
}
