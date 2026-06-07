package com.wafferha.DTO.Out;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;




@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EconomicContextOutDTO {

    private Integer id;
    private Double inflationRatePct;
    private Double policyRatePct;
    private String seasonLevel;
    private String savingClimate;
    private String source;
    private LocalDateTime updatedAt;
}
