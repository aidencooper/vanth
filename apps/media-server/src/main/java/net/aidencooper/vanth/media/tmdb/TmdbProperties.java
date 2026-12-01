package net.aidencooper.vanth.media.tmdb;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("vanth.tmdb")
public record TmdbProperties(
    String baseUrl,
    String apiToken
) {}
