package co.gov.sdp.spdd.data.dao.interfaces.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.ReportesBackground;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;

/**
 * Interface de service repo que esta relacionado a ReportesBackground que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author Freddy Sabogal
 * @version 1.0 25/11/2024
 */
public interface IReportesBackgroundServiceRepo extends IOperacionesBasicasFacade<ReportesBackground, Long>, Serializable {
    /**
     * Actualiza en base de datos las solicitudes pendientes y las pasa a estado 3
     */
    void actualizarEstadosCleanReporteBackground();

    /**
     * Consulta si existe una solicitud de reporte en segundo plano en proceso
     *
     * @param usuarioDestinatario Usuario que realiza la solicitud, es null si es admin afs
     * @param filtrosUtilizados   string con filtros utilizados
     * @return true si existe una solicitud en estado 1 con el usuario y filtros solicitados
     */
    boolean existeSolicitudEnProcesoReporteBackground(String usuarioDestinatario, String filtrosUtilizados);
}
