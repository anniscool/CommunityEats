package au.edu.rmit.sept.webapp.userManagement.controllers;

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

import au.edu.rmit.sept.webapp.userManagement.signUp.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import au.edu.rmit.sept.webapp.userManagement.logIn.ReturningUserRepository;
import au.edu.rmit.sept.webapp.userManagement.signUp.User;

@SpringBootTest
@AutoConfigureMockMvc
public class buyerProfileControllerTests {

    //the url path this test is aimed at
    private static final String URL = "/buyerProfile";

    //simulates browser sending GET/POST requests without actually starting a server
    @Autowired
    private MockMvc mvc;

    //replaces real userRepository with a fake one
    @MockBean
    private ReturningUserRepository returningUserRepository;

//    @Test
//    void shouldDisplayBuyerProfile() throws Exception {
//        User buyer = new User();
//        buyer.setFirstName("Alice");
//        buyer.setLastName("Brown");
//        mvc.perform(get(URL).sessionAttr("buyer", buyer)).andExpect(status().isOk()).andExpect(content().string(containsString("Alice Brown")));
//    }

}
