package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void shouldCreateUserSuccessfully() {

        User user = new User();
        user.setEmail("test@test.com");
        user.setBirthday(LocalDate.of(2000, 1, 1));
        user.setPhoneNumber("06 12-34-56-78");

        when(userRepository.findByEmail("test@test.com")).thenReturn(null);
        when(userRepository.save(any(User.class))).thenReturn(user);

        User result = userService.createUser(user);

        assertNotNull(result);
        assertEquals("0612345678", result.getPhoneNumber());
    }

    @Test
    void shouldThrowExceptionWhenEmailAlreadyExists() {

        User user = new User();
        user.setEmail("test@test.com");

        when(userRepository.findByEmail("test@test.com"))
                .thenReturn(new User());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> userService.createUser(user)
        );

        assertEquals("Email already used", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenUserUnder18() {

        User user = new User();
        user.setEmail("test@test.com");
        user.setBirthday(LocalDate.now().minusYears(10));

        when(userRepository.findByEmail("test@test.com")).thenReturn(null);

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> userService.createUser(user)
        );

        assertEquals("user is under 18", exception.getMessage());
    }

    @Test
    void getAllUsers() {
    }

    @Test
    void getUserById() {
    }

    @Test
    void updateUser() {
    }

    @Test
    void deleteAllUsers() {
    }

    @Test
    void deleteById() {
    }
}