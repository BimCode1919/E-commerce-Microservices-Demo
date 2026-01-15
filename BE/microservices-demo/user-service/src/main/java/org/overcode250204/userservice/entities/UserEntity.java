package org.overcode250204.userservice.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity(name = "user_table")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "account_id", unique = true, nullable = false)
    private UUID accountId;

    @Column(name = "email")
    private String email;

    private String firstName;

    private String lastName;

    @Column(name = "phoneNumber", unique = true)
    private String phoneNumber;

    private String address;

    @Column(name = "create_at")
    private LocalDateTime createdAt;



}
