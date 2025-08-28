package com.crm_shopping.crm_shopping.Model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
      @Id
    private String userId;

    private String name;

    private String email;

    private String password;

    private String role;

    private String loginStatus;

    private LocalDateTime lastLogin;
}
