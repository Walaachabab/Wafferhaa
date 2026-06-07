package com.wafferha.DTO.Out;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;




@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BehaviorSourceOutDTO {

    private Integer id;

    private Integer userId;

    private String type;

    private boolean primary;

    private boolean salaryDetected;
}
