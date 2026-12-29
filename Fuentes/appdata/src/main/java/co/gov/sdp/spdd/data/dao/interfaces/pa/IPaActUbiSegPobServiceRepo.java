package co.gov.sdp.spdd.data.dao.interfaces.pa;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiSegPobDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaActUbiSegPob;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a Pa Act Ubi Seg Pob que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 13/01/2021
 */
public interface IPaActUbiSegPobServiceRepo extends IOperacionesBasicasFacade<PaActUbiSegPob, Long>, Serializable {

    /**
     * Metodo que permite filtrar por algun campo en especifico
     * @param paActUbiSegPobDTO objeto de tipo paActUbiSegPobDTO con la informacion para filtrar u ordenar
     * @param inicio            long que indica la pagina
     * @param limite            Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     */
    FiltroDTO obtenerPorFiltro(PaActUbiSegPobDTO paActUbiSegPobDTO, Long inicio, Integer limite);

    /**
     * Metodo que permite consultar Pa Act Ubi Seg Pob Por Id Pa Ubicacion
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @return una lista de tipo PaActUbiSegPob que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiSegPob> consultarPaActUbiSegPobPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Pa Act Ubi Seg Pob Por Pa Ubicacion Ubi Etario Fecha Reporte
     * @param idPaUbicacion   Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @param idUbiEtario     Long que contiene el id Ubicacion Etario para filtrar la consulta
     * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
     * @return una lista de tipo PaActUbiSegPob que contiene la informacion filtrada
     */
    List<PaActUbiSegPob> consultarPaActUbiSegPobPorPaUbicacionUbiEtarioFechaReporte(Long idPaUbicacion, Long idUbiEtario, Long idPlanificacion);

    /**
     * Metodo que permite obtener el seguimiento de población asociado a la ubicación, planificación y grupo etario
     * @param idUbicacion     Long que representa el ID de la ubicación asociada
     * @param idPlanificacion Long que representa el ID de la planificacion asociada
     * @param idUbiEtario     Long que representa el ID ubi etario asociado
     */
    void eliminarPorIdUbicacionPlanificacionYUbiEtario(Long idUbicacion, Long idPlanificacion, Long idUbiEtario);

    /**
     * Metodo que obtiene el max(version)
     * @param idUbiEtario Long que representa el ID ubietario a buscar
     * @return un Long con el maximo obtenido
     */
    Long obtenerMaxVersionUbiEtarioSeg(Long idUbiEtario);

    /**
     * Metodo que obtiene el max(version)
     * @param idEtGrupo Long que representa el ID ubietgrupo a buscar
     * @return un Long con el maximo obtenido
     */
    Long obtenerMaxVersionUbiEtaGrupoSeg(Long idEtGrupo);

    /**
     * Método que consulta los seguimientos de un grupo etario
     *
     * @param idUbiEtario ID grupo etario a filtrar
     * @return resultados obtenidos de SEG POBLACION
     */
    List<PaActUbiSegPob> consultarPaActUbiSegPobPorIdUbiEtario(Long idUbiEtario);

    /**
     * Consulta la lista de seguimientos de la población por proyecto de inversión ordenados del mas reciente al mas antiguo
     *
     * @param idPoblacion     ID poblacion BP a filtrar
     * @param idProyInversion ID proyecto inversion a filtrar
     * @return resultados obtenidos
     */
    List<PaActUbiSegPob> consultarSeguimientoPoblacionBP(Long idPoblacion, Long idProyInversion);
}
