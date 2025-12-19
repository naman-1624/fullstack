package com.example.demo
        .entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Subscriber {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;
}
