package co.gov.sdp.spdd.data.irepositorio.pa;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaCrpActividadSeg;

/**
 * Interface repo que esta relacionado al Pa Crp Actividad Seg que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author eleal@sumset.com
 * @version 1.0 04/09/20
 */
@Transactional
@Repository
public interface IPaCrpActividadSegRepo extends CrudRepository<PaCrpActividadSeg, Long>, Serializable {

	/**
	 * Metodo que me permite obtener todas las PaCrpActividadSeg por el idPaActividad
	 * @param idPaActividad Long que representa el identificador de la actividad para filtrar la consulta
	 * @return una lista de tipo PaCrpActividadSeg que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pacrpseg FROM PaCrpActividadSeg pacrpseg WHERE pacrpseg.idPaActividad.idPaActividad =:idPaActividad")
	public List<PaCrpActividadSeg> obtenerTodosPorIdPaCrpActividadSeg(@Param("idPaActividad") Long idPaActividad)
			throws SpddExceptions;

	/**
	 * Metodo que permite obtener una lista PaCrpActividadSeg asociados a una actividad y una validiacion
	 * @param idPaActividad            Long que representa el identificador de la actividad
	 * @param idCrp                    Long que contiene el id del crp para filtrar la consulta
	 * @return una lista de tipo PaCrpActividadSeg que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@Query("SELECT pacrpseg FROM PaCrpActividadSeg pacrpseg WHERE pacrpseg.idPaActividad.idPaActividad =:idPaActividad AND pacrpseg.idCrp.idCrp =:idCrp")
	public PaCrpActividadSeg obtenerTodosPorIdPaCrpActividIdCrp(@Param("idPaActividad") Long idPaActividad, @Param("idCrp") Long idCrp)
			throws SpddExceptions;

}
