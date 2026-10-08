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
//    ReturningUserRepository repo;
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
//}
