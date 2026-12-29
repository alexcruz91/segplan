package co.gov.sdp.spdd.core.bp.service.bpproyinv.quartz;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.quartz.JobListener;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * Listener para el proceso automático que actualiza las tablas de entidades/sectores para reportes
 *
 * @author Freddy Sabogal
 * @version 1.0 06/05/2022
 */
public class UpdateTablasReportesQuartzJobListener implements JobListener {

    @Autowired
    private SPDDLogger spddLogger;

    /**
     * Metodo privado que permite setiar los valores necesarios para el log.
     *
     * @param msgLogger      String que represente el mensaje que tendra el log
     */
    private void mensajeLogger(String msgLogger) {
        spddLogger.mensajeLogger(msgLogger, NHSPDDConstantes.SEVERIDAD_INFO, AlertasQuartzJobListener.class);
    }


    @Override
    public String getName() {
        mensajeLogger("UpdateTablas QuartzJobListener-------------------------------------");
        return "QuartzJobListener";
    }

    @Override
    public void jobToBeExecuted(JobExecutionContext context) {
        mensajeLogger("UpdateTablas QuartzJobListener Entra parte 2--------------------------------------");
        mensajeLogger(String.format("QuartzJobListener: jobToBeExecuted. Job: {%s}, Trigger: {%s}", context.getJobDetail().getKey().getName(), context.getTrigger().getKey().getName())
        );
    }

    @Override
    public void jobExecutionVetoed(JobExecutionContext context) {
        mensajeLogger("UpdateTablas QuartzJobListener--------------------------------------");
        mensajeLogger(String.format("Cierre QuartzJobListener: jobExecutionVetoed. Job: {%s}, Trigger: {%s}", context.getJobDetail().getKey().getName(), context.getTrigger().getKey().getName())
        );
    }

    @Override
    public void jobWasExecuted(JobExecutionContext context, JobExecutionException jobException) {
        mensajeLogger("UpdateTablas QuartzJobListener--------------------------------------");
        mensajeLogger(String.format("CierreQuartzJobListener: jobWasExecuted. Job: {%s}, Trigger: {%s}", context.getJobDetail().getKey().getName(), context.getTrigger().getKey().getName())
        );
    }
}
