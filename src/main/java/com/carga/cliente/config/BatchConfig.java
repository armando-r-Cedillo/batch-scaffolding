package com.carga.cliente.config;

import com.carga.cliente.model.Persona;
import com.carga.cliente.processor.PersonaProcessor;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.Chunk;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.FileSystemResource;

import java.nio.file.Path;
import java.nio.file.Paths;

@Configuration
public class BatchConfig {

    private Log logger = LogFactory.getLog(getClass());
    @Bean
    public FlatFileItemReader<Persona> personaReader() {
        return new FlatFileItemReaderBuilder<Persona>()
                .name("personaReader")
                .resource(getPersonaRelativePath() )
                .linesToSkip(1)
                .delimited()
                .names("id", "nombre", "edad")
                .targetType(Persona.class)
                .build();
    }

    @Bean
    public ItemWriter<Persona> personaWriter() {
        return (Chunk<? extends Persona> chunk) -> {
            for (Persona persona : chunk) {
                logger.info("{Persona procesadas: []}"+ persona.toString());
               // System.out.println("Persona procesada: " + persona);
            }
        };
    }

    @Bean
    public Step personaStep(
            JobRepository jobRepository,
            FlatFileItemReader<Persona> personaReader,
            PersonaProcessor personaProcessor,
            ItemWriter<Persona> personaWriter
    ) {
        return new StepBuilder("personaStep", jobRepository)
                .<Persona, Persona>chunk(2)
                //.transactionManager(transactionManager)
                .reader(personaReader)
                .processor(personaProcessor)
                .writer(personaWriter)
                .build();
    }

    @Bean
    public Job personaJob(
            JobRepository jobRepository,
            Step personaStep
    ) {
        return new JobBuilder("personaJob", jobRepository)
                .start(personaStep)
                .build();
    }

    public ClassPathResource getPersonaClassPath() {

        ClassPathResource path = new ClassPathResource("personas.csv");

        System.out.println(path.getPath());
        return path;
    }

    public FileSystemResource getPersonaRelativePath(){
        FileSystemResource path = new FileSystemResource(Paths.get("/Files/personas.csv"));
        logger.info(path.getPath());
        return path;
    }
}