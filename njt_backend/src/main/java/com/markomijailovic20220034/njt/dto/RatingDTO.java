package com.markomijailovic20220034.njt.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RatingDTO {
    private Long id;
    private String username;
    private int value;
}