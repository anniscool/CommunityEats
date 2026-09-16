package au.edu.rmit.sept.webapp.userManagement;


import static org.hamcrest.Matchers.containsString;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.never;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import au.edu.rmit.sept.webapp.userManagement.signUp.UserRepository;
import au.edu.rmit.sept.webapp.userManagement.signUp.User;

@SpringBootTest
@AutoConfigureMockMvc
public class signUpControllerTest {

    //the url path this test is aimed at
    private static final String URL = "/signup";

    //simulates browser sending GET/POST requests without actually starting a server
    @Autowired
    private MockMvc mvc;

    //replaces real userRepository with a fake one
    @MockBean
    private UserRepository userRepository;

    //fakes passwordEncoder
    @MockBean
    private PasswordEncoder passwordEncoder;

    @Test
    void shouldDisplaySignUpForm() throws Exception {
        mvc.perform(get(URL)).andExpect(status().isOk()).andExpect(content().string(containsString("Join the table")));
    }

    @Test
    void shouldRedirectToLoginUponValidSignup() throws Exception {

        //when userRepository is called with this email, should return false [so signup can succeed]
        when(userRepository.searchUserByEmail("newcook@email.com")).thenReturn(false);

        //pretend the password also gets hashed
        when(passwordEncoder.encode("password123")).thenReturn("hashedPassword");

        //simulating a browser submitting the signup form via POST
        mvc.perform(post(URL)
                .param("firstName", "New")
                .param("lastName", "Cook")
                .param("email", "newcook@email.com")
                .param("password", "password123")
                .param("confirmPassword", "password123")
                .param("userType", "buyer") //cook requires additional address fields, which aren't being sent currently
                .param("phoneNum", "0456899786")
                .param("agreeTerms", "true"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));

        verify(userRepository).insertUser(any(User.class));
    }




}
