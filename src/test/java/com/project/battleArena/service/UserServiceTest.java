package com.project.battleArena.service;

import com.project.battleArena.dto.RegisterRequestDTO;
import com.project.battleArena.entity.Role;
import com.project.battleArena.entity.Users;
import com.project.battleArena.exception.UserAlreadyExistsException;
import com.project.battleArena.repository.UsersRepository;
import com.project.battleArena.dto.RegisterResponseDTO;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.project.battleArena.exception.InvalidPasswordException;


import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    
    @Mock 
    private UsersRepository usersRepository;

    @InjectMocks
    private UsersService usersService;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Test 
    public void registerUserTest_whenUserGivesValidDetails_UserShouldBeRegisteredSuccessfully() {
        RegisterRequestDTO registerRequestDTO = new RegisterRequestDTO();
        registerRequestDTO.setName("John Doe");
        registerRequestDTO.setEmail("johndoe@abc.com");
        registerRequestDTO.setPassword("Password@123");


        Users savedUser = new Users();
        savedUser.setId(1L);
        savedUser.setName("John Doe");
        savedUser.setEmail("johndoe@abc.com");
        savedUser.setPassword("encodedPassword");
        savedUser.setRole(Role.CANDIDATE);

        when(usersRepository.existsByEmail("johndoe@abc.com")).thenReturn(false);
        when(passwordEncoder.encode("Password@123")).thenReturn("encodedPassword");
        when(usersRepository.save(any(Users.class))).thenReturn(savedUser);

        RegisterResponseDTO response = usersService.registerUser(registerRequestDTO);

        assertNotNull(response);
        assertEquals("John Doe", response.getName());
        assertEquals("johndoe@abc.com", response.getEmail());

        verify(usersRepository, times(1)).existsByEmail("johndoe@abc.com");
        verify(passwordEncoder, times(1)).encode("Password@123");
        verify(usersRepository, times(1)).save(any(Users.class));
               
        
    }

    @Test
    public void registerUserTest_whenEmailExists_ShouldThrowException() {
        RegisterRequestDTO registerRequestDTO = new RegisterRequestDTO();
        registerRequestDTO.setName("John Doe");
        registerRequestDTO.setEmail("johndoe@abc.com");
        registerRequestDTO.setPassword("Password@123");

        when(usersRepository.existsByEmail("johndoe@abc.com")).thenReturn(true);

        assertThrows(UserAlreadyExistsException.class, () -> usersService.registerUser(registerRequestDTO));

        verify(usersRepository, times(1)).existsByEmail("johndoe@abc.com");
    }

    @Test
    public void registerUserTest_whenPasswordIsInvalid_shouldThrowException() {
        RegisterRequestDTO registerRequestDTO = new RegisterRequestDTO();
        registerRequestDTO.setName("John Doe");
        registerRequestDTO.setEmail("johndoe@abc.com");
        registerRequestDTO.setPassword("password");

        when(usersRepository.existsByEmail("johndoe@abc.com")).thenReturn(false);
        when(passwordEncoder.encode("password")).thenReturn("encodedPassword");
        assertThrows(InvalidPasswordException.class, () -> usersService.registerUser(registerRequestDTO));

        verify(usersRepository, times(1)).existsByEmail("johndoe@abc.com");
        verify(passwordEncoder, times(0)).encode(any());
    }
}
