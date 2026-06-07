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
public class UserOutDTO {

    private Integer id;
    private String name;
    private String phoneNumber;
    private String email;
    private Integer paydayDay;
    private LocalDateTime createdAt;
    private Integer monthlyIncome;
    private boolean competitiveOptIn;
    private boolean phoneVerified;
    private String integrityStatus;
    private Integer leagueId;
    private String leagueName;
}
