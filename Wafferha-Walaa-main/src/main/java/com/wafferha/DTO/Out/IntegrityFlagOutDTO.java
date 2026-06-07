package com.wafferha.DTO.Out;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class IntegrityFlagOutDTO {

    private Integer id;
    private Boolean salaryVerified;
    private String anomalyFlags;
    private Boolean competitiveEligible;
    private LocalDate eligibleSince;
    private Integer userId;
}
