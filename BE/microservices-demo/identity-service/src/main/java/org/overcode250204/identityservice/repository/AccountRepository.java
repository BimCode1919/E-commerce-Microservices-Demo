package org.overcode250204.identityservice.repository;

import org.overcode250204.identityservice.entities.AccountEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface AccountRepository extends JpaRepository<AccountEntity, UUID> {

    @EntityGraph(attributePaths = {"role", "role.permissions"})
    Optional<AccountEntity> findByPhoneNumber(String phoneNumber);

    Optional<AccountEntity> findByAccountId(UUID userId);
    Optional<AccountEntity> findByEmail(String email);
    boolean existsByPhoneNumber(String phoneNumber);
}
