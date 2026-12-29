package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiPoliticaHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado al Pa Act Ubi Politica His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
public interface IPaActUbiPoliticaHisServiceRepo extends IOperacionesBasicasFacade<PaActUbiPoliticaHis, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los PaActUbiPoliticaHis por idUbicacion
     * @param idUbicacion            Long que representa el identificador de la ubicacion
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaActUbiPoliticaHis que contiene la informacion filtrada
     */
    List<PaActUbiPoliticaHis> obtenerTodosPaActUbiPoliticaPorIdUbicacionHis(Long idUbicacion, Long idPlanAperturaAnterior);

    /**
     * Metodo que permite registrar una politica
     * @param idProyPolitica Long que representa el identificador del proyecto
     * @param idPaUbicacion  Long que representa el identificador de la ubicacion
     * @return un objeto de tipo PaActUbiPoliticaHis que contiene la informacion filtrada
     */
    PaActUbiPoliticaHis obtenerPorIdProyPoliticaYIdPaUbicacionHis(Long idProyPolitica, Long idPaUbicacion);

    /**
     * Metodo que permite consultar la politica publica de BP
     * @param idProyPolitica Long que representa el identificador del proyecto
     * @return una lista de tipo PaActUbiPoliticaHis que contiene la informacion filtrada
     */
    List<PaActUbiPoliticaHis> consultarPaActUbiPoliticaPorPoliticaHis(Long idProyPolitica);

    /**
     * Metodo que obtiene las politicas historicas por actividad
     * @param idPaActividad Long que representa el identificador de la actividad a filtrar
     * @return una lista de tipo PaActUbiPoliticaHis que contiene la informacion filtrada
     */
    List<PaActUbiPoliticaHis> obtenerTodosPaActUbiPoliticaHisPorIdPaActividad(Long idPaActividad);
}
