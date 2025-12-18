package com.iprq.catchmytrip.repository;

import com.iprq.catchmytrip.model.AuthAccount;
import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AuthAccountRepository extends MongoRepository<AuthAccount, String> {
    Optional<AuthAccount> findByEmail(String email);
    boolean existsByEmail(String email);
}
