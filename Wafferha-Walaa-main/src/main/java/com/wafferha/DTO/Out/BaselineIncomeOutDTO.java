package com.wafferha.DTO.Out;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;




@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BaselineIncomeOutDTO {

    private Integer id;
    private Integer userId;
    private int windowDays;
    private BigDecimal baselineIncomeValue;
    private BigDecimal floorValue;
    private LocalDateTime lastComputed;
}
