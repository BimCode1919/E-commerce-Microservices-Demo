package org.overcode250204.userservice.repositories;

import org.overcode250204.userservice.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByAccountId(UUID accountId);

    void deleteByAccountId(UUID accountId);
}
