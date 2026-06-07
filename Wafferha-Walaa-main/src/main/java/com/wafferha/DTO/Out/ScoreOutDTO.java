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
public class ScoreOutDTO {

    private Integer id;
    private Integer userId;
    private String period;
    private BigDecimal rateSubscore;
    private BigDecimal consistencySubscore;
    private BigDecimal improvementSubscore;
    private BigDecimal compositeScore;
    private BigDecimal percentileInLeague;
    private LocalDateTime computedAt;
}
