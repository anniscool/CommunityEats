//package au.edu.rmit.sept.webapp.userManagement.controllers;
//
//
//import static org.hamcrest.Matchers.containsString;
//import static org.mockito.Mockito.when;
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.never;
//import static org.mockito.ArgumentMatchers.any;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
//
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.test.web.servlet.MockMvc;
//import au.edu.rmit.sept.webapp.userManagement.repositories.UserRepository;
//import au.edu.rmit.sept.webapp.userManagement.models.User;
//import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf; //to bypass spring security
//
//import org.mockito.ArgumentCaptor;
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//@SpringBootTest
//@AutoConfigureMockMvc
//public class signUpControllerTest {
//
//    //the url path this test is aimed at
//    private static final String URL = "/signup";
//
//    //simulates browser sending GET/POST requests without actually starting a server
//    @Autowired
//    private MockMvc mvc;
//
//    //replaces real userRepository with a fake one
//    @MockBean
//    private UserRepository userRepository;
//
//    //fakes passwordEncoder
//    @MockBean
//    private PasswordEncoder passwordEncoder;
//
//    //helper method to submit signup with given password and expect a strength error
//    private void assertPasswordRejected(String password) throws Exception {
//
//        mvc.perform(post(URL).with(csrf())
//                .param("firstName", "New")
//                .param("lastName", "Cook")
//                .param("email", "newcook@email.com")
//                .param("password", password)
//                .param("confirmPassword", password)
//                .param("userType", "buyer") //cook requires additional address fields, which aren't being sent currently
//                .param("phoneNum", "0456899786")
//                .param("agreeTerms", "true"))
//                .andExpect(status().isOk())
//                .andExpect(content().string(containsString("Password must contain an uppercase letter, a number, and a special character.")));
//
//        verify(userRepository, never()).insertUser(any(User.class));
//    }
//
//
//    @Test
//    void shouldDisplaySignUpForm() throws Exception {
//        mvc.perform(get(URL)).andExpect(status().isOk()).andExpect(content().string(containsString("Join the table")));
//    }
//
//    @Test
//    void shouldRedirectToLoginUponValidSignup() throws Exception {
//
//        //when userRepository is called with this email, should return false [so signup can succeed]
//        when(userRepository.searchUserByEmail("newcook@email.com")).thenReturn(false);
//
//        //pretend the password also gets hashed; pretend "password123" returns "hashedPassword" upon hashing
//        when(passwordEncoder.encode("Password1!")).thenReturn("hashedPassword");
//
//        //simulating a browser submitting the signup form via POST
//        mvc.perform(post(URL).with(csrf())
//                .param("firstName", "New")
//                .param("lastName", "Cook")
//                .param("email", "newcook@email.com")
//                .param("password", "Password1!")
//                .param("confirmPassword", "Password1!")
//                .param("userType", "buyer") //cook requires additional address fields, which aren't being sent currently
//                .param("phoneNum", "0456899786")
//                .param("agreeTerms", "true"))
//                .andExpect(status().is3xxRedirection()) //verifies a redirection occurred; 3xxx redirect is HTTP status code for redirects
//                .andExpect(redirectedUrl("/login"));
//
//        verify(userRepository).insertUser(any(User.class));
//    }
//
//    //passwords don't mathc test
//    @Test
//    void shouldReturnToFormWhenPasswordsDontMatch() throws Exception {
//
//        //when userRepository is called with this email, should return false [so signup can succeed]
//        when(userRepository.searchUserByEmail("newcook@email.com")).thenReturn(false);
//
//        mvc.perform(post(URL).with(csrf())
//                .param("firstName", "New")
//                .param("lastName", "Cook")
//                .param("email", "newcook@email.com")
//                .param("password", "Password1!")
//                .param("confirmPassword", "Passowrd1!")
//                .param("userType", "buyer")
//                .param("phoneNum", "0456899786")
//                .param("agreeTerms", "true"))
//                .andExpect(status().isOk()) //no redirect occurs
//                .andExpect(content().string(containsString("Passwords do not match.")));
//
//        verify(userRepository, never()).insertUser(any(User.class));
//    }
//
//    //email is already in use
//    @Test
//    void emailAlreadyInUseShouldRejectAccountCreation() throws Exception {
//
//        //email already exists in db
//        when(userRepository.searchUserByEmail("newcook@email.com")).thenReturn(true);
//
//        mvc.perform(post(URL).with(csrf())
//                        .param("firstName", "New")
//                        .param("lastName", "Cook")
//                        .param("email", "newcook@email.com")
//                        .param("password", "Password1!")
//                        .param("confirmPassword", "Password1!")
//                        .param("userType", "buyer")
//                        .param("phoneNum", "0456899786")
//                        .param("agreeTerms", "true"))
//                .andExpect(status().isOk()) //no redirect occurs
//                .andExpect(content().string(containsString("An account with this email already exists.")));
//
//        verify(userRepository, never()).insertUser(any(User.class));
//    }
//
//    //sign up as a cook, but don't enter your address
//    @Test
//    void cookSignupMissingAddressFields() throws Exception {
//
//        //when userRepository is called with this email, should return false [so signup can succeed]
//        when(userRepository.searchUserByEmail("newcook@email.com")).thenReturn(false);
//
//        mvc.perform(post(URL).with(csrf())
//                        .param("firstName", "New")
//                        .param("lastName", "Cook")
//                        .param("email", "newcook@email.com")
//                        .param("password", "Password1!")
//                        .param("confirmPassword", "Password1!")
//                        .param("userType", "cook")
//                        .param("phoneNum", "0456899786")
//                        .param("agreeTerms", "true"))
//                //no street, postcode, or state params sent
//                .andExpect(status().isOk()) //no redirect occurs
//                .andExpect(content().string(containsString("Street address is required for cooks."))) //street error
//                .andExpect(content().string(containsString("Postcode is required for cooks."))) //postcode error
//                .andExpect(content().string(containsString("State is required for cooks."))); //state error
//
//        verify(userRepository, never()).insertUser(any(User.class));
//
//    }
//
//    //sign up as cook happy path:
//    @Test
//    void cookSignUpHappyPath() throws Exception {
//
//        //when userRepository is called with this email, should return false [so signup can succeed]
//        when(userRepository.searchUserByEmail("newcook@email.com")).thenReturn(false);
//
//        mvc.perform(post(URL).with(csrf())
//                        .param("firstName", "New")
//                        .param("lastName", "Cook")
//                        .param("email", "newcook@email.com")
//                        .param("password", "Password1!")
//                        .param("confirmPassword", "Password1!")
//                        .param("userType", "cook")
//                        .param("phoneNum", "0456899786")
//                        .param("agreeTerms", "true")
//                        .param("street", "12 Collins St")
//                        .param("postcode", "3000")
//                        .param("state", "VIC"))
//                .andExpect(status().is3xxRedirection()) //verifies a redirection occurred; 3xxx redirect is HTTP status code for redirects
//                .andExpect(redirectedUrl("/login"));
//
//        verify(userRepository).insertUser(any(User.class));
//    }
//
//    //test to ensure password is hashed before saivng
//    @Test
//    void passwordShouldBeHashedBeforeSaving() throws Exception {
//
//        when(userRepository.searchUserByEmail("newcook@email.com")).thenReturn(false);
//        when(passwordEncoder.encode("Password1!")).thenReturn("hashedPassword");
//
//        mvc.perform(post(URL).with(csrf())
//                        .param("firstName", "New")
//                        .param("lastName", "Cook")
//                        .param("email", "newcook@email.com")
//                        .param("password", "Password1!")
//                        .param("confirmPassword", "Password1!")
//                        .param("userType", "buyer") //cook requires additional address fields, which aren't being sent currently
//                        .param("phoneNum", "0456899786")
//                        .param("agreeTerms", "true"))
//                .andExpect(status().is3xxRedirection()) //verifies a redirection occurred; 3xxx redirect is HTTP status code for redirects
//                .andExpect(redirectedUrl("/login"));
//
//        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
//        verify(userRepository).insertUser(captor.capture());
//        assertEquals("hashedPassword", captor.getValue().getPassword());
//
//    }
//
//    //invalid email format
//    @Test
//    void invalidEmailShouldBeRejected() throws Exception {
//
//        mvc.perform(post(URL).with(csrf())
//                        .param("firstName", "New")
//                        .param("lastName", "Cook")
//                        .param("email", "notanemail")
//                        .param("password", "Password1!")
//                        .param("confirmPassword", "Password1!")
//                        .param("userType", "buyer")
//                        .param("phoneNum", "0456899786")
//                        .param("agreeTerms", "true"))
//                .andExpect(status().isOk()) //no redirect occurs
//                .andExpect(content().string(containsString("Must be a valid email.")));
//
//        verify(userRepository, never()).insertUser(any(User.class));
//
//    }
//
//    //password too small
//    @Test
//    void passwordInvalidLength() throws Exception {
//
//        mvc.perform(post(URL).with(csrf())
//                        .param("firstName", "New")
//                        .param("lastName", "Cook")
//                        .param("email", "newcook@email.com")
//                        .param("password", "Pass1!")
//                        .param("confirmPassword", "Pass1!")
//                        .param("userType", "buyer")
//                        .param("phoneNum", "0456899786")
//                        .param("agreeTerms", "true"))
//                .andExpect(status().isOk()) //no redirect occurs
//                .andExpect(content().string(containsString("Password must be at least 8 characters.")));
//
//        verify(userRepository, never()).insertUser(any(User.class));
//
//    }
//
//    //user doesn't click 'accept terms'
//    @Test
//    void omitAcceptTerms() throws Exception {
//
//        mvc.perform(post(URL).with(csrf())
//                        .param("firstName", "New")
//                        .param("lastName", "Cook")
//                        .param("email", "newcook@email.com")
//                        .param("password", "Password1!")
//                        .param("confirmPassword", "Password1!")
//                        .param("userType", "buyer")
//                        .param("phoneNum", "0456899786"))
//                .andExpect(status().isOk()) //no redirect occurs
//                .andExpect(content().string(containsString("You must agree to terms of service and privacy policy.")));
//
//        verify(userRepository, never()).insertUser(any(User.class));
//    }
//
//    //boundary test - password of 7 chars instead of 8
//    @Test
//    void passwordSevenCharsShouldBeRejected() throws Exception {
//
//        mvc.perform(post(URL).with(csrf())
//                        .param("firstName", "New")
//                        .param("lastName", "Cook")
//                        .param("email", "newcook@email.com")
//                        .param("password", "Pass12!")
//                        .param("confirmPassword", "Pass12!")
//                        .param("userType", "buyer")
//                        .param("phoneNum", "0456899786")
//                        .param("agreeTerms", "true"))
//                .andExpect(status().isOk()) //no redirect occurs
//                .andExpect(content().string(containsString("Password must be at least 8 characters.")));
//
//        verify(userRepository, never()).insertUser(any(User.class));
//
//    }
//
//
//
//    //no number in password
//    @Test
//    void passwordWithoutNumberFails() throws Exception {
//        assertPasswordRejected("Password!");
//    }
//
//    //no uppercase
//    @Test
//    void passwordWithoutUppercaseFails() throws Exception {
//        assertPasswordRejected("password1!");
//    }
//
//
//    //no special char
//    @Test
//    void passwordWithoutSpecialCharFails() throws Exception {
//        assertPasswordRejected("Password12");
//    }
//
//    //boundary test; password of exactly 8 chars is accepted
//    @Test
//    void password8CharsAccepted() throws Exception {
//
//        when(userRepository.searchUserByEmail("newcook@email.com")).thenReturn(false);
//        when(passwordEncoder.encode("Pass123!")).thenReturn("hashedPassword");
//
//        mvc.perform(post(URL).with(csrf())
//                        .param("firstName", "New")
//                        .param("lastName", "Cook")
//                        .param("email", "newcook@email.com")
//                        .param("password", "Pass123!")
//                        .param("confirmPassword", "Pass123!")
//                        .param("userType", "buyer") //cook requires additional address fields, which aren't being sent currently
//                        .param("phoneNum", "0456899786")
//                        .param("agreeTerms", "true"))
//                .andExpect(status().is3xxRedirection()) //verifies a redirection occurred; 3xxx redirect is HTTP status code for redirects
//                .andExpect(redirectedUrl("/login"));
//
//        verify(userRepository).insertUser(any(User.class));
//    }
//
//    //helper function for phoneNum tests
//
//    private void assertSignupPhoneRejected(String phone) throws Exception {
//
//        mvc.perform(post(URL).with(csrf())
//                        .param("firstName", "New")
//                        .param("lastName", "Cook")
//                        .param("email", "newcook@email.com")
//                        .param("password", "Password1!")
//                        .param("confirmPassword", "Password1!")
//                        .param("userType", "buyer")
//                        .param("phoneNum", phone)
//                        .param("agreeTerms", "true"))
//                .andExpect(status().isOk()) //no redirect occurs
//                .andExpect(content().string(containsString("Enter a valid 10-digit Australian phone number.")));
//
//        verify(userRepository, never()).insertUser(any(User.class));
//    }
//
//    //boundary test; 9 digits is 1 digit too short
//    @Test
//    void signupPhone9DigitsRejected() throws Exception {
//        assertSignupPhoneRejected("045689978");
//    }
//
//    //boundary test; 11 digits is 1 digit too long
//    @Test
//    void signupPhone11DigitsRejected() throws Exception {
//        assertSignupPhoneRejected("04568997867");
//    }
//
//    //email tests
//
//    //helper function for email
//    private void assertEmailRejected(String email) throws Exception {
//        mvc.perform(post(URL).with(csrf())
//                        .param("firstName", "New")
//                        .param("lastName", "Cook")
//                        .param("email", email)
//                        .param("password", "Password1!")
//                        .param("confirmPassword", "Password1!")
//                        .param("userType", "buyer")
//                        .param("phoneNum", "0412345678")
//                        .param("agreeTerms", "true"))
//                .andExpect(status().isOk()) //no redirect occurs
//                .andExpect(content().string(containsString("Must be a valid email.")));
//
//        verify(userRepository, never()).insertUser(any(User.class));
//
//    }
//
//    @Test
//    void emailWithoutDomainSuffixRejected() throws Exception {
//        assertEmailRejected("1@2");
//    }
//
//    @Test
//    void emailNotEndingInDotComRejected() throws Exception {
//        assertEmailRejected("user@email.org");
//    }
//
//
//}
