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
public class SeasonalPointsLedgerOutDTO {

    private Integer id;
    private Integer userId;
    private Integer seasonId;
    private Integer seasonalWalletId;
    private int amount;
    private String reason;
    private Integer refId;
    private LocalDateTime timestamp;
}
