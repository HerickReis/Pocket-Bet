package com.pcktgroup.pckbet.repository;

import com.pcktgroup.pckbet.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlayerRepository extends JpaRepository<Player, Long> {
    List<Player> findByAtivoIs(Character ativo);

    List<Player> findByid(Long id);
}
