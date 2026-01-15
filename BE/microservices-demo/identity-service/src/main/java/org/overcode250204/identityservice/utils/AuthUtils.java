package org.overcode250204.identityservice.utils;

import lombok.experimental.UtilityClass;
import org.overcode250204.identityservice.entities.PermissionEntity;
import org.overcode250204.identityservice.entities.RoleEntity;
import org.overcode250204.identityservice.entities.AccountEntity;
import org.overcode250204.identityservice.exceptions.UnauthorizedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

@UtilityClass
public class AuthUtils {
    public UserDetails getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()) {
            return (UserDetails) authentication.getPrincipal();
        }
        throw new UnauthorizedException("User is not authenticated");
    }

    public Collection<String> getRoles(AccountEntity user) {
        return user.getRole().stream().map(RoleEntity::getRoleName).toList();
    }

    public Collection<String> getPermissions(AccountEntity user) {
        return user.getRole().stream()
                .flatMap(role -> role.getPermissions().stream())
                .map(PermissionEntity::getPermissionName)
                .toList();
    }

}
