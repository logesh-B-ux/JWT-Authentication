package dev.loki.HelloWorld.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;
import lombok.Data;

@Entity
@Data
@Builder
@Table(name = "UserTable")
public class Users {

    @Id
    @GeneratedValue
    Long id;
    @Email
    String email;
    @NotEmpty
    String Password;
}
