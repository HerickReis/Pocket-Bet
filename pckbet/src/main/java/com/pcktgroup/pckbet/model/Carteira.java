package com.pcktgroup.pckbet.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

@Data
@Entity
@Table(name = "TBL_CARTEIRA")
public class Carteira {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "tbl_carteira")
    @SequenceGenerator(name = "tbl_carteira", sequenceName = "TBL_CARTEIRA", allocationSize = 1)
    private Long id;

    @OneToOne
    @JoinColumn(name = "id_player")
    private Player id_player;

    @Column(name = "vl_saldo", nullable = false, length = 15, precision = 2)
    private Number vl_saldo;

    @Column(name = "ds_moeda", nullable = false, length = 3)
    private Character ds_moeda;

    @UpdateTimestamp
    @Column(name = "dt_atualizacao", nullable = false)
    private Instant dt_atualizadcao;

}
