package com.eb.gerenciamentoprojetos.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity(name = "Projeto")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tb_projeto")
public class Projeto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nm_projeto", nullable = false)
    private String nome;

    @Column(name = "dt_inicio", nullable = false)
    private LocalDate dataInicio;

    @Column(name = "dt_fim", nullable = false)
    private LocalDate dataFim;

}
