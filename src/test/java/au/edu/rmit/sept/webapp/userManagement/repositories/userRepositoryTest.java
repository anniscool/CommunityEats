package au.edu.rmit.sept.webapp.userManagement.repositories;

import static org.junit.jupiter.api.Assertions.*;

import au.edu.rmit.sept.webapp.userManagement.signUp.User;
import au.edu.rmit.sept.webapp.userManagement.signUp.UserRepository;
import org.flywaydb.core.Flyway;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.jdbc.core.JdbcTemplate;


@SpringBootTest
public class userRepositoryTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        jdbcTemplate.update("DELETE FROM users WHERE email LIKE '%@email.com'");
    }

    //signup a new user and search for them in db
    @Test
    void shouldInsertUserAndFindByEmail() {

        User user = new User();

        user.setFirstName("Test");
        user.setLastName("User");
        user.setEmail("testuser@email.com");
        user.setPassword("hashedPassword");
        user.setUserType("buyer");
        user.setPhoneNum("0412345678");

        userRepository.insertUser(user);

        User found = userRepository.findByEmail("testuser@email.com");
        assertEquals("Test", found.getFirstName());
        assertEquals("testuser@email.com", found.getEmail());
    }



    //if user exists, searching them up via email returns true
    @Test
    void shouldReturnTrueIfEmailInUse() {

        User user = new User();

        user.setFirstName("Existing");
        user.setLastName("Person");
        user.setEmail("existing@email.com");
        user.setPassword("hashedPassword");
        user.setUserType("buyer");
        user.setPhoneNum("0412345678");

        userRepository.insertUser(user);

        assertTrue(userRepository.searchUserByEmail("existing@email.com"));
    }


    //if user doesn't exist, searching them up via email should return false.
    @Test
    void shouldReturnFalseIfEmailNotExists() {
        assertFalse(userRepository.searchUserByEmail("nobody@email.com"));
    }

}