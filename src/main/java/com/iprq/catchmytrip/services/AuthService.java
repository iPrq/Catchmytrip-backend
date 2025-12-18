package com.iprq.catchmytrip.services;

import com.iprq.catchmytrip.model.AuthAccount;
import com.iprq.catchmytrip.model.AuthCredentials;
import com.iprq.catchmytrip.model.AuthResponse;
import com.iprq.catchmytrip.model.AuthUser;
import com.iprq.catchmytrip.repository.AuthAccountRepository;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthAccountRepository authAccountRepository;
    private final Map<String, AuthUser> activeTokens = new ConcurrentHashMap<>();

    public AuthService(AuthAccountRepository authAccountRepository) {
        this.authAccountRepository = authAccountRepository;
    }

    public AuthResponse register(AuthCredentials credentials) {
        if (authAccountRepository.existsByEmail(credentials.email())) {
            throw new IllegalArgumentException("Email is already registered");
        }
        AuthAccount account = authAccountRepository.save(new AuthAccount(
                generateUserId(),
                resolveName(credentials),
                credentials.email(),
                credentials.password() // Note: plain text for demo only
        ));
        return issueToken(toUser(account));
    }

    public AuthResponse login(AuthCredentials credentials) {
        AuthAccount account = authAccountRepository.findByEmail(credentials.email())
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));
        if (!account.passwordHash().equals(credentials.password())) {
            throw new IllegalArgumentException("Invalid email or password");
        }
        return issueToken(toUser(account));
    }

    public Optional<AuthUser> verify(String token) {
        return Optional.ofNullable(activeTokens.get(token));
    }

    private AuthResponse issueToken(AuthUser user) {
        String token = "mock-token-" + UUID.randomUUID();
        activeTokens.put(token, user);
        return new AuthResponse(token, user);
    }

    private String generateUserId() {
        return "user-" + UUID.randomUUID().toString().replace("-", "").substring(0, 8);
    }

    private String resolveName(AuthCredentials credentials) {
        if (credentials.name() != null && !credentials.name().isBlank()) {
            return credentials.name();
        }
        return credentials.email().split("@")[0];
    }

    private AuthUser toUser(AuthAccount account) {
        return new AuthUser(account.id(), account.name(), account.email());
    }
}
