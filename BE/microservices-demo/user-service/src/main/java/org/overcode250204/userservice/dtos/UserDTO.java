package org.overcode250204.userservice.dtos;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long id;

    private UUID accountId;

    private String email;

    private String phoneNumber;

    private String address;

    private String firstName;

    private String lastName;

    private LocalDateTime createAt;

}
