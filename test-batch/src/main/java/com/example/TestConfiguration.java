package com.example;


import com.example.batch.PersonItemWriter;
import com.example.core.dto.BoardDTO;
import com.example.core.entity.BoardEntity;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.database.JpaPagingItemReader;
import org.springframework.batch.item.database.orm.JpaNativeQueryProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class TestConfiguration {

    @Bean
    public Job personJob(JobRepository jobRepository, Step personStep) {
        return new JobBuilder("personJob", jobRepository)
                .incrementer(new RunIdIncrementer())  // ✅ 이거 추가
                .start(personStep)
                .build();
    }

    @Bean
    public Step personStep(JobRepository jobRepository,
                           PlatformTransactionManager transactionManager,
                           JpaPagingItemReader<BoardEntity> reader,
                           PersonItemWriter writer) {
        return new StepBuilder("personStep", jobRepository)
                .<BoardEntity, BoardEntity>chunk(2, transactionManager) // chunk size = 2
                .reader(reader)
                .writer(writer)
                .build();
    }

    @Bean
    @StepScope
    public JpaPagingItemReader<BoardEntity> reader(EntityManagerFactory entityManagerFactory) {
        JpaPagingItemReader<BoardEntity> reader = new JpaPagingItemReader<>();

        String query = "SELECT * FROM board ORDER BY brd_id"; // 실제 테이블명 사용

        JpaNativeQueryProvider<BoardEntity> queryProvider = new JpaNativeQueryProvider<>();
        queryProvider.setEntityClass(BoardEntity.class); // Entity 클래스여야 함
        queryProvider.setSqlQuery(query);

        reader.setQueryProvider(queryProvider);
        reader.setEntityManagerFactory(entityManagerFactory); // 필수!
        reader.setPageSize(100); // 페이지 크기 설정 권장

        return reader;
    }

}
