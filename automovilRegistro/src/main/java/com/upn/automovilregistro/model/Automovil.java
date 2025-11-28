package com.upn.automovilregistro.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name="tb_automovil")
@Data
@Getter
@Setter
public class Automovil {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_automovil")
    private Integer id;

    @Column(name = "marca", length = 60, nullable = false)
    private String marca;

    @Column(name = "modelo", length = 60, nullable = false)
    private String modelo;

    @Column(name = "anio", nullable = false)
    private Integer anio;

    @Column(name = "precio", precision = 10, scale = 2, nullable = false)
    private BigDecimal precio;
}
