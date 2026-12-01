package com.senai.fia.entity;

import jakarta.persistence.*;
import lombok.*;
import java.sql.Timestamp;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

@Table
@Entity(name = "tempo_de_volta")

public class TempoDeVolta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    private Timestamp tempo;

    @ManyToOne
    private Piloto piloto;

    @ManyToOne
    private Carro carro;
}
