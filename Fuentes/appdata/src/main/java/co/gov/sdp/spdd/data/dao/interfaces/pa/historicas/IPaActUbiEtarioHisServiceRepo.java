package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiEtarioHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * Interface de service repo que esta relacionado al Pa Act Ubi Etario His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
public interface IPaActUbiEtarioHisServiceRepo extends IOperacionesBasicasFacade<PaActUbiEtarioHis, Long>, Serializable {


    /**
     * Metodo que permite obtener PaActUbiEtarioHis relacionada a una ubicacion
     * @param idPaUbicacion Long que representa el identificador de la ubicacion
     * @return una lista de tipo PaActUbiEtarioHis con la informacion correspondiente
     */
    List<PaActUbiEtarioHis> obtenerGrupoEtarioPorIdUbicacionHis(Long idPaUbicacion);

    /**
     * Metodo que permite obtener PaActUbiEtarioHis relacionada a una actividad
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return una lista de PaActUbiEtarioHis relacionados a la actividad
     */
    List<PaActUbiEtarioHis> obtenerGrupoEtarioPorIdPaActividadHis(Long idPaActividad);

    /**
     * Metodo que permite obtener el total de las magnitudes de una actividad y un grupo etario
     * @param idPaActividad          Long que representa el identificador de la actividad
     * @param idPoblacion            Long que representa el identificador del grupo etario
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return un BigDecimal con el total de las sumas de las magnitudes
     */
    BigDecimal obtenerTotalPorActividadYGrupoEtarioHis(Long idPaActividad, Long idPoblacion, Long idPlanAperturaAnterior);

    /**
     * Metodo que permite obtener el total de las magnitudes de una actividad y un grupo etario con la nueva tabla para seguimiento
     * @param idPaActividad Long que representa el identificador de la actividad
     * @param idPoblacion   Long que representa el identificador del grupo etario
     * @return un BigDecimal con el total de las sumas de las magnitudes
     */
    BigDecimal obtenerTotalPorActividadYGrupoEtarioSegHis(Long idPaActividad, Long idPoblacion);

    /**
     * Metodo que permite obtener Grupo Etario Por Actividad His
     * @param idActividad Long que representa el identificador de la actividad para filtrar la consulta
     * @return una lista de tipo PaActUbiEtarioHis que contiene la informacion filtrada
     */
    List<PaActUbiEtarioHis> obtenerGrupoEtarioPorActividadHis(Long idActividad);

    /**
     * Metodo que permite obtener Por Id Ubi Etario Y Validacion
     * @param idUbiEtario              Long que contiene el id de la Ubicacion Etario para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return un objeto de tipo PaActUbiEtarioHis que contiene la informacion filtrada
     */
    PaActUbiEtarioHis obtenerPorIdUbiEtarioYValidacion(Long idUbiEtario, Long idPlanValidacionAnterior);
}
