package com.wafferha.DTO.Out;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LeaderBoardEntryOutDTO {

    private Integer id;
    private Integer rank;
    private Double score;
    private Integer userId;
    private String userName;
    private Integer leaderboardId;
}
