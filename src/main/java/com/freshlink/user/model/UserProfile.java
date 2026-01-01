package com.freshlink.user.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "users_profile")
@Getter @Setter
public class UserProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long authUserId;
    private String fullName;
    private String phone;
    private String address;
    private String city;
    private String state;
    private String pincode;
}

