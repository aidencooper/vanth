package net.aidencooper.vanth.media.tmdb;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.web.client.support.RestClientHttpServiceGroupConfigurer;
import org.springframework.web.service.registry.ImportHttpServices;

@Configuration 
@EnableConfigurationProperties(TmdbProperties.class)
@ImportHttpServices(group = "tmdb", types = TmdbClient.class)
public class TmdbConfig {
    @Bean 
    RestClientHttpServiceGroupConfigurer tmdbGroupConfigurer(TmdbProperties properties) {
        return groups -> groups.filterByName("tmdb").forEachClient((group, builder) -> builder
            .baseUrl(properties.baseUrl())
            .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + properties.apiToken())
            .defaultHeader(HttpHeaders.ACCEPT, "application/json")
        );
    }
}
