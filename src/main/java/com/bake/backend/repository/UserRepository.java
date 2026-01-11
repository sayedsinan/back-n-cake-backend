package com.bake.backend.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.bake.backend.models.Users;

public interface UserRepository extends MongoRepository<Users, String> {
      Optional<Users> findByEmail(String email);

}
