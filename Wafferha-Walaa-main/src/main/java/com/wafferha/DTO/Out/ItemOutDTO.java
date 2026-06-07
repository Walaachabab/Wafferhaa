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
public class ItemOutDTO {

    private Integer id;
    private String name;
    private String type;
    private Integer cost;
    private String currencyType;
    private String rarity;
    private LocalDateTime availableFrom;
    private LocalDateTime availableUntil;
    private Boolean isSeasonExclusive;
    private String unlockCondition;
    private Integer seasonId;
}
