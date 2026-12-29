package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaActUbiEtarioAnual;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Act Ubi Etario Anual que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 18/08/2020
 */
public interface IPaActUbiEtarioAnualServiceRepo
        extends IOperacionesBasicasFacade<PaActUbiEtarioAnual, Long>, Serializable {

    /**
     * Metodo que permite obtener las PaActUbiEtarioAnual relacionadas a una ubicacion
     * @param idPaUbicacion Long que representa el identificador de la ubicacón
     * @return una lista de objetos de tipo PaActUbiEtarioAnual
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiEtarioAnual> obtenerAnualizacionPoblacionPorUbicacion(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener las PaActUbiEtarioAnual por medio de la unicidad de los campos vigencia e idUbiEtario
     * @param vigencia    Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idUbiEtario Long que contiene el id Ubicacion Etario para filtrar la consulta
     * @return un objeto de tipo PaActUbiEtarioAnual que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActUbiEtarioAnual obtenerPorVigenciaYIdUbiEtario(Short vigencia, Long idUbiEtario) throws SpddExceptions;

    /**
     * Metodo que permite obtener las PaActUbiEtarioAnual por medio del idUbiEtario
     * @param id Long que contiene el id para filtrar la consulta
     * @return un objeto de tipo PaActUbiEtarioAnual que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActUbiEtarioAnual obtenerPorIdUbiEtario(Long id) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaActUbiEtarioAnual por idUbiEtario
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar la consulta
     * @return una lista de tipo PaActUbiEtarioAnual que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiEtarioAnual> obtenerPaActUbiEtarioAnualPorIdUbiEtario(Long idUbiEtario) throws SpddExceptions;
}
