package com.userorder.repository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.userorder.model.User;

@DataJpaTest
public class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    @DisplayName("Should be able to save and find user")
    public void shouldSaveAndFindUser() {
        User user = new User("Testing","testing@testing.com");
        
        userRepository.save(user);

        List<User> users = userRepository.findAll();

        assertEquals(1, users.size());
        assertTrue(users.get(0).getName().equals("Testing"));
        assertTrue(users.get(0).getEmail().equals("testing@testing.com"));
    }  
}
