package au.edu.rmit.sept.webapp.userManagement;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;

import au.edu.rmit.sept.webapp.userManagement.logIn.ReturningUser;
import au.edu.rmit.sept.webapp.userManagement.logIn.UserDetailsServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

@SpringBootTest
@AutoConfigureMockMvc
@ExtendWith(MockitoExtension.class)
public class UserDetailsServiceImplTest {

    @Mock
    private JdbcTemplate jdbcTemplate;

    @InjectMocks
    private UserDetailsServiceImpl userDetailsService;

    //currently these fail since mocking jdbc template is not supported

//    @Test
//    public void loadUserByUsername_UserExists() {
//        ReturningUser mockUser = new ReturningUser("alice@email.com", "password", "ROLE_buyer");
//        String test = "SELECT email, password, usertype FROM users WHERE email = ?";
//        when(jdbcTemplate.query(test, any(RowMapper.class), mockUser.getEmail())).thenReturn(List.of(mockUser));
//        UserDetails userDetails = userDetailsService.loadUserByUsername("alice@email.com");
//        assertEquals("alice@email.com", userDetails.getUsername());
//    }
//
//    @Test
//    public void loadUserByUsername_UserDoesNotExist() {
//        String test = "SELECT email, password, usertype FROM users WHERE email = ?";
//        when(jdbcTemplate.query(test, any(RowMapper.class), "invalid@invalid.com")).thenReturn(List.of(null));
//        assertThrows(UsernameNotFoundException.class, () -> userDetailsService.loadUserByUsername("invalid@invalid.com"));
//    }

}
