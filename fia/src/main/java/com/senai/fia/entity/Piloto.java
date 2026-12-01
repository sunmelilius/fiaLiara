package com.senai.fia.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

@Table
@Entity(name = "piloto")

public class Piloto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nome;

    @Column
    private Integer idade;

    @Column(unique = true, nullable = false)
    private Integer numero;

    @Column(nullable = false)
    private String carteira;

    @Column
    private Double pontuacao;

}
