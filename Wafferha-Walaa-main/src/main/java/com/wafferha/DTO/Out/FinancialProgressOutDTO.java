package com.wafferha.DTO.Out;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;




@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FinancialProgressOutDTO {

    private Integer id;
    private Integer userId;
    private BigDecimal totalSaved;
    private LocalDate projectedGoalDate;
    private BigDecimal emergencyFundPct;
}
