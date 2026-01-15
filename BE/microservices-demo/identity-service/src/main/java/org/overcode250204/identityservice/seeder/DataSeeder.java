package org.overcode250204.identityservice.seeder;

import lombok.RequiredArgsConstructor;
import org.overcode250204.identityservice.entities.RoleEntity;
import org.overcode250204.identityservice.entities.AccountEntity;
import org.overcode250204.identityservice.enums.AuthProvider;
import org.overcode250204.identityservice.repository.RoleRepository;
import org.overcode250204.identityservice.repository.AccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final AccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        List<String> defaultRoles = List.of("ROLE_USER", "ROLE_ADMIN", "ROLE_SELLER");
        defaultRoles.forEach(role -> {
            if (roleRepository.findByRoleName(role).isEmpty()) {
                RoleEntity roleEntity = new RoleEntity();
                roleEntity.setRoleName(role);
                roleRepository.save(roleEntity);
            }
        });

        String adminPhone = "0123456789";
        if (!accountRepository.existsByPhoneNumber(adminPhone)) {
            RoleEntity adminRole = roleRepository.findByRoleName("ROLE_ADMIN")
                    .orElseThrow(() -> new RuntimeException("Admin role not found"));
            AccountEntity adminUser = new AccountEntity();
            adminUser.setPhoneNumber(adminPhone);
            adminUser.setPasswordHash(passwordEncoder.encode("admin123"));
            adminUser.setRole(Collections.singleton(adminRole));
            adminUser.setAuthProvider(AuthProvider.LOCAL);
            accountRepository.save(adminUser);
        }
        String sellerPhone = "1234567890";
        if (!accountRepository.existsByPhoneNumber(sellerPhone)) {
            RoleEntity sellerRole = roleRepository.findByRoleName("ROLE_SELLER")
                    .orElseThrow(() -> new RuntimeException("Seller role not found"));
            AccountEntity sellerUser = new AccountEntity();
            sellerUser.setPhoneNumber(sellerPhone);
            sellerUser.setPasswordHash(passwordEncoder.encode("seller123"));
            sellerUser.setRole(Collections.singleton(sellerRole));
            sellerUser.setAuthProvider(AuthProvider.LOCAL);
            accountRepository.save(sellerUser);
        }

    }
}

