package co.gov.sdp.spdd.data.batch.fichaebibatch.job;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.core.step.tasklet.TaskletStep;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import co.gov.sdp.spdd.data.batch.fichaebibatch.item.BpProyInversionItemProcessor;
import co.gov.sdp.spdd.data.batch.fichaebibatch.item.BpProyInvresionItemReader;
import co.gov.sdp.spdd.data.batch.fichaebibatch.item.BpProyectoInversionItemWriter;
import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;

/**
 * Clase que representa la configuracion para Job Batch
 *
 * @author Nicolas Zuluaga
 * @version 1.0 20/08/2020
 */
//@Configuration
//@EnableAutoConfiguration
//@EnableBatchProcessing
public class JobBatchConfiguration {

    @Autowired
    private JobBuilderFactory jobBuilderFactory;

    @Autowired
    private StepBuilderFactory stepBuilderFactory;

    /**
     * Metodo que permite imprimir los idProyInversion
     * @return un objeto de tipo BpProyInvresionItemReader
     */
    @Bean
    public BpProyInvresionItemReader reader() {
        return new BpProyInvresionItemReader();
    }

    /**
     * Metodo que permite procesar los idProyInversion
     * @return un objeto de tipo BpProyInversionItemProcessor
     */
    @Bean
    public BpProyInversionItemProcessor processor() {
        return new BpProyInversionItemProcessor();
    }

    /**
     * Metodo que permite escribir los idProyInversion
     * @return un objeto de tipo BpProyectoInversionItemWriter
     */
    @Bean
    public BpProyectoInversionItemWriter writer() {
        return new BpProyectoInversionItemWriter();
    }

//    @Bean
//    public CreditCardJobExecutionListener jobExecutionListener() {
//        return new CreditCardJobExecutionListener();
//    }
//
//    @Bean
//    public CreditCardIItemReaderListener readerListener() {
//        return new CreditCardIItemReaderListener();
//    }
//
//    @Bean
//    public CreditCardItemProcessListener creditCardItemProcessListener() {
//        return new CreditCardItemProcessListener();
//    }
//
//    @Bean
//    public CreditCardIItemWriterListener writerListener() {
//        return new CreditCardIItemWriterListener();
//    }

    /**
     * Trabajo de configuracion
     * @param step paso a ejecutar
     * @return objeto de tipo Job
     */
    @Bean
    public Job job(Step step) {
        Job job = jobBuilderFactory.get("job")
                .flow(step)
                .end()
                .build();
        return job;
    }

    /**
     * Declarador de pasos
     * @param reader    lector
     * @param writer    escritor
     * @param processor proceso
     * @return step que indica el paso a seguir
     */
    @Bean
    public Step step(BpProyInvresionItemReader reader,
                     BpProyectoInversionItemWriter writer,
                     BpProyInversionItemProcessor processor
    ) {

        TaskletStep step = stepBuilderFactory.get("step")
                .<BpProyectoInversion, BpProyectoInversion>chunk(5)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
        return step;
    }

}
