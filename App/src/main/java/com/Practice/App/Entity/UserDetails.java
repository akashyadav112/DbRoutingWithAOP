package com.Practice.App.Entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;

@Entity
@Table(name ="USER_DETL")
@Data
@AllArgsConstructor
@RequiredArgsConstructor
@ToString
public class UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long userId;
    private String name;
    @Column(name ="state_cd", nullable = false)
    private String stateCd;
    @Column(name = "insert_tmsp")
    private LocalDateTime createdAt;
}

