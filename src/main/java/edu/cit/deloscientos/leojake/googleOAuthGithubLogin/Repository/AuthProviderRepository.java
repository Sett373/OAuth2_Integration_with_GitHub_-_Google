package edu.cit.deloscientos.leojake.googleOAuthGithubLogin.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.cit.deloscientos.leojake.googleOAuthGithubLogin.Model.AuthProvider;
import edu.cit.deloscientos.leojake.googleOAuthGithubLogin.Model.Provider;
@Repository
public interface AuthProviderRepository extends JpaRepository<AuthProvider, Long> {
    Optional<AuthProvider> findByProviderAndProviderUserId(Provider provider, String providerUserId);
}