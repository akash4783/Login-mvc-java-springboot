package com.Akash.LoginMVC.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class LoginCredentials {
    @Id
    private String username;
    private String password;
    private Byte active;

}
