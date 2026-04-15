package com.banking.batch.job;

import com.banking.batch.step.DataInitializerStepConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class DataInitializerJobConfig {

    private final JobRepository jobRepository;
    private final DataInitializerStepConfig dataInitializerStepConfig;

    @Bean
    public Job dataInitializerJob(Step dataInitializerStep) {
        // TODO: migrate from COBOL BANKDATA + JCL install scripts
        return new JobBuilder("dataInitializerJob", jobRepository)
                .start(dataInitializerStep)
                .build();
    }
}
