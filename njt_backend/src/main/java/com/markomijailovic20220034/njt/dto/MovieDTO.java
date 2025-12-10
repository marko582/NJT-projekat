package com.markomijailovic20220034.njt.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovieDTO {

    private Long id;
    private String title;
    private String description;
    private String releaseYear;
    private String genre;
    private Integer duration;
    private String director;

}
