package br.com.assembleias;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;

import br.com.assembleias.config.AppProperties;

@SpringBootApplication
@EnableConfigurationProperties(AppProperties.class)
@EnableFeignClients
public class AssembleiasApplication {

    public static void main(String[] args) {
        SpringApplication.run(AssembleiasApplication.class, args);
    }
}