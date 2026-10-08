//package au.edu.rmit.sept.webapp.userManagement.repositories;
//
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.*;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//
//import au.edu.rmit.sept.webapp.userManagement.models.ReturningUser;
//import au.edu.rmit.sept.webapp.userManagement.repositories.ReturningUserRepository;
//import au.edu.rmit.sept.webapp.userManagement.services.UserDetailsServiceImpl;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.test.web.servlet.MockMvc;
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertThrows;
//
//@SpringBootTest
//@AutoConfigureMockMvc
//public class UserDetailsServiceImplTest {
//
//    private static final String URL = "/login";
//
//    @Autowired
//    private MockMvc mvc;
//
//    @Mock
//    private ReturningUserRepository returningUserRepository;
//
//    @InjectMocks
//    private UserDetailsServiceImpl userDetailsService;
//
//    @BeforeEach
//    public void setup() {
//        MockitoAnnotations.openMocks(this);
//    }
//
//    @Test
//    public void loadUserByUsername_Exist() {
//        ReturningUser mockUser = new ReturningUser("alice@email.com", "password", "buyer");
//        when(returningUserRepository.findExistingUserByEmail("alice@email.com")).thenReturn(mockUser);
//        UserDetails userDetails = userDetailsService.loadUserByUsername("alice@email.com");
//        assertEquals("alice@email.com", userDetails.getUsername());
//        assertEquals("password", userDetails.getPassword());
//        assertEquals(1, userDetails.getAuthorities().size());
//    }
//
//    @Test
//    public void loadUserByUsername_DoesNotExist() {
//        when(returningUserRepository.findExistingUserByEmail("invalid@email.com")).thenReturn(null);
//        assertThrows(UsernameNotFoundException.class, () -> userDetailsService.loadUserByUsername("invalid@email.com"));
//    }
//
//}
