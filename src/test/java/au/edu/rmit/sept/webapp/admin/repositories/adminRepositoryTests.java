package au.edu.rmit.sept.webapp.admin.repositories;

import au.edu.rmit.sept.webapp.userManagement.models.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;

import au.edu.rmit.sept.webapp.userManagement.repositories.UserRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Optional;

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

    //testing the findAllUsers
    @Test
    void shouldReturnAllUsers() {
        User user1 = new User();
        user1.setFirstName("Test");
        user1.setLastName("User");
        user1.setEmail("email@test.com");
        user1.setPassword("hashedPassword");
        user1.setUserType("cook");
        user1.setPhoneNum("0412345678");

        userRepository.insertUser(user1);

        User user2 = new User();

        user2.setFirstName("Test2");
        user2.setLastName("User2");
        user2.setEmail("test@email.com");
        user2.setPassword("hashedPassword2");
        user2.setUserType("buyer");
        user2.setPhoneNum("0487654321");

        userRepository.insertUser(user2);

        List<User> allUsers = adminRepository.findAllUsers();

        //should be 7 since it includes the default 5 users in the db
        assertEquals(7, allUsers.size());

    }

    //testing the delete and findAll tgt
    @Test
    void shouldDeleteUserAndShouldUpdateInDB() {

        int id = makeUser("delete@email.com", "buyer");

        List<User> allUsers = adminRepository.findAllUsers();

        assertEquals(6, allUsers.size());

        adminRepository.deleteUser(id);

        List<User> allUsers2 = adminRepository.findAllUsers();

        assertEquals(5, allUsers2.size());

    }

    //looking up a buyer of a review returns the review's buyerID
    @Test
    void shouldGetBuyerIdFromReviewId() {

        int reviewId = jdbcTemplate.queryForObject("SELECT id FROM Reviews LIMIT 1", Integer.class);
        int expectedBuyerId = jdbcTemplate.queryForObject(
                "SELECT buyerID FROM Reviews WHERE id = ?", Integer.class, reviewId);

        assertEquals(expectedBuyerId, adminRepository.getBuyerIdByReviewId(reviewId).get());
    }

    //clearing review sets the text to null
    @Test
    void shouldClearReview() {

        int reviewId = jdbcTemplate.queryForObject("SELECT id FROM Reviews LIMIT 1", Integer.class);

        adminRepository.adminClearReviewById(reviewId);

        String review = jdbcTemplate.queryForObject(
                "SELECT review from Reviews WHERE id = ?", String.class, reviewId);
        assertNull(review);
    }
}
