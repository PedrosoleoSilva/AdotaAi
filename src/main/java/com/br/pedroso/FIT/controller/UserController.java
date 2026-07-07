package com.br.pedroso.FIT.controller;

import com.br.pedroso.FIT.dto.UserDto.UserRequestDTO;
import com.br.pedroso.FIT.dto.UserDto.UserResponseDTO;
import com.br.pedroso.FIT.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class UserController {

    private final UserService service;

    public UserController(UserService service){
        this.service = service;
    };

    @PostMapping()
    public ResponseEntity<UserResponseDTO> cadastrarUser(@Valid @RequestBody UserRequestDTO requestUser){
        UserResponseDTO responseUser = service.salvarUser(requestUser);
        return ResponseEntity.ok().body(responseUser);
    }

}
