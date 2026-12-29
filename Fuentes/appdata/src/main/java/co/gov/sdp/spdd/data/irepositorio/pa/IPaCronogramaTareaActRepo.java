package co.gov.sdp.spdd.data.irepositorio.pa;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.pa.PaCronogramaTareaAct;

/**
 * Interface repo que esta relacionado al Pa Cronograma Tarea Act que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author eleal@sumset.com
 * @version 1.0 26/11/20
 */
@Transactional
@Repository
public interface IPaCronogramaTareaActRepo extends PagingAndSortingRepository<PaCronogramaTareaAct, Long>, Serializable {

	/**
	 * Metodo para consultar las actividades relacionadas a un cronograma tarea
	 * @param idPaCronogramaTarea Long que cotniene el id Pa del cronograma tarea para filtrar la consulta
	 * @return una lista de tipo PaCronogramaTareaAct que contiene la informacion filtrada
	 */
	@Query("SELECT cta FROM PaCronogramaTareaAct cta WHERE cta.idPaCronogramaTarea.idTarea= :idPaCronogramaTarea")
	public List<PaCronogramaTareaAct> consultarCronogramaTareaActividadPorTarea(@Param("idPaCronogramaTarea") Long idPaCronogramaTarea);
}
