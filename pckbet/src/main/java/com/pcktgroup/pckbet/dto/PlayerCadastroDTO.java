package com.pcktgroup.pckbet.dto;

import jakarta.validation.constraints.*;
import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.br.CPF;

import java.time.LocalDate;

public record PlayerCadastroDTO(
     @NotBlank(message = "Nome é obrigatório.")
     @Size(max = 70, message = "O nome de ter no maximo {max} caracteres.")
     String name,

     @NotBlank(message = "Uma senha é obrigatória.")
     @Length(min = 4, max = 20, message = "A senha deve ter entre {min} e {max} dígitos.")
     String senha,


     @CPF(message = "CPF inválido.")
     @NotBlank(message = "Cpf é obrigatório")
     String cpf,

     @Email(message = "Formato de email inválido.")
     @NotBlank(message = "Email é obrigatório")
     String email,

     String telefone,

     @Past(message = "Idade inválida")
     LocalDate dt_nascimento,

     @NotBlank(message = "O status não deve ser vazio.")
     Character ativo){

}
