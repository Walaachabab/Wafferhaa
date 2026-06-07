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
public class BehaviorEventOutDTO {

    private Integer id;

    private Integer sourceId;

    private Integer userId;

    private BigDecimal value;

    private String category;

    private String direction;

    private LocalDateTime timestamp;
}
