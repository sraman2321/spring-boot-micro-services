package com.rs.users.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table
@Getter
@Setter
public class Otp implements Serializable {

    @GeneratedValue(strategy = GenerationType.UUID)
    @Id
    private String otpId;

    private String hashedOtp;
    private String userId;
    @Column(updatable = false)
    private LocalDateTime createdOn = LocalDateTime.now();
    private int validity;
    @Enumerated(EnumType.STRING)
    private OtpStatus status;
    private LocalDateTime updateOn;

}
