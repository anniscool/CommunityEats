package au.edu.rmit.sept.webapp.userManagement.controllers;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.never;
import static org.mockito.ArgumentMatchers.any;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import au.edu.rmit.sept.webapp.userManagement.repositories.ReturningUserRepository;
import au.edu.rmit.sept.webapp.userManagement.models.User;
import au.edu.rmit.sept.webapp.userManagement.repositories.UserRepository;

@SpringBootTest
@AutoConfigureMockMvc
public class buyerProfileControllerTests {

    @MockBean
    private UserRepository userRepository;


    //the url path this test is aimed at
    private static final String URL = "/buyerProfile";

    //simulates browser sending GET/POST requests without actually starting a server
    @Autowired
    private MockMvc mvc;

    //replaces real userRepository with a fake one
    @MockBean
    private ReturningUserRepository returningUserRepository;

    @Test
    @WithMockUser(username = "alice@test.com", roles = "buyer")
    void shouldDisplayBuyerProfilePage() throws Exception {
        User buyer = new User();
        buyer.setFirstName("Alice");
        buyer.setLastName("James");
        buyer.setPhoneNum("0412345678");

        when(userRepository.findByEmail("alice@test.com")).thenReturn(buyer);
        mvc.perform(get(URL)).andExpect(status().isOk()).andExpect(content().string(containsString("Alice James")));
    }

