package com.wafferha.DTO.Out;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;




@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SeasonalWalletOutDTO {

    private Integer id;
    private Integer userId;
    private Integer seasonId;
    private int seasonalPointsBalance;
    private int earnedDuringSeason;
    private int spentDuringSeason;
    private int expiredPoints;
    private LocalDateTime expiresAt;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
