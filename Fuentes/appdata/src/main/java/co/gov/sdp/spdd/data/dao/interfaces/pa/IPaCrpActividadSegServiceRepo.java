package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaCrpActividadSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Crp Actividad Seg que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 04/09/2020
 */
public interface IPaCrpActividadSegServiceRepo extends IOperacionesBasicasFacade<PaCrpActividadSeg, Long>, Serializable {

    /**
     * Metodo que me permite obtener todas las PaCrpActividadSeg por el idPaActividad
     * @param idPaActividad Long que representa el identificador de la actividad para filtrar la consulta
     * @return una lista de tipo PaCrpActividadSeg que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaCrpActividadSeg> obtenerTodosPorIdPaCrpActividadSeg(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Por Id Pa Crp Actividad Id Crp
     * @param idPaActividad Long que representa el identificador de la actividad para filtrar la consulta
     * @param idCrp         Long que contiene el id del crp para filtrar la consulta
     * @return un objeto de tipo PaCrpActividadSeg que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaCrpActividadSeg obtenerTodosPorIdPaCrpActividadIdCrp(Long idPaActividad, Long idCrp) throws SpddExceptions;

}
