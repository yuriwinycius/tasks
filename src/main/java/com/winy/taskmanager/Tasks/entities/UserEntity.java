package com.winy.taskmanager.Tasks.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @NotBlank
    @Column(unique = true, name = "name")
    String name;

    @NotBlank
    @Email
    @Column(name = "email")
    String email;

    @NotBlank
    @Column(name = "password")
    String password;
}
