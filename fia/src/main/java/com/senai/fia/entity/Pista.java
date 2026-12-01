package com.senai.fia.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

@Table
@Entity(name = "pista")

public class Pista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String pais;

    @Column(nullable = false)
    private Double metros;

    @Column(nullable = false)
    private String tipo;


}