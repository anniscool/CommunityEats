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
//    @Test
//    void shouldInsertUserAndFindByEmail() {
//
//        User user = new User();
//
//        user.setFirstName("Test");
//        user.setLastName("User");
//        user.setEmail("testuser@email.com");
//        user.setPassword("hashedPassword");
//        user.setUserType("buyer");
//        user.setPhoneNum("0412345678");
//
//        userRepository.insertUser(user);
//
//        User found = userRepository.findByEmail("testuser@email.com");
//        assertEquals("Test", found.getFirstName());
//        assertEquals("testuser@email.com", found.getEmail());
//    }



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


//    @Test
//    void shouldUpdateCookProfileInDatabase() throws Exception {
//
//        User cook = new User();
//        cook.setFirstName("Old");
//        cook.setLastName("Cook");
//        cook.setEmail("cook@email.com");
//        cook.setPassword("hashedPassword");
//        cook.setUserType("cook");
//        cook.setPhoneNum("0412345678");
//        cook.setStreet("12 Collins St");
//        cook.setPostcode("3000");
//        cook.setState("VIC");
//
//        userRepository.insertUser(cook);
//
//        User saved = userRepository.findByEmail("cook@email.com");
//
//        saved.setFirstName("New");
//        saved.setCity("Melbourne");
//        saved.setBio("Updated bio");
//        saved.setStreet("1 New St");
//        saved.setPostcode("3001");
//        saved.setState("NSW");
//
//        userRepository.updateCookProfile(saved);
//
//        User updated = userRepository.findByEmail("cook@email.com");
//        assertEquals("New", updated.getFirstName());
//        assertEquals("Melbourne", updated.getCity());
//        assertEquals("Updated bio", updated.getBio());
//        assertEquals("1 New St", updated.getStreet());
//        assertEquals("3001", updated.getPostcode());
//        assertEquals("NSW", updated.getState());
//    }

//    @Test
//    void shouldStoreCookAddressOnInsert() {
//
//        User cook = new User();
//        cook.setFirstName("Addr");
//        cook.setLastName("Cook");
//        cook.setEmail("addrcook@email.com");
//        cook.setPassword("hashedPassword");
//        cook.setUserType("cook");
//        cook.setPhoneNum("0412345678");
//        cook.setStreet("12 Collins St");
//        cook.setPostcode("3000");
//        cook.setState("VIC");
//
//        userRepository.insertUser(cook);
//
//        User found = userRepository.findByEmail("addrcook@email.com");
//        assertEquals("12 Collins St", found.getStreet());
//        assertEquals("3000", found.getPostcode());
//        assertEquals("VIC", found.getState());
//
//    }

    // GET TESTS FOR COOK PROFILE

    // get cook profile information successfully
    @Test
    void getCookProfileSuccess() {

    }

    // get cook profile information for the right user id
    @Test
    void getCookProfileForCorrectUserIdSuccess() {

    }

    // get cook profile with non-existent user id
    @Test
    void getCookProfileForNonExistingUserShouldFail() {

    }

    // invalid/negative user id should fail
    @Test
    void getCookProfileWithNegativeUserIdShouldFail() {

    }

    // zero user id should fail
    @Test
    void getCookProfileWithZeroUserIdShouldFail() {

    }

    // returned cook profile contains correct personal information
    @Test
    void getCookProfileReturnsCorrectPersonalInformation() {

    }

    // returned cook profile contains correct cuisines
    @Test
    void getCookProfileReturnsCorrectCuisines() {

    }

    // returned cook profile contains correct rating
    @Test
    void getCookProfileReturnsCorrectRating() {

    }

    // returned cook profile contains correct address/location information
    @Test
    void getCookProfileReturnsCorrectAddress() {

    }

    // cook profile with optional null fields can still be retrieved
    @Test
    void getCookProfileWithNullOptionalFieldsSuccess() {

    }
}