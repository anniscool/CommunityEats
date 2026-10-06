package au.edu.rmit.sept.webapp.admin.repositories;

import au.edu.rmit.sept.webapp.userManagement.models.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;

import au.edu.rmit.sept.webapp.userManagement.repositories.UserRepository;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional //reverts db state after each test

public class adminRepositoryTests {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        jdbcTemplate.update("DELETE FROM users WHERE email LIKE '%@email.com'");
    }

    //helper (makes a user and returns their id)
    private int makeUser(String email, String userType) {
        User user = new User();

        user.setFirstName("Test");
        user.setLastName("User");
        user.setEmail(email);
        user.setPassword("hashedPassword");
        user.setUserType(userType);
        user.setPhoneNum("0412345678");

        userRepository.insertUser(user);

        return adminRepository.findUserByEmail(email).getId();
    }

    //finding a user by their email will return that user
    @Test
    void shouldFindUserByEmail() {

        makeUser("find@email.com", "buyer");

        User found = adminRepository.findUserByEmail("find@email.com");
        assertEquals("find@email.com", found.getEmail());
    }

    //adding a strike will bump count from 0 to 1
    @Test
    void shouldAddStrike() {

        int id = makeUser("strike@email.com", "cook");

        adminRepository.addStrike(id);

        assertEquals(1, adminRepository.getStrikes(id));
    }

    //an admin can't be striked
    @Test
    void adminNoStrikes() {

        int id = makeUser("admin@email.com", "admin");

        adminRepository.addStrike(id);

        assertEquals(0, adminRepository.getStrikes(id));
    }

    //deleting a user removes them from databse
    @Test
    void shouldDeleteUser() {

        int id = makeUser("delete@email.com", "buyer");

        adminRepository.deleteUser(id);

        assertFalse(userRepository.searchUserByEmail("delete@email.com"));
    }

}
