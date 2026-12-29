package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiDesagAnuaHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado al Pa Act Ubi Desag Anua His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 09/02/2021
 */
public interface IPaActUbiDesagAnuaHisServiceRepo
        extends IOperacionesBasicasFacade<PaActUbiDesagAnuaHis, Long>, Serializable {

    /**
     * Metodo que permite obtener Todos Pa Act Ubi Desagrega Anua Por Id Pa Ubicacion Y Vigencia Origen His
     * @param idPaUbicacion          Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @param vigOrigen              Long que representa la vigencia origen, es decir la vigencia seleccionada en el filtro principal
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaActUbiDesagAnuaHis que contiene la informacion filtrada
     */
    List<PaActUbiDesagAnuaHis> obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionYVigOrigenHis(
            Long idPaUbicacion, Long vigOrigen, Long idPlanAperturaAnterior);

    /**
     * Método que obtiene las desagregaciones por ubicacion y plan apertura sin importar vigencia origen
     * @param idPaUbicacion          Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @param idPlanAperturaAnterior Long que representa el ID plan apertura anterior
     * @return una lista de tipo PaActUbiDesagAnuaHis de desagregaciones
     */
    List<PaActUbiDesagAnuaHis> obtenerTodosPaActUbiDesagregaAnuaPorIdPaUbicacionHis(Long idPaUbicacion, Long idPlanAperturaAnterior);
}
