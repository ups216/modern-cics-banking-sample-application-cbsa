package com.banking.batch.step;

import org.springframework.batch.core.Step;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class DataInitializerStepConfig {

    @Bean
    public Step dataInitializerStep(JobRepository jobRepository,
                                     PlatformTransactionManager transactionManager,
                                     Tasklet dataInitializerTasklet) {
        // TODO: migrate from COBOL BANKDATA — initialize sample banking data
        return new StepBuilder("dataInitializerStep", jobRepository)
                .tasklet(dataInitializerTasklet, transactionManager)
                .build();
    }

    @Bean
    public Tasklet dataInitializerTasklet() {
        return (contribution, chunkContext) -> {
            // TODO: migrate from COBOL BANKDATA + JCL install scripts
            // Placeholder — will load sample-data.csv into PostgreSQL
            return RepeatStatus.FINISHED;
        };
    }
}
