package co.gov.sdp.spdd.core.bp.service.bpproyinv.quartz;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.quartz.JobListener;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * Listener para el quartz que pasa la información de Seguimiento a reprogramación para ubicacion, indicadores y cronograma
 *
 * @author Freddy Sabogal
 * @version 1.0 21/03/2022
 */
public class TraspasoReproQuartzJobListener implements JobListener {

    @Autowired
    private SPDDLogger spddLogger;

    /**
     * Metodo privado que permite setiar los valores necesarios para el log.
     *
     * @param msgLogger      String que represente el mensaje que tendra el log
     * @param severidadLoger String que representa la severidad del log
     */
    private void mensajeLogger(String msgLogger, String severidadLoger) {
        spddLogger.mensajeLogger(msgLogger, severidadLoger, AlertasQuartzJobListener.class);
    }


    @Override
    public String getName() {
        mensajeLogger("Suma Reprogramacion QuartzJobListener-------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO);
        return "QuartzJobListener";
    }

    @Override
    public void jobToBeExecuted(JobExecutionContext context) {
        mensajeLogger("Suma Reprogramacion QuartzJobListener Entra parte 2--------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO);
        mensajeLogger(String.format("QuartzJobListener: jobToBeExecuted. Job: {%s}, Trigger: {%s}", context.getJobDetail().getKey().getName(), context.getTrigger().getKey().getName()),
                NHSPDDConstantes.SEVERIDAD_INFO);
    }

    @Override
    public void jobExecutionVetoed(JobExecutionContext context) {
        mensajeLogger("Suma Reprogramacion QuartzJobListener--------------------------------------", NHSPDDConstantes.SEVERIDAD_DEBUG);
        mensajeLogger(String.format("Suma Reprogramacion QuartzJobListener: jobExecutionVetoed. Job: {%s}, Trigger: {%s}", context.getJobDetail().getKey().getName(), context.getTrigger().getKey().getName()),
                NHSPDDConstantes.SEVERIDAD_INFO);
    }

    @Override
    public void jobWasExecuted(JobExecutionContext context, JobExecutionException jobException) {
        mensajeLogger("Suma Reprogramacion QuartzJobListener--------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO);
        mensajeLogger(String.format("SumaReproQuartzJobListener: jobWasExecuted. Job: {%s}, Trigger: {%s}", context.getJobDetail().getKey().getName(), context.getTrigger().getKey().getName()),
                NHSPDDConstantes.SEVERIDAD_INFO);
    }
}
