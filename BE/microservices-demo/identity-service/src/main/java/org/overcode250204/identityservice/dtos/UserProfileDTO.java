package org.overcode250204.identityservice.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserProfileDTO {
    private String id;

    private UUID accountId;

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    private String email;

    private String phoneNumber;

    private String address;
}
