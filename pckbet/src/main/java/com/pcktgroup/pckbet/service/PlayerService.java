package com.pcktgroup.pckbet.service;

import com.pcktgroup.pckbet.dto.PlayerCadastroDTO;
import com.pcktgroup.pckbet.dto.PlayerExibicaoDTO;
import com.pcktgroup.pckbet.exceptions.BusinessException;
import com.pcktgroup.pckbet.model.PlayerModel;
import com.pcktgroup.pckbet.repository.PlayerRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PlayerService {

    @Autowired
    private PlayerRepository playerRepository;

    public PlayerExibicaoDTO cadastrar(PlayerCadastroDTO dto){
        PlayerModel player = new PlayerModel();
        BeanUtils.copyProperties(dto, player);

        String telefonePadronizado = dto.telefone().replaceAll("\\D", "");
        player.setTelefone(telefonePadronizado);

        if (telefonePadronizado.length() != 11) {
            throw new BusinessException("Telefone inválido");
        }

        playerRepository.save(player);

        return toExibicao(player);
    }


    private PlayerExibicaoDTO toExibicao(PlayerModel player) {
        return new PlayerExibicaoDTO(
                player.getId(),
                player.getName(),
                player.getEmail(),
                player.getTelefone(),
                player.getDt_nascimento(),
                player.getDt_criacao_conta()
        );
    }
}
