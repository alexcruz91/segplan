package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiPoliticaHis;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Politica His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Freddy Sabogal
 * @version 1.0 28/12/21
 */
@Repository
public interface IPaActUbiPoliticaHisRepo extends CrudRepository<PaActUbiPoliticaHis, Long>, Serializable {

	/**
	 * Metodo que permite obtener todos las PaActUbiPoliticaHis por idubicacion
	 * @param idUbicacion            Long que representa la identificacion de la ubicacion
	 * @param idPlanAperturaAnterior Long que contiene el id del plan de apertura anterior para filtrar la consulta
	 * @return una lista de tipo PaActUbiPoliticaHis que contiene la informacion filtrada
	 */
	@Query("SELECT pp FROM PaActUbiPoliticaHis pp WHERE pp.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idUbicacion " +
			"AND pp.idUbiPol.version = :idPlanAperturaAnterior")
	public List<PaActUbiPoliticaHis> obtenerTodosPorIdUbicacionHis(
			@Param("idUbicacion") Long idUbicacion, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);

//	@Query("SELECT from pa FROM PaActUbiPoliticaHis pa WHERE pa.idProyPolitica.idProyPolitica = :idProyPolitica and pa.idPaUbicacion.idPaUbicacion = :idPaUbicacion")
//	@Query("SELECT pa FROM PaActUbiPoliticaHis ce WHERE pa.idProyPolitica.idProyPolitica= :idProyPolitica AND pa.idPaUbicacion.idPaUbicacion= :idPaUbicacion")
//	public PaActUbiPoliticaHis obtenerPorIdProyPoliticaYIdPaUbicacion(@Param("idProyPolitica") Long idProyPolitica, @Param("idPaUbicacion") Long idPaUbicacion);

	/**
	 * Metodo que permite consultar una politica
	 * @param idProyPolitica Long que representa el identificador del proyecto
	 * @param idPaUbicacion  Long que representa el identificador de la ubicacion
	 * @return un objeto de tipo PaActUbiPoliticaHis que contiene la informacion filtrada
	 */
	@Query("SELECT mpe FROM PaActUbiPoliticaHis mpe WHERE mpe.idProyPolitica.idProyPolitica = :idProyPolitica " +
			"and mpe.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion")
	public PaActUbiPoliticaHis obtenerPorIdProyPoliticaYIdPaUbicacionHis(@Param("idProyPolitica") Long idProyPolitica,
			@Param("idPaUbicacion") Long idPaUbicacion);

	/**
	 * Metodo que permite consultar la politica publica de BP
	 * @param idProyPolitica Long que representa el identificador del proyecto
	 * @return una lista de tipo PaActUbiPoliticaHis que contiene la informacion filtrada
	 */
	@Query("SELECT mpe FROM PaActUbiPoliticaHis mpe WHERE mpe.idProyPolitica.idProyPolitica = :idProyPolitica")
    List<PaActUbiPoliticaHis> consultarPaActUbiPoliticaPorPoliticaHis(@Param("idProyPolitica") Long idProyPolitica);

	/**
	 * Metodo que obtiene las politicas historicas por actividad
	 * @param idPaActividad Long que representa el identificador de la actividad a filtrar
	 * @return una lista de tipo PaActUbiPoliticaHis que contiene la informacion filtrada
	 */
	@Query("SELECT mpe FROM PaActUbiPoliticaHis mpe WHERE mpe.idPaUbicacion.idPaActividad.idPaActividad.idPaActividad = :idPaActividad")
    List<PaActUbiPoliticaHis> obtenerTodosPaActUbiPoliticaHisPorIdPaActividad(@Param("idPaActividad") Long idPaActividad);
}
