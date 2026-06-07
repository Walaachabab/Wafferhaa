package com.wafferha.DTO.Out;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SeasonOutDTO {

    private Integer id;
    private String seasonType;
    private String name;
    private String theme;
    private Integer year;
    private LocalDateTime startAt;
    private LocalDateTime endAt;
    private LocalDateTime pointsExpireAt;
    private String status;
}
