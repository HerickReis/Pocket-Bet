package com.pcktgroup.pckbet.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "TBL_PLAYER")
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "player_seq")
    @SequenceGenerator(name = "player_seq",sequenceName = "SEQ_PLAYER", allocationSize = 1)
    private Long id;

    @Column(name = "ds_name", nullable = false)
    private String name;

    @Column(name = "ds_senha", nullable = false)
    private String senha;

    @Column(name = "ds_email", length = 20)
    private String email;

    @Column(name = "ds_telefone", length = 20)
    private String telefone;

    @Column(name = "CPF", unique = true, nullable = false)
    private String cpf;

    @Column(name = "dt_nascimento", nullable = false)
    private LocalDate dt_nascimento;

    @OneToOne(mappedBy = "id_player") // Apenas indica ao Hibernate o atributo com a FK, não cria coluna.
    private Carteira carteira;

    @Column(name = "dt_criacao_conta", nullable = false)
    @UpdateTimestamp
    private LocalDate dt_criacao_conta;

    @Column(name = "st_player_ativo", nullable = false)
    private Character ativo;

}
