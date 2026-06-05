package com.pcktgroup.pckbet.dto;

import java.time.LocalDate;

public record PlayerExibicaoDTO(
        Long id,
        String name,
        String email,
        String telefone,
        LocalDate dt_nascimento,
        LocalDate dt_criacao_cconta) {
}
