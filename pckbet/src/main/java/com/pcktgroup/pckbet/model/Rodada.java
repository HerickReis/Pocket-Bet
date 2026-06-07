package com.pcktgroup.pckbet.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Data
@Entity
@Table(name = "TBL_RODADA")
public class Rodada {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "tbl_rodada")
    @SequenceGenerator(name = "tbl_rodada", sequenceName = "SEQ_RODADA", allocationSize = 1)
    private Long id;

    @OneToOne
    @JoinColumn(name = "id_player", nullable = false)
    private Player player;

    @ManyToOne
    @JoinColumn(name = "id_jogo")
    private Jogo id_jogo;

    @Column(name = "vl_apostado", nullable = false, length = 15, precision = 2)
    private Long vl_apostado;

    @Column(name = "vl_ganho", nullable = false, length = 15, precision = 2)
    private Long vl_ganho;

    @Column(name = "st_resultado", nullable = false, length = 10)
    private String st_resultado;

    @Column(name = "dt_rodada", nullable = false)
    @CreationTimestamp
    Instant dt_rodada;

}
