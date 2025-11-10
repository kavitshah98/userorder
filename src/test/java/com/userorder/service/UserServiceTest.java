package com.userorder.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;

import com.userorder.dto.UserResponseDTO;
import com.userorder.model.User;
import com.userorder.repository.UserRepository;

public class UserServiceTest {
    
    @Mock
    private UserRepository userRepository; 

    @InjectMocks
    private UserService userService;

    @Mock
    private User user;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }
    
    @Test
    public void testAddUser() {
        when(userRepository.save(any(User.class))).thenReturn(user);
        UserResponseDTO result = userService.addUser(user);

        assertEquals(user.getId(), result.getId());
        assertEquals(user.getEmail(), result.getEmail());
        assertEquals(user.getName(), result.getName());
    }   
}
