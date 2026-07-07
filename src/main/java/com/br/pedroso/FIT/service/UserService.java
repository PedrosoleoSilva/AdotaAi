package com.br.pedroso.FIT.service;

import com.br.pedroso.FIT.dto.UserDto.UserRequestDTO;
import com.br.pedroso.FIT.dto.UserDto.UserResponseDTO;
import com.br.pedroso.FIT.model.User;
import com.br.pedroso.FIT.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {


    private final UserRepository  repository;

    public UserService(UserRepository repository){
        this.repository = repository;
    }


    public UserResponseDTO salvarUser(UserRequestDTO requestUser){

        User users = new User();
        users.setNome(requestUser.getNome());
        users.setEmail(requestUser.getEmail());
        users.setTelefone(requestUser.getTelefone());
        users.setPassword(requestUser.getPassword());

        User salvarUsuario = this.repository.save(users);

        UserResponseDTO userResponse = new UserResponseDTO();

        userResponse.setNome(salvarUsuario.getNome());
        userResponse.setEmail(salvarUsuario.getEmail());
        userResponse.setTelefone(salvarUsuario.getTelefone());

        return userResponse;

    }


}
