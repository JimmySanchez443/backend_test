package com.ms.cliente.domain;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "cliente")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @OneToOne
    @JoinColumn(name = "persona_id" , referencedColumnName = "id")
    private Persona personaId;

    @Column(name = "contrasena", nullable = false)
    private String contrasena;

    @Column(name = "estado",nullable = false)
    private Boolean estado;



}
