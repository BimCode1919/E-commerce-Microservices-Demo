package org.overcode250204.identityservice.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountDTO {
    @NotBlank(message = "Phone number can't be blank")
    @Length(min = 10, max = 10, message = "Phone number must be 10 digits")
    private String phoneNumber;

    @NotBlank(message = "Password can't be blank")
    @Length(min = 6, message = "Password must be at least 6 characters long")
    private String password;


    private String firstName;


    private String lastName;

    private String email;


    private String address;

    private LocalDateTime createAt;

}