package com.pcktbetgroup.pckbet.model;

import jakarta.persistence.*;

@Entity
public class PlayerModel {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "player_seq")
    @SequenceGenerator(name = "player_seq",sequenceName = "SEQ_PLAYER", allocationSize = 1)
    Long id;


}
