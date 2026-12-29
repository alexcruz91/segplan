package co.gov.sdp.spdd.data.irepositorio.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaPOAIVUbicacion;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * Interface repo que esta relacionado al Pa POAI VUbicacion que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 *
 * @author Nicolas Zuluaga
 * @version 1.0 27/11/20
 */

@Repository
public interface IPaPOAIVUbicacionRepo extends CrudRepository<PaPOAIVUbicacion, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los PaPOAIVUbicacion por idPOAIProyecto
     *
     * @param idPOAIProyecto Long que representa el id POAI proyecto a consultar
     * @return una lista de tipo PaPOAIVUbicacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Query("SELECT ppu FROM PaPOAIVUbicacion ppu WHERE ppu.idPaPOAIVAct.idPaPOAIVProy.idPaPOAICopia.idPOAIProyecto.idPOAIProyecto =:idPOAIProyecto")
    public List<PaPOAIVUbicacion> obtenerTodosPaPOAIVUbicacionPorIdPOAIProyecto(
            @Param("idPOAIProyecto") Long idPOAIProyecto) throws SpddExceptions;

    /**
     * Metodo que elimina las ubicaciones asociadas a la actividad copia version POAI asociada
     *
     * @param idPaActividad Long que representa el ID actividad PA a filtrar
     */
    @Transactional
    @Modifying
    @Query("DELETE FROM PaPOAIVUbicacion ubi WHERE ubi.idPaPOAIVUbi IN " +
            "(SELECT w.idPaPOAIVUbi FROM PaPOAIVUbicacion w WHERE w.idPaPOAIVAct.idPaActividad.idPaActividad = :idPaActividad)")
    void eliminarPaPOAIVUbicacionPorIdPaActividad(@Param("idPaActividad") Long idPaActividad);

    /**
     * Metodo que elimina las ubicaciones historicas asociadas a la actividad copia version POAI asociada
     *
     * @param idPaActividad Long que representa el ID actividad PA a filtrar
     */
    @Transactional
    @Modifying
    @Query("DELETE FROM PaPOAIVUbicacionHis ubi WHERE ubi.idPaPOAIVUbi.idPaPOAIVUbi IN " +
            "(SELECT w.idPaPOAIVUbi.idPaPOAIVUbi FROM PaPOAIVUbicacionHis w WHERE w.idPaPOAIVAct.idPaActividad.idPaActividad = :idPaActividad)")
    void eliminarPaPOAIVUbicacionPorIdPaActividadHis(@Param("idPaActividad") Long idPaActividad);

    /**
     * Metodo que elimina la copia version POAI para las ubicaciones sin recursos o que el POAI no haya sido validado
     *
     * @param idPaUbicacion    Long que representa el ID actividad PA a filtrar
     * @param idEstadoValidado Long que representa el ID estado validado planificacion POAI
     * @param cero             BigDecimal que representa el Numero a validar
     */
    @Transactional
    @Modifying
    @Query("DELETE FROM PaPOAIVUbicacion ubi WHERE ubi.idPaPOAIVUbi IN " +
            "(SELECT w.idPaPOAIVUbi FROM PaPOAIVUbicacion w WHERE w.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND (w.idPaPOAIVAct.idPaPOAIVProy.version.estado = :idEstadoValidado OR w.recursos = :cero))")
    void eliminarPaPOAIVUbicacionSinRecursosSinValidadoPorUbicacion(@Param("idPaUbicacion") Long idPaUbicacion,
                                                                    @Param("idEstadoValidado") Long idEstadoValidado,
                                                                    @Param("cero") BigDecimal cero);

    /**
     * Metodo que elimina la copia version POAI para las ubicaciones sin recursos o que el POAI no haya sido validado
     *
     * @param idPaUbicacion Long que representa el ID actividad PA a filtrar
     * @param cero          BigDecimal que representa el Numero a validar
     */
    @Transactional
    @Modifying
    @Query("DELETE FROM PaPOAIVUbicacionHis ubi WHERE ubi.idPaPOAIVUbi.idPaPOAIVUbi IN " +
            "(SELECT w.idPaPOAIVUbi.idPaPOAIVUbi FROM PaPOAIVUbicacionHis w WHERE w.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND  w.recursos = :cero)")
    void eliminarPaPOAIVUbicacionSinRecursosSinValidadoPorUbicacionHis(@Param("idPaUbicacion") Long idPaUbicacion,
                                                                       @Param("cero") BigDecimal cero);

    /**
     * Metodo que obtiene las ubicaciones de copiar version POAI si POAI está validado
     *
     * @param idPaUbicacion       ID PA ubicación a buscar
     * @param vigencia            Vigencia a buscar
     * @param estadoPOAIValidado  Estado a filtrar
     * @param planificacionActual ID planificación ligada, en BD solo se llena con ACTUALIZACION
     * @return resultados obtenidos
     */
    @Query("SELECT ppu FROM PaPOAIVUbicacion ppu WHERE ppu.idPaUbicacion.idPaUbicacion = :idPaUbicacion " +
            "AND ppu.idPaPOAIVAct.idPaPOAIVProy.version.estado = :estadoPOAIValidado " +
            "AND ppu.idPaPOAIVAct.idPaPOAIVProy.vigencia = :vigencia " +
            "AND ppu.idPaPOAIVAct.idPaPOAIVProy.versionActualizacion.idPlanificacion = :planificacionActual")
    List<PaPOAIVUbicacion> obtenerPoaiVUbicacionValidadoPorIdPaUbicacionYVigencia(
            @Param("idPaUbicacion") Long idPaUbicacion, @Param("vigencia") Long vigencia,
            @Param("estadoPOAIValidado") Long estadoPOAIValidado, @Param("planificacionActual") Long planificacionActual);
}
