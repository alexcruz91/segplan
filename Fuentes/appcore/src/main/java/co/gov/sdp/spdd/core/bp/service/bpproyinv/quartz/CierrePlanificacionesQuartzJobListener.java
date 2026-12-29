package co.gov.sdp.spdd.core.bp.service.bpproyinv.quartz;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.quartz.JobListener;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * Clase que contiene los metodos para el cierre automatico de alertas de planificacion
 *
 * @author Freddy Sabogal
 * @version 1.0 29/07/2021
 */
public class CierrePlanificacionesQuartzJobListener implements JobListener {

    @Autowired
    private SPDDLogger spddLogger;

    /**
     * Metodo privado que permite setiar los valores necesarios para el log.
     *
     * @param msgLogger      string que represente el mensaje que tendra el log
     * @param severidadLoger String que representa la severidad del log
     */
    private void mensajeLogger(String msgLogger, String severidadLoger) {
        spddLogger.mensajeLogger(msgLogger, severidadLoger, AlertasQuartzJobListener.class);
    }

    @Override
    public String getName() {
        mensajeLogger("Cierre QuartzJobListener-------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO);
        return "QuartzJobListener";
    }

    @Override
    public void jobToBeExecuted(JobExecutionContext context) {
        mensajeLogger("Cierre QuartzJobListener Entra parte 2--------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO);
        mensajeLogger(String.format("QuartzJobListener: jobToBeExecuted. Job: {%s}, Trigger: {%s}", context.getJobDetail().getKey().getName(), context.getTrigger().getKey().getName()),
                NHSPDDConstantes.SEVERIDAD_INFO);
    }

    @Override
    public void jobExecutionVetoed(JobExecutionContext context) {
        mensajeLogger("Cierre QuartzJobListener--------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO);
        mensajeLogger(String.format("Cierre QuartzJobListener: jobExecutionVetoed. Job: {%s}, Trigger: {%s}", context.getJobDetail().getKey().getName(), context.getTrigger().getKey().getName()),
                NHSPDDConstantes.SEVERIDAD_INFO);
    }

    @Override
    public void jobWasExecuted(JobExecutionContext context, JobExecutionException jobException) {
        mensajeLogger("Cierre QuartzJobListener--------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO);
        mensajeLogger(String.format("CierreQuartzJobListener: jobWasExecuted. Job: {%s}, Trigger: {%s}", context.getJobDetail().getKey().getName(), context.getTrigger().getKey().getName()),
                NHSPDDConstantes.SEVERIDAD_INFO);
    }
}
