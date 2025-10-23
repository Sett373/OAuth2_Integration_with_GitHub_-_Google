package edu.cit.deloscientos.leojake.googleOAuthGithubLogin.Service;

import java.util.Map;

import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import edu.cit.deloscientos.leojake.googleOAuthGithubLogin.Model.AuthProvider;
import edu.cit.deloscientos.leojake.googleOAuthGithubLogin.Model.Provider;
import edu.cit.deloscientos.leojake.googleOAuthGithubLogin.Model.User;
import edu.cit.deloscientos.leojake.googleOAuthGithubLogin.Repository.AuthProviderRepository;
import edu.cit.deloscientos.leojake.googleOAuthGithubLogin.Repository.UserRepository;
import edu.cit.deloscientos.leojake.googleOAuthGithubLogin.dto.UpdateProfileRequest;
import edu.cit.deloscientos.leojake.googleOAuthGithubLogin.dto.UserProfileDTO;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final AuthProviderRepository authProviderRepository;

    @Transactional
    public User processOAuthPostLogin(OAuth2User oAuth2User, String registrationId) {
        Provider provider = Provider.valueOf(registrationId.toUpperCase());
        
        Map<String, Object> attributes = oAuth2User.getAttributes();
        String providerUserId;
        String email;
        String name;
        String avatarUrl;

        // Extract user info based on provider
        if (provider == Provider.GOOGLE) {  
            providerUserId = attributes.get("sub").toString();
            email = attributes.get("email").toString();
            name = attributes.get("name").toString();
            avatarUrl = attributes.get("picture").toString();
        } else { // GITHUB
            providerUserId = attributes.get("id").toString();
            email = attributes.get("email") != null ? 
                    attributes.get("email").toString() : 
                    attributes.get("login") + "@github.local";
            name = attributes.get("name") != null ? 
                   attributes.get("name").toString() : 
                   attributes.get("login").toString();
            avatarUrl = attributes.get("avatar_url").toString();
        }
        
        // Check if auth provider exists
        return authProviderRepository.findByProviderAndProviderUserId(provider, providerUserId)
                .map(AuthProvider::getUser)
                .orElseGet(() -> createNewUser(provider, providerUserId, email, name, avatarUrl));
    }
    private User createNewUser(Provider provider, String providerUserId, 
                              String email, String name, String avatarUrl) {
        // Check if user with this email already exists (linked to another provider)
        User user = userRepository.findByEmail(email)
                .orElseGet(() -> {
                    User newUser = new User();
                    newUser.setEmail(email);
                    newUser.setDisplayName(name);
                    newUser.setAvatarUrl(avatarUrl);
                    return userRepository.save(newUser);
                });
    // Create auth provider link
        AuthProvider authProvider = new AuthProvider();
        authProvider.setUser(user);
        authProvider.setProvider(provider);
        authProvider.setProviderUserId(providerUserId);
        authProvider.setProviderEmail(email);
        authProviderRepository.save(authProvider);
        
        return user;
    }
    public UserProfileDTO getUserProfile(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        return new UserProfileDTO(
            user.getId(),
            user.getEmail(),
            user.getDisplayName(),
            user.getAvatarUrl(),
            user.getBio(),
            user.getCreatedAt()
        );
    }
    @Transactional
    public UserProfileDTO updateProfile(String email, UpdateProfileRequest request) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        user.setDisplayName(request.getDisplayName());
        user.setBio(request.getBio());
        
        User updatedUser = userRepository.save(user);
        
        return new UserProfileDTO(
            updatedUser.getId(),
            updatedUser.getEmail(),
            updatedUser.getDisplayName(),
            updatedUser.getAvatarUrl(),
            updatedUser.getBio(),
            updatedUser.getCreatedAt()
        );
    }            
}
