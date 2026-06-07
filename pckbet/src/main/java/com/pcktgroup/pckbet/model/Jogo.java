package com.pcktgroup.pckbet.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Entity
@Table(name = "TBL_JOGO")
public class Jogo {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "jogo_seq")
    @SequenceGenerator(name = "jogo_seq", sequenceName = "SEQ_JOGO", allocationSize = 1)
    private Long id;

    @Column(name = "ds_nome", nullable = false, length = 100, unique = true)
    private String ds_nome;

    @Column(name = "tp_jogo", nullable = false, length = 20)
    private String tp_jogo;

    @Column(name = "vl_trp", nullable = false, length = 5, precision = 2)
    private String vl_rtp;

    @Column(name = "vl_aposta_min", nullable = false, length = 15, precision = 2)
    private BigDecimal vl_aposta_min;

    @Column(name = "vl_aposta_max", nullable = false, length = 15, precision = 2)
    private BigDecimal vl_aposta_max;

    @Column(name = "st_ativo", nullable = false, length = 1)
    private Character st_ativo;
}
