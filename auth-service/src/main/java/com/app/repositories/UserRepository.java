package com.app.repositories;

import com.app.modals.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface UserRepository extends MongoRepository<User, String> {
    public Optional<User> findByEmail(String email);

    public User findByVerificationCode(String verificationCode);

    public Boolean existsByUsername(String username);

    public Boolean existsByEmail(String email);

}
