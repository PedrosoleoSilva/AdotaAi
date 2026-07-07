package com.br.pedroso.FIT.dto.UserDto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserRequestDTO {

    private Long id;

    private String nome;

    private String email;

    private String password;

    private String telefone;

    private LocalDateTime criadoEm;
}
