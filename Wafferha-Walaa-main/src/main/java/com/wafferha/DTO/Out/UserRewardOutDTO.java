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
public class UserRewardOutDTO {

    private Integer id;
    private String sourceType;
    private String purchaseCurrency;
    private LocalDateTime acquiredAt;
    private Boolean used;
    private Integer userId;
    private Integer itemId;
    private String itemName;
    private Integer seasonId;
    private String seasonName;
}