    @Test
    @WithMockUser(username = "alice@test.com", roles = "buyer")
    void shouldUpdateBuyerProfile() throws Exception {
        User buyer = new User();
        buyer.setEmail("alice@test.com");

        when(userRepository.findByEmail("alice@test.com")).thenReturn(buyer);

        mvc.perform(post(URL).with(csrf())
                        .param("firstName", "Alice")
                        .param("lastName", "James")
                        .param("phoneNum", "0412345678"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Alice")));

        verify(returningUserRepository).updateBuyerProfile(any(User.class));

    }

    @Test
    @WithMockUser(username = "alice@test.com", roles = "buyer")
    void shouldRejectFirstNameEmpty() throws Exception {

        User buyer = new User();
        buyer.setEmail("alice@test.com");

        when(userRepository.findByEmail("alice@test.com")).thenReturn(buyer);

        mvc.perform(post(URL).with(csrf())
                        .param("firstName", "")
                        .param("lastName", "James")
                        .param("phoneNum", "0412345678"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("First name is a required field")));

        verify(returningUserRepository, never()).updateBuyerProfile(any(User.class));

    }

    @Test
    @WithMockUser(username = "alice@test.com", roles = "buyer")
    void shouldRejectLastNameEmpty() throws Exception {

        User buyer = new User();
        buyer.setEmail("alice@test.com");

        when(userRepository.findByEmail("alice@test.com")).thenReturn(buyer);

        mvc.perform(post(URL).with(csrf())
                        .param("firstName", "Alice")
                        .param("lastName", "")
                        .param("phoneNum", "0412345678"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Last name is a required field")));

        verify(returningUserRepository, never()).updateBuyerProfile(any(User.class));

    }

    @Test
    @WithMockUser(username = "alice@test.com", roles = "buyer")
    void shouldRejectPhoneNumberEmpty() throws Exception {

        User buyer = new User();
        buyer.setEmail("alice@test.com");

        when(userRepository.findByEmail("alice@test.com")).thenReturn(buyer);

        mvc.perform(post(URL).with(csrf())
                        .param("firstName", "Alice")
                        .param("lastName", "James")
                        .param("phoneNum", ""))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Phone number is a required field")));

        verify(returningUserRepository, never()).updateBuyerProfile(any(User.class));

    }

    @Test
    @WithMockUser(username = "alice@test.com", roles = "buyer")
    void shouldRejectPhoneNumberLessThan10Digits() throws Exception {

        User buyer = new User();
        buyer.setEmail("alice@test.com");

        when(userRepository.findByEmail("alice@test.com")).thenReturn(buyer);

        mvc.perform(post(URL).with(csrf())
                        .param("firstName", "Alice")
                        .param("lastName", "James")
                        .param("phoneNum", "0412345"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Enter a valid phone number (8 to 10 digits).")));

        verify(returningUserRepository, never()).updateBuyerProfile(any(User.class));

    }

    @Test
    @WithMockUser(username = "alice@test.com", roles = "buyer")
    void shouldRejectPhoneNumberMoreThan10Digits() throws Exception {

        User buyer = new User();
        buyer.setEmail("alice@test.com");

        when(userRepository.findByEmail("alice@test.com")).thenReturn(buyer);

        mvc.perform(post(URL).with(csrf())
                        .param("firstName", "Alice")
                        .param("lastName", "James")
                        .param("phoneNum", "04123456789"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Enter a valid phone number (8 to 10 digits).")));

        verify(returningUserRepository, never()).updateBuyerProfile(any(User.class));

    }

    @Test
    @WithMockUser(username = "alice@test.com", roles = "buyer")
    void shouldRejectPhoneNumberWithLetters() throws Exception {

        User buyer = new User();
        buyer.setEmail("alice@test.com");

        when(userRepository.findByEmail("alice@test.com")).thenReturn(buyer);

        mvc.perform(post(URL).with(csrf())
                        .param("firstName", "Alice")
                        .param("lastName", "James")
                        .param("phoneNum", "04123abcde"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Enter a valid phone number (8 to 10 digits).")));

        verify(returningUserRepository, never()).updateBuyerProfile(any(User.class));

    }

//    @Test
//    @WithMockUser(username = "alice@test.com", roles = "buyer")
//    void shouldRejectPhoneNumberWithSpace() throws Exception {
//
//        User buyer = new User();
//        buyer.setEmail("alice@test.com");
//
//        when(userRepository.findByEmail("alice@test.com")).thenReturn(buyer);
//
//        mvc.perform(post(URL).with(csrf())
//                        .param("firstName", "Alice")
//                        .param("lastName", "James")
//                        .param("phoneNum", "04123 45678"))
//                .andExpect(status().isOk())
//                .andExpect(content().string(containsString("Phone number must only include digits, must be 10 digits in length and cannot include white spaces")));
//
//        verify(returningUserRepository, never()).updateBuyerProfile(any(User.class));
//
//    }

    @Test
    @WithMockUser(username = "alice@test.com", roles = "buyer")
    void shouldRejectFirstNameWithSpace() throws Exception {

        User buyer = new User();
        buyer.setEmail("alice@test.com");

        when(userRepository.findByEmail("alice@test.com")).thenReturn(buyer);

        mvc.perform(post(URL).with(csrf())
                        .param("firstName", "Al ice")
                        .param("lastName", "James")
                        .param("phoneNum", "0412345678"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("First name cannot include any digits or whitespace")));

        verify(returningUserRepository, never()).updateBuyerProfile(any(User.class));

    }

    @Test
    @WithMockUser(username = "alice@test.com", roles = "buyer")
    void shouldRejectLastNameWithSpace() throws Exception {

        User buyer = new User();
        buyer.setEmail("alice@test.com");

        when(userRepository.findByEmail("alice@test.com")).thenReturn(buyer);

        mvc.perform(post(URL).with(csrf())
                        .param("firstName", "Alice")
                        .param("lastName", "Ja mes")
                        .param("phoneNum", "0412345678"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Last name cannot include any digits or whitespace")));

        verify(returningUserRepository, never()).updateBuyerProfile(any(User.class));

    }

    @Test
    @WithMockUser(username = "alice@test.com", roles = "buyer")
    void shouldRejectFirstNameWithNumber() throws Exception {

        User buyer = new User();
        buyer.setEmail("alice@test.com");

        when(userRepository.findByEmail("alice@test.com")).thenReturn(buyer);

        mvc.perform(post(URL).with(csrf())
                        .param("firstName", "Al5ice")
                        .param("lastName", "James")
                        .param("phoneNum", "0412345678"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("First name cannot include any digits or whitespace")));

        verify(returningUserRepository, never()).updateBuyerProfile(any(User.class));

    }

    @Test
    @WithMockUser(username = "alice@test.com", roles = "buyer")
    void shouldRejectLastNameWithNumber() throws Exception {

        User buyer = new User();
        buyer.setEmail("alice@test.com");

        when(userRepository.findByEmail("alice@test.com")).thenReturn(buyer);

        mvc.perform(post(URL).with(csrf())
                        .param("firstName", "Alice")
                        .param("lastName", "Ja5mes")
                        .param("phoneNum", "0412345678"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Last name cannot include any digits or whitespace")));

        verify(returningUserRepository, never()).updateBuyerProfile(any(User.class));

    }

    @Test
    @WithMockUser(username = "alice@test.com", roles = "buyer")
    void shouldDisplayDeactivateUserButton() throws Exception {
        User buyer = new User();
        buyer.setId(1);
        buyer.setEmail("alice@test.com");

        when(userRepository.findByEmail("alice@test.com")).thenReturn(buyer);

        mvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Deactivate my buyer account")));
    }

    @Test
    @WithMockUser(username = "buyer@test.com", roles = "buyer")
    void shouldDeactivateUser() throws Exception {

        User buyer = new User();
        buyer.setId(3);
        buyer.setEmail("buyer@test.com");

        when(userRepository.findByEmail("buyer@test.com")).thenReturn(buyer);

        mvc.perform(post("/buyerProfile/deactivate").with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login?logout"));

        verify(returningUserRepository).deactivateUser(3);
    }

    @Test
    @WithMockUser(username = "alice@test.com", roles = "buyer")
    void shouldShowZeroStrikes() throws Exception {
        User buyer = new User();
        buyer.setId(1);
        buyer.setEmail("alice@test.com");
        buyer.setStrikes(0);

        when(userRepository.findByEmail("alice@test.com")).thenReturn(buyer);

        mvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("0")))
                .andExpect(content().string(containsString("Private account information — only visible to you.")))
        ;

    }

    @Test
    @WithMockUser(username = "alice@test.com", roles = "buyer")
    void shouldShow1Strike() throws Exception {
        User buyer = new User();
        buyer.setId(1);
        buyer.setEmail("alice@test.com");
        buyer.setStrikes(1);

        when(userRepository.findByEmail("alice@test.com")).thenReturn(buyer);

        mvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("1")))
                .andExpect(content().string(containsString("Private account information — only visible to you.")))
                .andExpect(content().string(containsString("You have strikes recorded on your account.")))
        ;

    }

}
