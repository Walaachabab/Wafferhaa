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
public class WalletOutDTO {

    private Integer id;
    private Integer userId;
    private int year;
    private int pointsBalance;
    private int earnedThisYear;
    private int spentThisYear;
    private int expiredPoints;
    private LocalDateTime expiresAt;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
