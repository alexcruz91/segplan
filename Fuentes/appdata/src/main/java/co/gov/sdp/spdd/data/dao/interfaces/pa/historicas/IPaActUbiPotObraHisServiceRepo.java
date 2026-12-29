package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiPotObraHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado al Pa Act Ubi Pot Obra His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
public interface IPaActUbiPotObraHisServiceRepo extends IOperacionesBasicasFacade<PaActUbiPotObraHis, Long>, Serializable {

    /**
     * Metodo que permite obtener el PaActUbiPotObraHis por idNivel
     * @param idNivel Long que contiene el id Nivel para filtrar la consulta
     * @return una lista de tipo PaActUbiPotObraHis que contiene la informacion filtrada
     */
    List<PaActUbiPotObraHis> obtenerPorIdNivelHis(Long idNivel);

    /**
     * Metodo que permite obtener el PaActUbiPotObraHis por idPaUbicacion
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para realizar la consulta
     * @param idPiObraPot   Long que representa el primary key de la relación entre la obra POT y el proyecto de inversión
     * @return un objeto de tipo PaActUbiPotObraHis que contiene la informacion filtrada
     */
    PaActUbiPotObraHis obtenerPorIdPaUbicacionHis(Long idPaUbicacion, Long idPiObraPot);

    /**
     * Metodo que permite obtener el PaActUbiPotObraHis por idPaUbicacion
     * @param idPaUbicacion          Long que contiene el id Pa Ubicacion para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaActUbiPotObraHis que contiene la informacion filtrada
     */
    List<PaActUbiPotObraHis> obtenerPorIdPaActUbicacionHis(Long idPaUbicacion, Long idPlanAperturaAnterior);

    /**
     * Metodo que permite obtener una lista PaActUbiPotObraHis asociados a una actividad
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return una lista de tipo PaActUbiPotObraHis que contiene la informacion filtrada
     */
    List<PaActUbiPotObraHis> obtenerTodosPorIdPaActividadHis(Long idPaActividad);

    /**
     * Metodo que permite consultar Pa Act Ubi Pot Obra Por Id Pi Obra Pot His
     * @param idPiObraPot Long que representa el primary key de la relación entre la obra POT y el proyecto de inversión
     * @return una lista de tipo PaActUbiPotObraHis que contiene la informacion filtrada
     */
    List<PaActUbiPotObraHis> consultarPaActUbiPotObraPorIdPiObraPotHis(Long idPiObraPot);
}
