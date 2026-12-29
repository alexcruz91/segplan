package co.gov.sdp.spdd;

import co.gov.sdp.spdd.core.bp.service.bpproyinv.quartz.*;
import org.quartz.*;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

import javax.annotation.PostConstruct;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.TimeZone;

/**
 * Clase que contiene los job y quartz para el procesamiento de diferentes funciones
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
@SpringBootApplication
@EntityScan(basePackageClasses = {AppcoreApplication.class})
@EnableScheduling
@ComponentScan(basePackages = {"co.gov.sdp.spdd.data", "co.gov.sdp"})
@EnableAsync
public class AppcoreApplication extends SpringBootServletInitializer {

    public static void main(String[] args) {
        SpringApplication.run(AppcoreApplication.class, args);
    }

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
        return builder.sources(getClass());
    }

    @PostConstruct
    public void init() {

        TimeZone.setDefault(TimeZone.getTimeZone("GMT-5"));
    }

    /**
     * Creacion de job en segundo plano para el procesamiento de UCM
     *
     * @return detalle del job creado para procesamiento con Spring Boot
     */
    @Bean(name = "UCMQuartzJob")
    public JobDetail ucmquartzJob() {
        return JobBuilder.newJob(UCMQuartzJob.class).withIdentity("UCMQuartzJob", "UCMQuartzJobs").storeDurably().build();
    }

    /**
     * Creacion de job en segundo plano para el procesamiento eliminacion archivos para UCM
     *
     * @return detalle del job creado para procesamiento con Spring Boot
     */
    @Bean(name = "EliminacionArchivosQuartzJob")
    public JobDetail eliminacionarchivosquartzJob() {
        return JobBuilder.newJob(EliminacionArchivosQuartzJob.class).withIdentity("EliminacionArchivosQuartzJob", "EliminacionArchivosQuartzJobs").storeDurably().build();
    }

    /**
     * Creacion de job en segundo plano para el procesamiento de SDH
     *
     * @return detalle del job creado para procesamiento con Spring Boot
     */
    @Bean(name = "SDHQuartzJob")
    public JobDetail sdhquartzJob() {
        return JobBuilder.newJob(SDHQuartzJob.class).withIdentity("SDHQuartzJob", "SDHQuartzJobs").storeDurably().build();
    }

    /**
     * Trigger de UCM.
     * La propiedad que indica el tiempo de ejecucion es quartz.tiempo.envio.ucm
     *
     * @param job creado de la funcion ucmquartzJob
     * @return configuracion temportal de ejecucion del job
     */
    @Bean
    public Trigger quartzTriggerUCM(@Qualifier("UCMQuartzJob") JobDetail job) {
        String cron = getPropValues("quartz.tiempo.envio.ucm");

        return TriggerBuilder.newTrigger().forJob(job).withIdentity("UCMQuartzTrigger", "UCMQuartzJobs").withDescription("UCMQuartz trigger").withSchedule(CronScheduleBuilder.cronSchedule(cron)).build();
    }

    /**
     * Trigger de eliminación archivos de carpeta utilizada para UCM.
     * La propiedad que indica el tiempo de ejecucion es quartz.tiempo.eliminacion.archivos
     *
     * @param job creado de la funcion eliminacionArchivos
     * @return configuracion temportal de ejecucion del job
     */
    @Bean
    public Trigger quartzTriggerEliminacionArchivos(@Qualifier("EliminacionArchivosQuartzJob") JobDetail job) {
        String cron = getPropValues("quartz.tiempo.eliminacion.archivos");
        return TriggerBuilder.newTrigger().forJob(job).withIdentity("EliminacionArchivosTrigger", "EliminacionArchivosQuartzJobs").withDescription("UCMQuartz trigger").withSchedule(CronScheduleBuilder.cronSchedule(cron)).build();
    }

    /**
     * Creacion de job en segundo plano para el procesamiento de Alertas
     *
     * @return detalle del job creado para procesamiento con Spring Boot
     */
    @Bean(name = "AlertasQuartzJob")
    public JobDetail quartzJobAlertas() {
        return JobBuilder.newJob(AlertasQuartzJob.class).withIdentity("AlertasQuartzJob", "AlertasQuartzJobs").storeDurably().build();
    }

    /**
     * Creacion de job en segundo plano para el procesamiento de Cierre Planificaciones
     *
     * @return detalle del job creado para procesamiento con Spring Boot
     */
    @Bean(name = "CierrePlanificacionesQuartzJob")
    public JobDetail quartzJobCierrePlanificaciones() {
        return JobBuilder.newJob(CierrePlanificacionesQuartzJob.class).withIdentity("CierrePlanificacionesQuartzJob", "CierrePlanificacionesQuartzJobs").storeDurably().build();
    }

    /**
     * Creacion de job en segundo plano para el procesamiento de Traspaso suma reprogramacion
     *
     * @return detalle del job creado para procesamiento con Spring Boot
     */
    @Bean(name = "TraspasoReproQuartzJob")
    public JobDetail quartzJobTraspasoRepro() {
        return JobBuilder.newJob(TraspasoReproQuartzJob.class).withIdentity("TraspasoReproQuartzJob", "TraspasoReproQuartzJobs").storeDurably().build();
    }

    /**
     * Creacion de job en segundo plano para el procesamiento de Actualización tablas de reportes entidad/sector
     *
     * @return detalle del job creado para procesamiento con Spring Boot
     */
    @Bean(name = "UpdateTablasReportesQuartzJob")
    public JobDetail quartzJobUpdateTablasReportes() {
        return JobBuilder.newJob(UpdateTablasReportesQuartzJob.class).withIdentity("UpdateTablasReportesQuartzJob", "UpdateTablasReportesQuartzJobs").storeDurably().build();
    }

    /**
     * Creacion de job en segundo plano para el procesamiento de envio de correos para notificaciones pendientes
     *
     * @return detalle del job creado para procesamiento con Spring Boot
     */
    @Bean(name = "CorreosNotificacionesPendientesQuartzJob")
    public JobDetail quartzJobCorreosNotificacionesPendientes() {
        return JobBuilder.newJob(CorreosNotificacionesPendientesQuartzJob.class).withIdentity("CorreosNotificacionesPendientesQuartzJob", "CorreosNotificacionesPendientesQuartzJobs").storeDurably().build();
    }

    /**
     * Trigger de SDH.
     * La propiedad que indica el tiempo de ejecucion es quartz.tiempo.envio.sdh
     *
     * @param job creado de la funcion sdhquartzJob
     * @return configuracion temportal de ejecucion del job
     */
    @Bean
    public Trigger quartzTriggerSDH(@Qualifier("SDHQuartzJob") JobDetail job) {
        String cron = getPropValues("quartz.tiempo.envio.sdh");

        return TriggerBuilder.newTrigger().forJob(job).withIdentity("SDHQuartzTrigger", "SDHQuartzJobs").withDescription("SDHQuartz trigger").withSchedule(CronScheduleBuilder.cronSchedule(cron)).build();
    }

    /**
     * Trigger de Alertas.
     * La propiedad que indica el tiempo de ejecucion es quartz.tiempo.envio.alertas
     *
     * @param job creado de la funcion quartzJobAlertas
     * @return configuracion temportal de ejecucion del job
     */
    @Bean
    public Trigger quartzTriggerAlertas(@Qualifier("AlertasQuartzJob") JobDetail job) {
        String cron = getPropValues("quartz.tiempo.envio.alertas");

        return TriggerBuilder.newTrigger().forJob(job).withIdentity("AlertasQuartzTrigger", "AlertasQuartzJobs").withDescription("AlertasQuartz trigger").withSchedule(CronScheduleBuilder.cronSchedule(cron)).build();
    }

    /**
     * Trigger de cierres.
     * La propiedad que indica el tiempo de ejecucion es quartz.tiempo.cierre.planificaciones
     *
     * @param job creado de la funcion quartzJobCierrePlanificaciones
     * @return configuracion temportal de ejecucion del job
     */
    @Bean
    public Trigger quartzTriggerCierrePlanificaciones(@Qualifier("CierrePlanificacionesQuartzJob") JobDetail job) {
        String cron = getPropValues("quartz.tiempo.cierre.planificaciones");

        return TriggerBuilder.newTrigger().forJob(job).withIdentity("CierrePlanificacionesQuartzTrigger", "CierrePlanificacionesQuartzJobs").withDescription("CierrePlanificacionesQuartz trigger").withSchedule(CronScheduleBuilder.cronSchedule(cron)).build();
    }

    /**
     * Trigger de suma reprogramacion.
     * La propiedad que indica el tiempo de ejecucion es quartz.tiempo.suma.reprogramacion
     *
     * @param job creado de la funcion quartzJobTraspasoRepro
     * @return configuracion temportal de ejecucion del job
     */
    @Bean
    public Trigger quartzTriggerTraspasoRepro(@Qualifier("TraspasoReproQuartzJob") JobDetail job) {
        String cron = getPropValues("quartz.tiempo.suma.reprogramacion");

        return TriggerBuilder.newTrigger().forJob(job).withIdentity("TraspasoReproQuartzTrigger", "TraspasoReproQuartzJobs").withDescription("TraspasoReproQuartz trigger").withSchedule(CronScheduleBuilder.cronSchedule(cron)).build();
    }

    /**
     * Trigger de UpdateTablasReportes
     * La propiedad que indica el tiempo de ejecucion es quartz.tiempo.update.tablas.reportes
     *
     * @param job creado de la funcion quartzJobUpdateTablasReportes
     * @return configuracion temportal de ejecucion del job
     */
    @Bean
    public Trigger quartzTriggerUpdateTablasReportes(@Qualifier("UpdateTablasReportesQuartzJob") JobDetail job) {
        String cron = getPropValues("quartz.tiempo.update.tablas.reportes");

        return TriggerBuilder.newTrigger().forJob(job).withIdentity("UpdateTablasReportesQuartzTrigger", "UpdateTablasReportesQuartzJobs").withDescription("UpdateTablasReportesQuartz trigger").withSchedule(CronScheduleBuilder.cronSchedule(cron)).build();
    }

    /**
     * Trigger de envio de correo para notificaciones pendientes
     * La propiedad que indica el tiempo de ejecucion es quartz.tiempo.notificaciones.pendientes
     *
     * @param job creado de la funcion quartzJobCorreosNotificacionesPendientes
     * @return configuracion temportal de ejecucion del job
     */
    @Bean
    public Trigger quartzTriggerCorreosNotificacionesPendientes(@Qualifier("CorreosNotificacionesPendientesQuartzJob") JobDetail job) {
        String cron = getPropValues("quartz.tiempo.notificaciones.pendientes");

        return TriggerBuilder.newTrigger().forJob(job).withIdentity("CorreosNotificacionesPendientesQuartzTrigger", "CorreosNotificacionesPendientesQuartzJobs").withDescription("CorreosNotificacionesPendientesQuartz trigger").withSchedule(CronScheduleBuilder.cronSchedule(cron)).build();
    }

    final Properties prop = new Properties();

    /**
     * Constructor
     */
    public AppcoreApplication() {
        InputStream in = getClass().getResourceAsStream("/application.properties");
        try {
            prop.load(in);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Funcion para obtener los valores de las propiedades
     *
     * @param propertyName String que contiene los nombres de las propiedades
     * @return String que retorna el valor de la propiedad
     */
    public String getPropValues(String propertyName) {
        return prop.getProperty(propertyName);
    }

}
