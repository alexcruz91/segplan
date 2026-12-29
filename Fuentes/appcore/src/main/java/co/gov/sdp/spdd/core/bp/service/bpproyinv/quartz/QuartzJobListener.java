package co.gov.sdp.spdd.core.bp.service.bpproyinv.quartz;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.quartz.JobListener;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * Clase que permite administrar los metodos para QuartzJobListener
 *
 * @author Richard Costa
 * @version 1.0 18/06/2021
 */
public class QuartzJobListener implements JobListener {

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;


    @Override
    public String getName() {
        spddLogger.mensajeLogger("QuartzJobListener-------------------------------------",
                NHSPDDConstantes.SEVERIDAD_INFO, QuartzJobListener.class);
        return "QuartzJobListener";
    }

    @Override
    public void jobToBeExecuted(JobExecutionContext context) {
        spddLogger.mensajeLogger("QuartzJobListener Entra parte 2--------------------------------------",
                NHSPDDConstantes.SEVERIDAD_INFO, QuartzJobListener.class);
        spddLogger.mensajeLogger(String.format("QuartzJobListener: jobToBeExecuted. Job: {%s}, Trigger: {%s}", context.getJobDetail().getKey().getName(), context.getTrigger().getKey().getName()),
                NHSPDDConstantes.SEVERIDAD_INFO, QuartzJobListener.class);
    }

    @Override
    public void jobExecutionVetoed(JobExecutionContext context) {
        spddLogger.mensajeLogger("QuartzJobListener--------------------------------------",
                NHSPDDConstantes.SEVERIDAD_INFO, QuartzJobListener.class);
        spddLogger.mensajeLogger(String.format("QuartzJobListener: jobExecutionVetoed. Job: {%s}, Trigger: {%s}", context.getJobDetail().getKey().getName(), context.getTrigger().getKey().getName()),
                NHSPDDConstantes.SEVERIDAD_INFO, QuartzJobListener.class);
    }

    @Override
    public void jobWasExecuted(JobExecutionContext context, JobExecutionException jobException) {
        spddLogger.mensajeLogger("QuartzJobListener--------------------------------------",
                NHSPDDConstantes.SEVERIDAD_INFO, QuartzJobListener.class);
        spddLogger.mensajeLogger(String.format("QuartzJobListener: jobWasExecuted. Job: {%s}, Trigger: {%s}", context.getJobDetail().getKey().getName(), context.getTrigger().getKey().getName()),
                NHSPDDConstantes.SEVERIDAD_INFO, QuartzJobListener.class);
    }

}
