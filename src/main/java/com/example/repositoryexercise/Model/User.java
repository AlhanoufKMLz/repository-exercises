package com.example.repositoryexercise.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "varchar(20) not null")
    @NotEmpty(message = "Name must not be empty")
    @Size(min = 5, message = "Name must be at least 5")
    @Pattern(regexp = "^[A-Za-z\\s]+$", message = "Name must only contain letters and spaces")
    private String name;

    @Column(columnDefinition = "varchar(20) not null unique")
    @NotEmpty(message = "Username must not be empty")
    @Pattern(regexp = "^[a-zA-Z][a-zA-Z0-9_]{4,20}$", message = "Username must start with a letter and must be 4-20 alphanumeric characters or underscores")
    private String username;

    @Column(columnDefinition = "varchar(30) not null")
    @NotEmpty(message = "Password must not be empty")
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!])(?=\\S+$).{8,}$",
            message = "Password must be at least 8 characters, " +
                    "include an uppercase letter, " +
                    "a lowercase letter, " +
                    "a number, " +
                    "and a special character.")
    private String password;

    @Column(columnDefinition = "varchar(50) not null unique")
    @NotEmpty(message = "E-mail must not be empty")
    @Email(message = "Invalid email")
    private String email;

    @Column(columnDefinition = "varchar(5) check (role = 'user' or role = 'admin') not null")
    @NotEmpty(message = "Role must not be empty")
    @Pattern(regexp = "(?i)^(user|admin)$", message = "Role must be user or admin only")
    private String role;

    @Column(columnDefinition = "int check (age > 0)")
    @NotNull(message = "Age must not be null")
    @Positive(message = "Age must be positive number")
    private Integer age;
}
