package com.example.catalogo.shared.tmdb;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "catmidas.tmdb")
@Getter
@Setter
public class TmdbProperties {

    private String apiKey = "";
    private String language = "pt-BR";
    private String region = "BR";
    private String imageBaseUrl = "https://image.tmdb.org/t/p/w500";
    private Seed seed = new Seed();

    @Getter
    @Setter
    public static class Seed {
        private boolean enabled = true;
        private String cron = "0 0 3 * * *";
        private String zone = "America/Sao_Paulo";
        private int moviesPages = 1;
        private int seriesPages = 1;
        private boolean includeEpisodes = true;
        private int maxSeasonsPerSeries = 5;
    }
}
