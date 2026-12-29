package co.gov.sdp.spdd.data.irepositorio.ip;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

import org.springframework.beans.factory.ListableBeanFactory;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddIndicador;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pdd Indicador de la BD
 * @author Juan David
 * @version 1.0 20/03/20
 */
@Repository
public interface IPddIndicadorRepo extends CrudRepository<PddIndicador, Long> {

	/**
	 * Metodo que valida que ya exista un indicador por los campos que se piden en los parametros
	 * @param denominacion  String que representa el nombre del indicador
	 * @param magnitud      BigDecimal que representa el campo a validar para obtener indicador
	 * @param periodicidad  String que representa el campo a validar para obtener indicador
	 * @param fuenteExterna Long que representa el campo a validar para obtener indicador
	 * @param fuente        String que representa el campo a validar para obtener indicador
	 * @param lineaBase     Long que representa el campo a validar para obtener indicador
	 * @param magnitudLb    Bigdecimal que representa el campo a validar para obtener indicador
	 * @param lineaBaseDesc String que representa el campo a validar para obtener indicador
	 * @return si existe o no un indicador
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pi FROM PddIndicador pi WHERE pi.nombre= :nombre AND pi.magnitud= :magnitud AND pi.periodicidad= :periodicidad "
			+ "AND pi.fuenteExterna= :fuenteExterna AND pi.fuente= :fuente AND pi.lineaBase= :lineaBase AND pi.magnitudLb= :magnitudLb AND pi.lineaBaseDesc= :lineaBaseDesc")
	List<PddIndicador> obtenerPddIndicadorMetaResultado(@Param("nombre") String denominacion,
			@Param("magnitud") BigDecimal magnitud, @Param("periodicidad") String periodicidad,
			@Param("fuenteExterna") Long fuenteExterna, @Param("fuente") String fuente,
			@Param("lineaBase") Long lineaBase, @Param("magnitudLb") BigDecimal magnitudLb,
			@Param("lineaBaseDesc") String lineaBaseDesc) throws SpddExceptions;

	/**
	 * Metodo que permite obtener todos los indicadores cargados de un archivo es decir los indicadores de la bateria
	 * @return una lista de indicadores
	 */
	@Query("SELECT pi FROM PddIndicador pi WHERE pi.idArchivo.idArchivo <> -1 ORDER BY pi.nombre ASC")
	public List<PddIndicador> obtenerTodosCargadoDeArchivo();
}
