package com.app.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document("users")
public class User extends Base {
    private String username;
    private String password;
    private String email;
    private String firstName;
    private String lastName;
    private String role;
    private Boolean enabled;
    private Date lastLogin;

    private String verificationCode;

    private Date verificationCodeExpiryTime;
    private String profileImgUrl;
    private Set<Role> roles = new HashSet<>();
}
