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
public class ChallengeOutDTO {

    private Integer id;
    private String title;
    private String cadence;
    private String type;
    private Double targetValue;
    private Integer rewardPoints;
    private String rewardCurrencyType;
    private LocalDateTime startAt;
    private LocalDateTime endAt;
    private Integer seasonId;
    private Integer rewardItemId;
}
