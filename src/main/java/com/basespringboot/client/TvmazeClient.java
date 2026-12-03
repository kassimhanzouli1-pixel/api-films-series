package com.basespringboot.client;

import com.basespringboot.dto.TvmazeShow;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

@Component
public class TvmazeClient {

    private final RestClient restClient = RestClient.create("https://api.tvmaze.com");

    public TvmazeShow findShow(String titre) {
        try {
            return this.restClient.get()
                    .uri("/singlesearch/shows?q={titre}", titre)
                    .retrieve()
                    .body(TvmazeShow.class);
        } catch (HttpClientErrorException.NotFound exception) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Serie introuvable sur TVMaze");
        }
    }
}
