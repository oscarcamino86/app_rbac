package com.example.rbac.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Permission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String resource; // e.g., "matricula"

    @Column(nullable = false)
    private String action; // e.g., "CREATE","READ","UPDATE","DELETE"

    @Column(unique = true, nullable = false)
    private String code; // resource:action (matricula:READ)
}
