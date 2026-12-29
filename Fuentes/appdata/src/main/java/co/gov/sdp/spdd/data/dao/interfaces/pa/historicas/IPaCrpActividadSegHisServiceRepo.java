package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaCrpActividadSegHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado al Pa Crp Actividad Seg His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
public interface IPaCrpActividadSegHisServiceRepo
        extends IOperacionesBasicasFacade<PaCrpActividadSegHis, Long>, Serializable {

    /**
     * Metodo que me permite obtener todas las PaCrpActividadSegHis por el idPaActividad
     * @param idPaActividad Long que contiene el identificador de la actividad asociada para filtrar la consulta
     * @return una lista de tipo PaCrpActividadSegHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaCrpActividadSegHis> obtenerTodosPorIdPaCrpActividadSegHis(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Por Id Pa Crp Actividad Id Crp His
     * @param idPaActividad            Long que contiene el identificador de la actividad asociada para filtrar la consulta
     * @param idCrp                    Long que contiene el id del crp para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un objeto de tipo PaCrpActividadSegHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaCrpActividadSegHis obtenerTodosPorIdPaCrpActividadIdCrpHis(Long idPaActividad, Long idCrp, Long idPlanValidacionAnterior) throws SpddExceptions;

}
