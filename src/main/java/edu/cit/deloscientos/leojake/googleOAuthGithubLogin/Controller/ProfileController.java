package edu.cit.deloscientos.leojake.googleOAuthGithubLogin.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.cit.deloscientos.leojake.googleOAuthGithubLogin.Service.UserService;
import edu.cit.deloscientos.leojake.googleOAuthGithubLogin.dto.UpdateProfileRequest;
import edu.cit.deloscientos.leojake.googleOAuthGithubLogin.dto.UserProfileDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
public class ProfileController {
    
    private final UserService userService;
    
    @GetMapping
    public ResponseEntity<UserProfileDTO> getProfile(@AuthenticationPrincipal OAuth2User principal) {
        if (principal == null) {
            return ResponseEntity.status(401).build();
        }
        
        String email = principal.getAttribute("email");
        //Fallback for GitHub users who have private emails
        if (email == null || email.isBlank()) {
            String login = principal.getAttribute("login");
            if (login != null) {
                email = login + "@github.local";
            }
        }

        //If still null, unauthorized
        if (email == null) {
            return ResponseEntity.status(400).body(null);
        }
        UserProfileDTO profile = userService.getUserProfile(email);
        return ResponseEntity.ok(profile);
    }
    
    @PutMapping
    public ResponseEntity<UserProfileDTO> updateProfile(
            @AuthenticationPrincipal OAuth2User principal,
            @Valid @RequestBody UpdateProfileRequest request) {
        
        if (principal == null) {
            return ResponseEntity.status(401).build();
        }
        
        String email = principal.getAttribute("email");
        if (email == null || email.isBlank()) {
            String login = principal.getAttribute("login");
            if (login != null) {
                email = login + "@github.local";
            }
        }

        if (email == null) {
            return ResponseEntity.status(400).body(null);
        }
        UserProfileDTO updatedProfile = userService.updateProfile(email, request);
        return ResponseEntity.ok(updatedProfile);
    }
}