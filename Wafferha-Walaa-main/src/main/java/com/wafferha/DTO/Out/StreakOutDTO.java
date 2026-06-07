package com.wafferha.DTO.Out;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;




@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StreakOutDTO {

    private Integer id;

    private Integer userId;

    private String type;

    private int currentCount;

    private int longestCount;

    private LocalDate lastActiveDate;

    private int freezesRemaining;
}
