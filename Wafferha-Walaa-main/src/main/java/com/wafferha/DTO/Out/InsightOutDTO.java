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
public class InsightOutDTO {

    private Integer id;

    private Integer userId;

    private String message;

    private String type;

    private LocalDateTime generatedAt;
}
