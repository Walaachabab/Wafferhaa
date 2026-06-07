package com.wafferha.DTO.Out;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserChallengeOutDTO {

    private Integer id;
    private Double progress;
    private String status;
    private LocalDateTime completedAt;
    private Integer userId;
    private Integer challengeId;
}
