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
public class LeaderBoardOutDTO {

    private Integer id;
    private String period;
    private LocalDateTime snapshotAt;
    private Integer leagueId;
    private String leagueName;
}
