package co.gov.sdp.spdd.data.dao.interfaces.pa;

import co.gov.sdp.spdd.data.model.pa.ReporteSector;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;

/**
 * Interface relacionada a ReporteSector que contiene la declaración
 * de métodos para ser implementados y por posteriormente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 06/05/2022
 */
public interface IReporteSectorServiceRepo extends IOperacionesBasicasFacade<ReporteSector, String>, Serializable {

    /**
     * Metodo que elimina todos los registros de ReporteSector
     */
    void eliminarTodos();
}
