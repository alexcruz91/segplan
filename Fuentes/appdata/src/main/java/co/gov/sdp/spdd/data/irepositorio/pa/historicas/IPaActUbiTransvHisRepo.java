package co.gov.sdp.spdd.data.irepositorio.pa.historicas;

import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiTransvHis;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa Act Ubi Transv His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Freddy Sabogal
 * @version 1.0 28/12/21
 */
@Transactional
@Repository
public interface IPaActUbiTransvHisRepo extends PagingAndSortingRepository<PaActUbiTransvHis, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los PaActUbiTransvHis por idSubtema
     * @param idSubtema Long que representa el identificador de la de un registro de subtemaTransversal
     * @return una lista de tipo PaActUbiTransvHis que contiene la informacion filtrada
     */
    @Query("SELECT pa FROM PaActUbiTransvHis pa WHERE pa.idSubtema.idSubtema = :idSubtema")
    public List<PaActUbiTransvHis> obtenerTodosPorIdSubtemaHis(@Param("idSubtema") Long idSubtema);

    /**
     * Metodo que permite obtener todos las PaActUbiTransvHis por idubicacion
     * @param idPaUbicacion Long que representa la identificacion de la ubicacion
     * @return una lista de tipo PaActUbiTransvHis que contiene la informacion filtrada
     */
    @Query("SELECT pa FROM PaActUbiTransvHis pa WHERE pa.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion")
    public List<PaActUbiTransvHis> obtenerTodosPorIdUbicacionHis(@Param("idPaUbicacion") Long idPaUbicacion);

    /**
     * Metodo que permite obtener un PaActUbiTransvHis por idsubtema y idubicacion
     * @param idSubtema     Long que representa la identificacion del subtema
     * @param idPaUbicacion Long que representa la identificacion de la ubicacion
     * @return un objeto de tipo PaActUbiTransvHis que contiene la informacion filtrada
     */
    @Query("SELECT pa FROM PaActUbiTransvHis pa WHERE pa.idPaUbicacion.idPaUbicacion.idPaUbicacion = :idPaUbicacion AND pa.idSubtema.idSubtema = :idSubtema")
    public PaActUbiTransvHis obtenerPorIdSubtemaYIdUbiTransHis(@Param("idSubtema") Long idSubtema,
                                                         @Param("idPaUbicacion") Long idPaUbicacion);

    /**
     * Metodo que permite obtener tema transversal por id de la ubicacion
     * @param idUbiTransv Long que que representa el identificador de la ubicacion transverrsal
     * @return un objeto de tipo PaActUbiTransvHis que contiene la informacion filtrada
     */
    @Query("SELECT pa FROM PaActUbiTransvHis pa WHERE pa.idUbiTransv.idUbiTransv = :idUbiTransv")
    public PaActUbiTransvHis obtenerPorIdUbiTransvHis(@Param("idUbiTransv") Long idUbiTransv);

    /**
     * Metodo que permite obtener los temas transverslaes por actividad
     * @param idPaActividad          Long que representa el id de la actividad
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaActUbiTransvHis que contiene la informacion filtrada
     */
    @Query("SELECT pa FROM PaActUbiTransvHis pa WHERE pa.idPaUbicacion.idPaActividad.idPaActividad.idPaActividad = :idPaActividad " +
            "AND pa.idUbiTransv.version = :idPlanAperturaAnterior")
    List<PaActUbiTransvHis> obtenerTemasTransversalesActividadHis(
            @Param("idPaActividad") Long idPaActividad, @Param("idPlanAperturaAnterior") Long idPlanAperturaAnterior);
}
