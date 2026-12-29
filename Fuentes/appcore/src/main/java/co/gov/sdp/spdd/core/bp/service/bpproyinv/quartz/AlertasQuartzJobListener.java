package co.gov.sdp.spdd.core.bp.service.bpproyinv.quartz;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.quartz.JobListener;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * Clase que contiene los metodos para el envio automatico de alertas de planificacion
 *
 * @author Freddy Sabogal
 * @version 1.0 31/05/2021
 */
public class AlertasQuartzJobListener implements JobListener {

    @Autowired
    private SPDDLogger spddLogger;

    /**
     * Metodo para el logueo del mensaje
     *
     * @param msgLogger      String que contiene el mensaje de logueo
     * @param severidadLoger String que contiene la severidad del logueo
     */
    private void mensajeLogger(String msgLogger, String severidadLoger) {
        spddLogger.mensajeLogger(msgLogger, severidadLoger, AlertasQuartzJobListener.class);
    }


    @Override
    public String getName() {
        mensajeLogger("Alertas QuartzJobListener-------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO);
        return "QuartzJobListener";
    }

    @Override
    public void jobToBeExecuted(JobExecutionContext context) {
        mensajeLogger("Alertas QuartzJobListener Entra parte 2--------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO);
        mensajeLogger(String.format("QuartzJobListener: jobToBeExecuted. Job: {%s}, Trigger: {%s}", context.getJobDetail().getKey().getName(), context.getTrigger().getKey().getName()),
                NHSPDDConstantes.SEVERIDAD_INFO);
    }

    @Override
    public void jobExecutionVetoed(JobExecutionContext context) {
        mensajeLogger("Alertas QuartzJobListener--------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO);
        mensajeLogger(String.format("Alertas QuartzJobListener: jobExecutionVetoed. Job: {%s}, Trigger: {%s}", context.getJobDetail().getKey().getName(), context.getTrigger().getKey().getName()),
                NHSPDDConstantes.SEVERIDAD_INFO);
    }

    @Override
    public void jobWasExecuted(JobExecutionContext context, JobExecutionException jobException) {
        mensajeLogger("Alertas QuartzJobListener--------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO);
        mensajeLogger(String.format("AlertasQuartzJobListener: jobWasExecuted. Job: {%s}, Trigger: {%s}", context.getJobDetail().getKey().getName(), context.getTrigger().getKey().getName()),
                NHSPDDConstantes.SEVERIDAD_INFO);
    }
}
