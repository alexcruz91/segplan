package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import co.gov.sdp.spdd.data.model.pa.historicas.PaCronogramaHis;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Cronograma His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Freddy Sabogal
 * @version 1.0 28/12/21
 */
@Transactional
@Repository
public interface IPaCronogramaHisRepo extends PagingAndSortingRepository<PaCronogramaHis, Long>, Serializable {

	/**
	 * Metodo que permite Consultar Cronograma Por Proyecto Inversion His
	 * @param idProyectoInversion Long que contiene el id del proyecto inversion para filtrar la consulta
	 * @param vigencia            Long que representa el año o vigencia por la cual se quiere filtrar
	 * @return un objeto de tipo PaCronogramaHis que contiene la informacion filtrada
	 */
	@Query("SELECT c FROM PaCronogramaHis c WHERE c.idProyInversion.idProyInversion= :idProyectoInversion AND c.vigencia= :vigencia")
	public PaCronogramaHis ConsultarCronogramaPorProyectoInversionHis(@Param("idProyectoInversion") Long idProyectoInversion,
			@Param("vigencia") Long vigencia);

	/**
	 * Metodo que permite buscar por vigencia
	 * @param vigencia Long que representa la Vigencia a consultar para la ejecución y la programación del cronograma
	 * @return una lista de tipo PaCronogramaHis que contiene la informacion filtrada
	 */
	public List<PaCronogramaHis> findByVigencia(Long vigencia);

}
