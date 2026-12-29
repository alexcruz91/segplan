package co.gov.sdp.spdd.core.bp.service.bpproyinv.quartz;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import org.apache.commons.io.FileUtils;
import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

import java.io.File;

/**
 * Funcionalidad de eliminacion de archivos utilizados para UCM con Quartz
 *
 * @author Freddy Sabogal
 * @version 1.0 1/11/2023
 */
public class EliminacionArchivosQuartzJob implements Job {

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    private ISessionFacadePA sessionFacadePA;

    @Value("${rutaDocumentoUCM}")
    private String rutaDocumentoUCM;

    @Override
    public void execute(JobExecutionContext context) throws JobExecutionException {
        try {
            spddLogger.mensajeLogger("Eliminacion Archivos QuartzJob-------------------------", NHSPDDConstantes.SEVERIDAD_INFO,
                    EliminacionArchivosQuartzJob.class);
            FileUtils.cleanDirectory(new File(rutaDocumentoUCM));
            // Limpia las solicitudes pendientes de reportes en segundo plano colocando state=3
            sessionFacadePA.actualizarEstadosCleanReporteBackground();
        } catch (Exception e) {
            spddLogger.mensajeLogger(e, NHSPDDConstantes.SEVERIDAD_ERROR, getClass());
        }
    }
}
