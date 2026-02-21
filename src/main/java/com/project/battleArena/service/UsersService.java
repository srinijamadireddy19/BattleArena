package com.project.battleArena.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.battleArena.repository.UsersRepository;
import com.project.battleArena.entity.Users;
import com.project.battleArena.exception.UserAlreadyExistsException;
import com.project.battleArena.exception.InvalidPasswordException;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.project.battleArena.dto.UserRequestDTO;
import com.project.battleArena.dto.UserResponseDTO;
import com.project.battleArena.dto.RegisterRequestDTO;
import com.project.battleArena.dto.RegisterResponseDTO;

@Service
public class UsersService {
    
    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private UserResponseDTO mapToResponseDTO(Users user) {

    }

    private UserRequestDTO mapToUserRequestDTO(RegisterRequestDTO registerRequestDTO) {
        UserRequestDTO userRequestDTO = new UserRequestDTO();
        userRequestDTO.setName(registerRequestDTO.getName());
        userRequestDTO.setEmail(registerRequestDTO.getEmail());
        userRequestDTO.setPassword(registerRequestDTO.getPassword());
        return userRequestDTO;
    }

    private User mapToUser(RegisterRequestDTO registerRequestDTO) {
        User user = new User();
        user.setName(registerRequestDTO.getName());
        user.setEmail(registerRequestDTO.getEmail());
        user.setPassword(registerRequestDTO.getPassword());
        return user;
    }

    private RegisterResponseDTO mapToRegisterResponseDTO(User user) {
        RegisterResponseDTO registerResponseDTO = new RegisterResponseDTO();
        registerResponseDTO.setId(user.getId());
        registerResponseDTO.setName(user.getName());
        registerResponseDTO.setEmail(user.getEmail());
        return registerResponseDTO;
    }
    



    private boolean validatePassword(String password) {
        String regex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,20}$";
        return password.matches(regex);
    }

    public RegisterResponseDTO registerUser(RegisterRequestDTO registerRequestDTO) {

        if (usersRepository.existsByEmail(registerRequestDTO.getEmail())) {
            throw new UserAlreadyExistsException("User already exists");
        }

        if (!validatePassword(registerRequestDTO.getPassword())) {
            throw new InvalidPasswordException("Invalid password");
        }

        User user = mapToUser(registerRequestDTO);
        user.setName(registerRequestDTO.getName());
        user.setEmail(registerRequestDTO.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequestDTO.getPassword()));
        user.setRole(Role.CANDIDATE);
        //check if date is automatically set. now i am assuming it will be set

        User savedUser = usersRepository.save(user);

        return mapToRegisterResponseDTO(savedUser);


    }

}
