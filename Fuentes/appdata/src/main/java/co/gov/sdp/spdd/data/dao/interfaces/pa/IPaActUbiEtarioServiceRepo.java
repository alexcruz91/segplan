package co.gov.sdp.spdd.data.dao.interfaces.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaActUbiEtario;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiEtarioSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a Pa Act Ubi Etario que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 18/08/2020
 */
public interface IPaActUbiEtarioServiceRepo extends IOperacionesBasicasFacade<PaActUbiEtario, Long>, Serializable {


    /**
     * Metodo que permite obtener PaActUbiEtario relacionada a una ubicacion
     * @param idPaUbicacion Long que representa el identificador de la ubicacón
     * @return una lista de tipo PaActUbiEtario relacionados a la ubicacion
     */
    List<PaActUbiEtario> obtenerGrupoEtarioPorIdUbicacion(Long idPaUbicacion);

    /**
     * Metodo que permite obtener PaActUbiEtario relacionada a una actividad
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return una lista de tipo PaActUbiEtario relacionados a la actividad
     */
    List<PaActUbiEtario> obtenerGrupoEtarioPorIdPaActividad(Long idPaActividad);

    /**
     * Metodo que permite obtener el total de las magnitudes de una actividad y un grupo etario
     * @param idPaActividad Long que representa el identificador de la actividad
     * @param idPoblacion   Long que representa el identificador del grupo etario
     * @return un BigDecimal con el total de las sumas de las magnitudes
     */
    BigDecimal obtenerTotalPorActividadYGrupoEtario(Long idPaActividad, Long idPoblacion);

    /**
     * Metodo que permite obtener el total de las magnitudes de una actividad y un grupo etario con la nueva tabla para seguimiento
     * @param idPaActividad Long que representa el identificador de la actividad
     * @param idPoblacion   Long que representa el identificador del grupo etario
     * @return un BigDecimal con el total de las sumas de las magnitudes
     */
    BigDecimal obtenerTotalPorActividadYGrupoEtarioSeg(Long idPaActividad, Long idPoblacion);

    /**
     * Metodo que permite obtener Grupo Etario Por Actividad
     * @param idActividad Long que representa el identificador de la actividad
     * @return una lista de tipo PaActUbiEtario que contiene la informacion filtrada
     */
    List<PaActUbiEtario> obtenerGrupoEtarioPorActividad(Long idActividad);

    /**
     * Metodo que consulta los registros copia de seguimiento en poblacion asociados a una ubicacion
     * @param idPaUbicacion Long que representa el ID ubicacion a filtrar
     * @return una lista de tipo PaActUbiEtario relacionados a la ubicacion
     */
    List<PaActUbiEtarioSeg> obtenerGrupoEtarioSegPorIdUbicacion(Long idPaUbicacion);

    /**
     * Metodo que elimina el registro ubietario seguimiento
     * @param idUbiEtario Long que representa el ID a eliminar
     */
    void eliminarPaActUbiEtarioSegPorId(Long idUbiEtario);

    /**
     * Metodo que elimina el registro ubietarAnual seguimiento
     * @param idUbiEtario Long que representa el ID ubi etario a eliminar
     */
    void eliminarEtarAnualSegPorUbiEtarioSeg(Long idUbiEtario);

    /**
     * Metodo que elimina el registro ubietGrAnual seguimiento
     * @param idUbiEtario Long que representa el ID ubi etario a eliminar
     */
    void eliminarPaActUbiEtGrAnualSegPorUbiEtarioSeg(Long idUbiEtario);

    /**
     * Metodo que elimina el registro ubietaGrupo seguimiento
     * @param idUbiEtario Long que representa el ID ubi etario a eliminar
     */
    void eliminarPaActUbiEtaGrupoSegPorUbiEtarioSeg(Long idUbiEtario);
}
