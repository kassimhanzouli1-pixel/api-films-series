package com.basespringboot.dto;

import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TvmazeShow {

    private String name;
    private List<String> genres;
    private String premiered;
    private TvmazeRating rating;
    private String summary;
}
