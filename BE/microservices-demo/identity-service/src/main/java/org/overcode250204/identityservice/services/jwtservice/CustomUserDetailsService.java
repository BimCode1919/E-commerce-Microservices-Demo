package org.overcode250204.identityservice.services.jwtservice;

import lombok.RequiredArgsConstructor;
import org.overcode250204.identityservice.entities.PermissionEntity;
import org.overcode250204.identityservice.entities.RoleEntity;
import org.overcode250204.identityservice.entities.AccountEntity;
import org.overcode250204.identityservice.repository.AccountRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final AccountRepository accountRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        AccountEntity user = null;
        try{
            UUID uuid = UUID.fromString(username);
            user = accountRepository.findByAccountId(uuid)
                    .orElseThrow(() -> new UsernameNotFoundException("User not found with id: " + username));
        }catch (IllegalArgumentException | UsernameNotFoundException e){
            user = accountRepository.findByPhoneNumber(username)
                    .orElseThrow(() -> new UsernameNotFoundException("User not found with phone number: " + username));
        }

        Set<GrantedAuthority> authorities = new HashSet<>();
        if(user.getRole() != null){
            for(RoleEntity role : user.getRole()){
                authorities.add(new SimpleGrantedAuthority(role.getRoleName()));
                for(PermissionEntity permission : role.getPermissions()){
                    authorities.add(new SimpleGrantedAuthority(permission.getPermissionName()));
                }
            }
        }

        return new User(user.getAccountId().toString(),
                user.getPasswordHash() == null ? "" : user.getPasswordHash(),
                authorities);
    }
}
