package edu.cit.deloscientos.leojake.googleOAuthGithubLogin.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserProfileDTO {
    private Long id;
    private String email;
    private String displayName;
    private String avatarUrl;
    private String bio;
    private LocalDateTime createdAt;
}