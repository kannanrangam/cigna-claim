package com.cigna.userservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.io.Serializable;

@Entity
@Table(name = "users")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User implements Serializable {

    private static final long serialVersionUID = 12341L;
    @Id
    private String userId;
    private String firstName;
    private String govtId;
    private String lastName;
    private String email;
    private String mobile;
    private String password;

}
