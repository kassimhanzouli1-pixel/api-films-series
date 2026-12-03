package com.basespringboot.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class SerieInfosResponse {

    private Long id;
    private String titre;
    private List<String> genres;
    private String premiereDiffusion;
    private Double note;
    private String resume;
}
