package com.pcktgroup.pckbet.controller;

import com.pcktgroup.pckbet.dto.PlayerCadastroDTO;
import com.pcktgroup.pckbet.dto.PlayerExibicaoDTO;
import com.pcktgroup.pckbet.service.PlayerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/player")
public class PlayerController {

    @Autowired
    private PlayerService playerService;


    @PostMapping
    public ResponseEntity<PlayerExibicaoDTO> cadastrar(
            @Valid @RequestBody PlayerCadastroDTO dto
            ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(playerService.cadastrar(dto));
    }
}
