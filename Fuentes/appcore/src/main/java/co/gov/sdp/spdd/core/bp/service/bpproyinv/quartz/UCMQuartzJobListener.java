package co.gov.sdp.spdd.core.bp.service.bpproyinv.quartz;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.quartz.JobListener;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * Clase que contiene los metodos para la administracion de archivos UCM con con Quartz automatizados
 *
 * @author Alexander Chiran
 * @version 1.0 16/05/2021
 */
public class UCMQuartzJobListener implements JobListener {

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    /**
     * Metodo privado que permite setiar los valores necesarios para el log.
     *
     * @param msgLogger      string que represente el mensaje que tendra el log
     * @param severidadLoger String que representa la severidad del log
     */
    private void mensajeLogger(String msgLogger, String severidadLoger) {
        spddLogger.mensajeLogger(msgLogger, severidadLoger, UCMQuartzJobListener.class);
    }


    @Override
    public String getName() {
        mensajeLogger("UCM QuartzJobListener-------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO);
        return "QuartzJobListener";
    }

    @Override
    public void jobToBeExecuted(JobExecutionContext context) {
        mensajeLogger("UCM QuartzJobListener Entra parte 2--------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO);
        mensajeLogger(String.format("QuartzJobListener: jobToBeExecuted. Job: {%s}, Trigger: {%s}", context.getJobDetail().getKey().getName(), context.getTrigger().getKey().getName()),
                NHSPDDConstantes.SEVERIDAD_INFO);
    }

    @Override
    public void jobExecutionVetoed(JobExecutionContext context) {
        mensajeLogger("UCM QuartzJobListener--------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO);
        mensajeLogger(String.format("UCM QuartzJobListener: jobExecutionVetoed. Job: {%s}, Trigger: {%s}", context.getJobDetail().getKey().getName(), context.getTrigger().getKey().getName()),
                NHSPDDConstantes.SEVERIDAD_INFO);
    }

    @Override
    public void jobWasExecuted(JobExecutionContext context, JobExecutionException jobException) {
        mensajeLogger("UCM QuartzJobListener--------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO);
        mensajeLogger(String.format("UCMQuartzJobListener: jobWasExecuted. Job: {%s}, Trigger: {%s}", context.getJobDetail().getKey().getName(), context.getTrigger().getKey().getName()),
                NHSPDDConstantes.SEVERIDAD_INFO);
    }
}
