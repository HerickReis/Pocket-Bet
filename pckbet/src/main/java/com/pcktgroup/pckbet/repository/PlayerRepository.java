package com.pcktgroup.pckbet.repository;

import com.pcktgroup.pckbet.model.PlayerModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerRepository extends JpaRepository<PlayerModel, Long> {
}
