package net.engineeringdigest.journalapp.service;

import net.engineeringdigest.journalapp.entity.User;
import net.engineeringdigest.journalapp.repository.UserRepo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserDetailsServiceImplTest {

    @InjectMocks
    private UserDetailsServiceImpl userDetailsService;

    @Mock
    private UserRepo userRepo;

    @Test
    void loadUserByUserNameTest() {
        // Arrange
        User mockUser = User.builder()
                .userName("Neeraj")
                .roles(new ArrayList<>())
                .password("Neeraj")
                .build();

        when(userRepo.findByUserName(anyString())).thenReturn(mockUser);

        // Act
        UserDetails user = userDetailsService.loadUserByUsername("Neeraj");

        // Assert
        assertNotNull(user);
        assertEquals("Neeraj", user.getUsername());
    }

    @Test
    void loadUserByUserNameTest_UserNotFound() {
        // Arrange
        when(userRepo.findByUserName(anyString())).thenReturn(null);

        // Act & Assert
        assertThrows(UsernameNotFoundException.class,
                () -> userDetailsService.loadUserByUsername("Unknown"));
    }
}