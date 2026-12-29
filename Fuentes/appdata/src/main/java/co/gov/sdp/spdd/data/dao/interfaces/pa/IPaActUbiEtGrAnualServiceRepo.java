package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaActUbiEtGrAnual;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Act Ubi EtGr Anual que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 18/08/2020
 */
public interface IPaActUbiEtGrAnualServiceRepo
        extends IOperacionesBasicasFacade<PaActUbiEtGrAnual, Long>, Serializable {

    /**
     * Metodo que permite obtener PaActUbiEtGrAnual relacionada a una ubicación
     * @param idPaUbicacion Long que representa el identificador de la ubicación
     * @return una lista de objetos de tipo PaActUbiEtGrAnual
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiEtGrAnual> obtenerAnualidadGrupoPorUbicacion(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener Por Id Et Grupo Y Vigencia
     * @param idEtGrupo Long que contiene el id etario del grupo para filtrar la consulta
     * @param vigencia  Long que representa el año o vigencia por la cual se quiere filtrar
     * @return un objeto de tipo PaActUbiEtGrAnual que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActUbiEtGrAnual obtenerPorIdEtGrupoYVigencia(Long idEtGrupo, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos PaActUbiEtGrAnual por idEtGrupo
     * @param idEtGrupo Long que contiene el id etario del grupo para filtrar la consulta
     * @return una lista de tipo PaActUbiEtGrAnual que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiEtGrAnual> obtenerTodosPaActUbiEtGrAnualPorIdEtGrupo(Long idEtGrupo) throws SpddExceptions;

}
