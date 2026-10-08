//package au.edu.rmit.sept.webapp.userManagement.repositories;
//
//import au.edu.rmit.sept.webapp.userManagement.repositories.ReturningUserRepository;
//import au.edu.rmit.sept.webapp.userManagement.models.User;
//import org.flywaydb.core.Flyway;
//import org.junit.jupiter.api.AfterEach;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.Mock;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.jdbc.core.JdbcTemplate;
//
//import javax.sql.DataSource;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//@SpringBootTest
//public class returningUserRepositoryTests {
//
//    @Autowired
//    private JdbcTemplate jdbcTemplate;
//
//    @Autowired
//    private ReturningUserRepository repo;
//
//    @Autowired
//    private UserRepository userRepository;
//
//    @BeforeEach
//    void setUp() {
//        jdbcTemplate.update("DELETE FROM users WHERE email LIKE '%@email.com'");
//    }
//
//    @Test
//    void shouldFindUser() {
//        User userFound = this.repo.findUserByEmail("buyer@test.com");
//        assertEquals("Jack", userFound.getFirstName());
//    }
//
//    @Test
//    void shouldUpdateBuyerProfile() {
//        User user = this.repo.findUserByEmail("buyer@test.com");
//
//        user.setFirstName("Jackson");
//        user.setLastName("Jones");
//        user.setPhoneNum("0412345678");
//
//        this.repo.updateBuyerProfile(user);
//
//        User updated = this.repo.findUserByEmail("buyer@test.com");
//
//        assertAll(
//                () -> assertEquals("Jackson", updated.getFirstName()),
//                () -> assertEquals("Jones", updated.getLastName()),
//                () -> assertEquals("0412345678", updated.getPhoneNum())
//        );
//    }
//
//    @Test
//    void shouldDeactivateUser() {
//        User user = new User();
//
//        user.setFirstName("Test2");
//        user.setLastName("User2");
//        user.setEmail("test@email.com");
//        user.setPassword("hashedPassword2");
//        user.setUserType("buyer");
//        user.setPhoneNum("0487654321");
//
//        userRepository.insertUser(user);
//
//        User buyer = repo.findUserByEmail(user.getEmail());
//
//        repo.deactivateUser(buyer.getId());
//
//        assertFalse(userRepository.searchUserByEmail(user.getEmail()));
//    }
//
//}
