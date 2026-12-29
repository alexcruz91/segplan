package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.spdd.data.model.pa.PaCronograma;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Cronograma que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author eleal@sumset.com
 * @version 1.0 02/12/20
 */
@Transactional
@Repository
public interface IPaCronogramaRepo extends PagingAndSortingRepository<PaCronograma, Long>, Serializable {
	/**
	 * Metodo que permite Consultar Cronograma Por Proyecto Inversion
	 * @param idProyectoInversion Long que representa el ID proyecto inversion a consultar los cronogramas
	 * @param vigencia            Long que representa la Vigencia a consultar para la ejecución y la programación del cronograma
	 * @return un objeto de tipo PaCronograma que contiene la informacion filtrada
	 */
	@Query("SELECT c FROM PaCronograma c WHERE c.idProyInversion.idProyInversion= :idProyectoInversion AND c.vigencia= :vigencia")
	public PaCronograma ConsultarCronogramaPorProyectoInversion(@Param("idProyectoInversion") Long idProyectoInversion,
			@Param("vigencia") Long vigencia);

	/**
	 * Metodo que permite buscar por vigencia
	 * @param vigencia Long que representa la Vigencia a consultar para la ejecución y la programación del cronograma
	 * @return una lista de tipo PaCronograma que contiene la informacion filtrada
	 */
	public List<PaCronograma> findByVigencia(Long vigencia);

	/**
	 * Motodo que realiza el traspaso de la informacion de lo ejecutado de un cronograma a lo programado
	 * @param idProyectoInversion Long que representa el ID proyecto inversion a consultar los cronogramas
	 * @param vigencia            Long que representa la Vigencia a consultar para la ejecución y la programacion del cronograma
	 * @param idValidacion        Long que representa la Planificacion para extraer los meses que se van a utilizar
	 */
	@Procedure("SP_TRASPASO_CRONOGRAMA_REPRO")
    void copiarSeguimientoCronograma(
			@Param("p_idProyInversion") Long idProyectoInversion, @Param("p_vigencia") Long vigencia,
			@Param("p_idvalidacion") Long idValidacion);
}
