package br.com.assembleias.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "app")
public class AppProperties {

    private Callback callback = new Callback();

    @Getter
    @Setter
    public static class Callback {

        private String baseUrl;
    }
}
