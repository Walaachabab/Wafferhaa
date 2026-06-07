package com.wafferha.DTO.Out;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PersonalizedGoalOutDTO {

    private Integer id;
    private String period;
    private String status;
    private Double suggestedTarget;
    private String rationale;
    private String modelVersion;
    private Integer userId;
}
