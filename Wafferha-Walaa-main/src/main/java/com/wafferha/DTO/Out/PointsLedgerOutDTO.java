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
public class PointsLedgerOutDTO {

    private Integer id;
    private Integer userId;
    private Integer walletId;
    private int year;
    private int amount;
    private String reason;
    private Integer refId;
    private LocalDateTime timestamp;
}
