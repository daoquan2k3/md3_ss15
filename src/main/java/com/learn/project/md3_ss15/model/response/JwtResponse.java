package com.learn.project.md3_ss15.model.response;

import lombok.*;

import java.util.Date;
import java.util.Set;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JwtResponse {
    private final String type = "Bearer";
    private String accessToken;
    private String refreshToken;
    private Date expired;
    private Long id;
    private String email;
    private String phone;
    private Set<String> roles;
}
