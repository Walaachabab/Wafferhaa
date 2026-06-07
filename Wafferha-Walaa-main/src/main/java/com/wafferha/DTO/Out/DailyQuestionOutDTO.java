package com.wafferha.DTO.Out;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;




@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DailyQuestionOutDTO {

    private Integer id;

    private Integer userId;

    private String question;

    private String options;

    private String correctAnswer;

    private String explanation;

    private int rewardPoints;

    private LocalDate questionDate;

    private boolean answered;

    private boolean answeredCorrectly;
}
