package com.wafferha.DTO.Out;

import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;




@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SavingsGoalOutDTO {

    private Integer id;
    private Integer userId;
    private String name;
    private Double targetAmount;
    private Double bufferedTarget;
    private String bufferRationale;
    private Double perPeriodAmount;
    private String cadence;
    private LocalDate targetDate;
    private Double savedAmount;
    private String status;
    private LocalDateTime createdAt;
}
