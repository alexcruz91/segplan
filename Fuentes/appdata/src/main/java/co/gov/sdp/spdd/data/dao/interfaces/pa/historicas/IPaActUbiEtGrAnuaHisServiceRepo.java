package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiEtGrAnuaHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado al Pa Act Ubi EtGr Anua His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
public interface IPaActUbiEtGrAnuaHisServiceRepo
        extends IOperacionesBasicasFacade<PaActUbiEtGrAnuaHis, Long>, Serializable {

    /**
     * Metodo que permite obtener PaActUbiEtGrAnuaHis relacionada a una ubicacion
     * @param idPaUbicacion Long que representa el identificador de la ubicacion
     * @return una lista de objetos de tipo PaActUbiEtGrAnuaHis
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiEtGrAnuaHis> obtenerAnualidadGrupoPorUbicaciónHis(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener Por Id Et Grupo Y Vigencia His
     * @param idEtGrupo Long que contiene el id etario del grupo para filtrar la consulta
     * @param vigencia  Long que representa el año o vigencia por la cual se quiere filtrar
     * @return un objeto de tipo PaActUbiEtGrAnuaHis que contiene la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActUbiEtGrAnuaHis obtenerPorIdEtGrupoYVigenciaHis(Long idEtGrupo, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos PaActUbiEtGrAnuaHis por idEtGrupo
     * @param idEtGrupo              Long que contiene el id etario del grupo para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaActUbiEtGrAnuaHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiEtGrAnuaHis> obtenerTodosPaActUbiEtGrAnualPorIdEtGrupoHis(Long idEtGrupo, Long idPlanAperturaAnterior) throws SpddExceptions;

}
