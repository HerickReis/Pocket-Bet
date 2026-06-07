package com.pcktgroup.pckbet.service;

import com.pcktgroup.pckbet.dto.PlayerCadastroDTO;
import com.pcktgroup.pckbet.dto.PlayerExibicaoDTO;
import com.pcktgroup.pckbet.exceptions.BusinessException;
import com.pcktgroup.pckbet.exceptions.RecursoNaoEncontradoException;
import com.pcktgroup.pckbet.model.Player;
import com.pcktgroup.pckbet.repository.PlayerRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerService {

    @Autowired
    private PlayerRepository playerRepository;

    public PlayerExibicaoDTO cadastrar(PlayerCadastroDTO dto){
        Player player = new Player();
        BeanUtils.copyProperties(dto, player);

        String telefonePadronizado = dto.telefone().replaceAll("\\D", "");
        player.setTelefone(telefonePadronizado);

        if (telefonePadronizado.length() != 11) {
            throw new BusinessException("Telefone inválido");
        }

        playerRepository.save(player);

        return toExibicao(player);
    }

    public List<PlayerExibicaoDTO> listar(){
        return playerRepository.findAll()
                .stream()
                .map(this::toExibicao)
                .toList();
    }

    public PlayerExibicaoDTO buscarPorId(Long id){
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Voluntário não encontrado com id: " + id
                ));
        return toExibicao(player);
    }

    public PlayerExibicaoDTO atualizar(Long id, PlayerCadastroDTO dto) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Voluntário não encontrado com id: " + id));
        BeanUtils.copyProperties(dto, player);
        player.setId(id);
        playerRepository.save(player);
        return toExibicao(player);
    }

    public void deletar(Long id) {
        if (!playerRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException(
                    "Voluntário não encontrado com id: " + id);
        }
        List<Player> player = playerRepository.findByid(id);
        if (!player.isEmpty()) {
            throw new IllegalStateException(
                    "Não é possível excluir o voluntário pois existem " +
                            player.size() + " relatório(s) vinculado(s) a ele. " +
                            "Exclua os relatórios primeiro.");
        }
        playerRepository.deleteById(id);
    }

    private PlayerExibicaoDTO toExibicao(Player player) {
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
