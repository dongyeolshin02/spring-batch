package com.example;

import com.example.core.ServiceConfiguration;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;


@SpringBootApplication
@Import(ServiceConfiguration.class)
public class TestApplication {
    public static void main(String[] args) {
        String[] newArgs = new String[]{ "run.id=" + System.currentTimeMillis()};
        SpringApplication.run(TestApplication.class, newArgs);
    }
}
