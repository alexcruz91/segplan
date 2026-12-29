package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiSegPobDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiSegPobHisDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiSegPobHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado al Pa Act Ubi Seg Pob His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
public interface IPaActUbiSegPobHisServiceRepo extends IOperacionesBasicasFacade<PaActUbiSegPobHis, Long>, Serializable {

    /**
     * Metodo que permite filtrar por algun campo en especifico
     * @param paActUbiSegPobDTO objeto de tipo paActUbiSegPobDTO con la informacion para filtrar u ordenar
     * @param inicio            long que indica la pagina
     * @param limite            Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     */
    FiltroDTO obtenerPorFiltroHis(PaActUbiSegPobDTO paActUbiSegPobDTO, Long inicio, Integer limite);

    /**
     * Metodo que permite consultar Pa Act Ubi Seg Pob Por Id Pa Ubicacion His
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @return una lista de tipo PaActUbiSegPobHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiSegPobHis> consultarPaActUbiSegPobPorIdPaUbicacionHis(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Pa Act Ubi Seg Pob Por Pa Ubicacion Ubi Etario Fecha Reporte His
     * @param idPaUbicacion   Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @param idUbiEtario     Long que contiene el id Ubicacion Etario para filtrar la consulta
     * @param idPlanificacion Long que contiene el id de la planificacion para filtrar la consulta
     * @return una lista de tipo PaActUbiSegPobHis que contiene la informacion filtrada
     */
    List<PaActUbiSegPobHis> consultarPaActUbiSegPobPorPaUbicacionUbiEtarioFechaReporteHis(Long idPaUbicacion, Long idUbiEtario, Long idPlanificacion);

}
