package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiEtarioAnuHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado al Pa Act Ubi Etario Anu His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
public interface IPaActUbiEtarioAnuHisServiceRepo
        extends IOperacionesBasicasFacade<PaActUbiEtarioAnuHis, Long>, Serializable {

    /**
     * Metodo que permite obtener las PaActUbiEtarioAnuHis relacionadas a una ubicacion
     * @param idPaUbicacion Long que representa el identificador de la ubicacón
     * @return una lista de objetos de tipo PaActUbiEtarioAnuHis
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiEtarioAnuHis> obtenerAnualizacionPoblacionPorUbicacionHis(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener las PaActUbiEtarioAnuHis por medio de la unicidad de los campos vigencia e idUbiEtario
     * @param vigencia    Short que representa el año o vigencia por la cual se quiere filtrar
     * @param idUbiEtario Long que contiene el id Ubicacion Etario para filtrar la consulta
     * @return un objeto de tipo PaActUbiEtarioAnuHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActUbiEtarioAnuHis obtenerPorVigenciaYIdUbiEtarioHis(Short vigencia, Long idUbiEtario) throws SpddExceptions;

    /**
     * Metodo que permite obtener las PaActUbiEtarioAnuHis por medio del idUbiEtario
     * @param id Long que contiene el id para filtrar la consulta
     * @return un objeto de tipo PaActUbiEtarioAnuHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActUbiEtarioAnuHis obtenerPorIdUbiEtarioHis(Long id) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaActUbiEtarioAnuHis por idUbiEtario
     * @param idUbiEtario            Long que contiene el id Ubicacion Etario para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaActUbiEtarioAnuHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiEtarioAnuHis> obtenerPaActUbiEtarioAnualPorIdUbiEtarioHis(Long idUbiEtario, Long idPlanAperturaAnterior) throws SpddExceptions;

    /**
     * Método que consulta la anualización relacionada al grupo etario por vigencia y versión de seguimiento
     *
     * @param idUbiEtario ID grupo etario a filtrar
     * @param version     ID version seguimiento a filtrar
     * @param vigencia    Vigencia a filtrar
     * @param idPlanAperturaAnterior ID plan validacion a filtrar
     * @return Registro encontrado
     * @throws SpddExceptions excepción general
     */
    PaActUbiEtarioAnuHis obtenerAnualizacionPoblacionPorUbiEtarioVersionVigenciaHis(
            Long idUbiEtario, Long version, Long vigencia, Long idPlanAperturaAnterior) throws SpddExceptions;
}
