//package au.edu.rmit.sept.webapp.userManagement.controllers;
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
//import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
//
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.security.test.context.support.WithMockUser;
//import org.springframework.test.web.servlet.MockMvc;
//
//import au.edu.rmit.sept.webapp.userManagement.models.User;
//import au.edu.rmit.sept.webapp.userManagement.repositories.UserRepository;
//import org.mockito.ArgumentCaptor;
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//import static org.mockito.Mockito.times;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
//import static org.junit.jupiter.api.Assertions.assertTrue;
//
//import org.springframework.mock.web.MockHttpSession;
//import au.edu.rmit.sept.webapp.admin.repositories.AdminRepository;
//
//@SpringBootTest
//@AutoConfigureMockMvc
//public class cookProfileControllerTest {
//
//    //the url path this test is aimed at
//    private static final String URL = "/cookProfile";
//
//    // viewing cook profile url
//    private static final String VIEW_URL = "/cookProfile/view/{userId}";
//
//    //simulates browser sending GET/POST requests without actually starting a server
//    @Autowired
//    private MockMvc mvc;
//
//    //replaces real userRepository with a fake one
//    @MockBean
//    private UserRepository userRepository;
//
//    @MockBean
//    private AdminRepository adminRepository;
//
//    private static final String DEACTIVATE_URL = "/cookProfile/deactivate";
//
//
//
//    //helper method: submits profile form with given phone number and expects a validation error
//    private void assertPhoneRejected(String phone) throws Exception {
//
//        User existingCook = new User();
//        existingCook.setEmail("johndoe@email.com");
//        when(userRepository.findByEmail("johndoe@email.com")).thenReturn(existingCook);
//
//        mvc.perform(post(URL).with(csrf())
//                        .param("firstName", "Jane")
//                        .param("lastName", "Doe")
//                        .param("phoneNum", phone))
//                .andExpect(status().isOk())
//                .andExpect(content().string(containsString("Enter a valid 10-digit Australian phone number.")));
//
//        verify(userRepository, never()).updateCookProfile(any(User.class));
//    }
//
//    private void assertProfileFieldRejected(String field, String value, String expectedError) throws Exception {
//
//        User existingCook = new User();
//        existingCook.setEmail("johndoe@email.com");
//        when(userRepository.findByEmail("johndoe@email.com")).thenReturn(existingCook);
//
//        mvc.perform(post(URL).with(csrf())
//                        .param("firstName", "Jane")
//                        .param("lastName", "Doe")
//                        .param("phoneNum", "0412345678")
//                        .param(field, value))
//                .andExpect(status().isOk())
//                .andExpect(content().string(containsString(expectedError)));
//
//        verify(userRepository, never()).updateCookProfile(any(User.class));
//
//    }
//
//
//    @Test
//    @WithMockUser(username = "johndoe@email.com", roles = "cook")
//    void shouldDisplayCookProfilePage() throws Exception {
//
//        //builds a fake User object
//        User cook = new User();
//        cook.setFirstName("John");
//        cook.setEmail("johndoe@email.com");
//
//        //when findByEmail is called, retunr the fake object rather than a real user
//        when(userRepository.findByEmail("johndoe@email.com")).thenReturn(cook);
//
//        mvc.perform(get(URL))
//                .andExpect(status().isOk())
//                .andExpect(content().string(containsString("John")));
//
//    }
//
//
//    @Test
//    @WithMockUser(username = "johndoe@email.com", roles = "cook")
//    void shouldUpdateProfileOnValidSubmit() throws Exception {
//
//        //represents user's current saved profile before updating
//        User existingCook = new User();
//        existingCook.setEmail("johndoe@email.com");
//
//        when(userRepository.findByEmail("johndoe@email.com")).thenReturn(existingCook);
//
//        mvc.perform(post(URL).with(csrf())
//                        .param("firstName", "Jane")
//                        .param("lastName", "Doe")
//                        .param("phoneNum", "0412345678")
//                        .param("city", "Melbourne")
//                        .param("bio", "Updated bio")
//                        .param("street", "12 Collins St")
//                        .param("postcode", "3000")
//                        .param("state", "VIC"))
//                .andExpect(status().isOk())
//                .andExpect(content().string(containsString("Jane"))); //confirms the new updated name appears on page
//
//        verify(userRepository).updateCookProfile(any(User.class));
//
//    }
//
//
//    @Test
//    @WithMockUser(username = "johndoe@email.com", roles = "cook")
//    void shouldRejectMissingFirstName() throws Exception {
//
//        User existingCook = new User();
//        existingCook.setEmail("johndoe@email.com");
//
//        when(userRepository.findByEmail("johndoe@email.com")).thenReturn(existingCook);
//
//        mvc.perform(post(URL).with(csrf())
//                        .param("firstName", "")
//                        .param("lastName", "Doe")
//                        .param("phoneNum", "0412345678"))
//                .andExpect(status().isOk()) //controller should not redirect, it reloads form with errors
//                .andExpect(content().string(containsString("First name is required.")));
//
//        verify(userRepository, never()).updateCookProfile(any(User.class));
//
//    }
//
//
//    @Test
//    @WithMockUser(username = "johndoe@email.com", roles = "cook")
//    void shouldRejectInvalidPhoneNumber() throws Exception {
//
//        User existingCook = new User();
//
//        existingCook.setEmail("johndoe@email.com");
//        when(userRepository.findByEmail("johndoe@email.com")).thenReturn(existingCook);
//
//        mvc.perform(post(URL).with(csrf())
//                        .param("firstName", "Jane")
//                        .param("lastName", "Doe")
//                        .param("phoneNum", "123"))
//                .andExpect(status().isOk())
//                .andExpect(content().string(containsString("Enter a valid 10-digit Australian phone number.")));
//
//        verify(userRepository, never()).updateCookProfile(any(User.class));
//
//    }
//
//    //boundary test, 9 digits is 1 digit too short
//    @Test
//    @WithMockUser(username = "johndoe@email.com", roles = "cook")
//    void phoneNumber9DigitsRejected() throws Exception {
//        assertPhoneRejected("041234567");
//    }
//
//    //boundary test, 11 digits is one too long
//    @Test
//    @WithMockUser(username = "johndoe@email.com", roles = "cook")
//    void phoneNumber11DigitsRejected() throws Exception {
//        assertPhoneRejected("04123456789");
//    }
//
//
//    //boundary - postcode is 3 digits isntead of 4
//    @Test
//    @WithMockUser(username = "johndoe@email.com", roles = "cook")
//    void postcode3DigitsRejected() throws Exception {
//        assertProfileFieldRejected("postcode", "300", "Enter a valid 4 digit postcode.");
//    }
//
//    //boundary - postcode is 5 digits isntead of 4
//    @Test
//    @WithMockUser(username = "johndoe@email.com", roles = "cook")
//    void postcode5DigitsRejected() throws Exception {
//        assertProfileFieldRejected("postcode", "30000", "Enter a valid 4 digit postcode.");
//    }
//
//    //boundary - bio is 301 chars
//    @Test
//    @WithMockUser(username = "johndoe@email.com", roles = "cook")
//    void bio301CharsRejected() throws Exception {
//        assertProfileFieldRejected("bio", "a".repeat(301), "Bio must be 300 characters or less.");
//    }
//
//    //negative test - if cook is not logged in they should be redirected
//    @Test
//    void anonUserRedirectedToLogin() throws Exception {
//        mvc.perform(get(URL))
//                .andExpect(status().is3xxRedirection());
//    }
//
//    //buyer should not be allowed to open cook profile
//    @Test
//    @WithMockUser(username = "buyer@email.com", roles = "buyer")
//    void buyerShouldNotAccessCookProfile() throws Exception {
//        mvc.perform(get(URL))
//                .andExpect(status().isForbidden());
//    }
//
//    //address fields are passed through to repository
//    @Test
//    @WithMockUser(username = "johndoe@email.com", roles = "cook")
//    void addressFieldsShouldBeSavedOnUpdate() throws Exception {
//
//        User existingCook = new User();
//
//        existingCook.setEmail("johndoe@email.com");
//        when(userRepository.findByEmail("johndoe@email.com")).thenReturn(existingCook);
//
//        mvc.perform(post(URL).with(csrf())
//                        .param("firstName", "Jane")
//                        .param("lastName", "Doe")
//                        .param("phoneNum", "0412345678")
//                        .param("street", "12 Collins St")
//                        .param("postcode", "3000")
//                        .param("state", "VIC"))
//                .andExpect(status().isOk());
//
//        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);
//        verify(userRepository).updateCookProfile(captor.capture());
//
//        assertEquals("12 Collins St", captor.getValue().getStreet());
//        assertEquals("3000", captor.getValue().getPostcode());
//        assertEquals("VIC", captor.getValue().getState());
//    }
//
//    //boundary test ; bio of exactly 300 chars is accepted
//    @Test
//    @WithMockUser(username = "johndoe@email.com", roles = "cook")
//    void bio300CharsAccepted() throws Exception {
//
//        User existingCook = new User();
//
//        existingCook.setEmail("johndoe@email.com");
//        when(userRepository.findByEmail("johndoe@email.com")).thenReturn(existingCook);
//
//        mvc.perform(post(URL).with(csrf())
//                        .param("firstName", "Jane")
//                        .param("lastName", "Doe")
//                        .param("phoneNum", "0412345678")
//                        .param("bio", "a".repeat(300)))
//                .andExpect(status().isOk());
//        verify(userRepository).updateCookProfile(any(User.class));
//
//    }
//
//    // GET TESTS FOR COOK PROFILE
//
//    // get cook profile information successfully
//    @Test
//    @WithMockUser(username = "cook@test.com", roles = "cook")
//    void getCookProfileSuccess() throws Exception {
//        User cook = new User();
//        cook.setId(1);
//        cook.setEmail("cook@test.com");
//        cook.setFirstName("Maria");
//        cook.setLastName("Santos");
//
//        when(userRepository.findById(1)).thenReturn(cook);
//
//        mvc.perform(get(VIEW_URL, 1))
//                .andExpect(status().isOk())
//                .andExpect(content().string(containsString("Maria")));
//
//        verify(userRepository).findById(1);
//    }
//
//
//    // get cook profile information for the correct logged-in user
//    @Test
//    @WithMockUser(username = "cook@test.com", roles = "cook")
//    void getCookProfileForCorrectUserSuccess() throws Exception {
//        User cook = new User();
//        cook.setEmail("cook@test.com");
//        cook.setFirstName("Maria");
//        cook.setLastName("Santos");
//
//        when(userRepository.findById(1)).thenReturn(cook);
//
//        mvc.perform(get(VIEW_URL, 1))
//                .andExpect(status().isOk())
//                .andExpect(content().string(containsString("Maria")));
//
//        verify(userRepository).findById(1);
//    }
//
//
//
//    // returned cook profile contains correct personal information
//    @Test
//    @WithMockUser(username = "cook@test.com", roles = "cook")
//    void getCookProfileReturnsCorrectPersonalInformation() throws Exception {
//        User cook = new User();
//        cook.setEmail("cook@test.com");
//        cook.setFirstName("Maria");
//        cook.setLastName("Santos");
//        cook.setPhoneNum("0412345678");
//        cook.setBio(
//                "Home cook specialising in Filipino and Southeast Asian comfort food. " +
//                        "Cooking for 10+ years, love sharing family recipes."
//        );
//
//        when(userRepository.findById(1)).thenReturn(cook);
//        mvc.perform(get(VIEW_URL, 1))
//                .andExpect(status().isOk())
//                .andExpect(content().string(containsString("Maria")))
//                .andExpect(content().string(containsString("Santos")))
//                //.andExpect(content().string(containsString("0412345678")))
//                .andExpect(content().string(
//                        containsString("Home cook specialising in Filipino and Southeast Asian comfort food.")
//                ));
//    }
//
//
////    // returned cook profile contains correct cuisines
////    @Test
////    @WithMockUser(username = "cook@test.com", roles = "cook")
////    void getCookProfileReturnsCorrectCuisines() throws Exception {
////        User cook = new User();
////        cook.setEmail("cook@test.com");
////        cook.setFirstName("Maria");
////        cook.setLastName("Santos");
////        cook.setCuisines("Filipino");
////
////        when(userRepository.findById(1)).thenReturn(cook);
////
////        mvc.perform(get(VIEW_URL, 1))
////                .andExpect(status().isOk())
////                .andExpect(content().string(containsString("Filipino")));
////    }
//
//
//    // returned cook profile contains correct rating
////    @Test
////    @WithMockUser(username = "johndoe@email.com", roles = "cook")
////    void getCookProfileReturnsCorrectRating() throws Exception {
////        User cook = new User();
////        cook.setEmail("johndoe@email.com");
////        cook.setFirstName("John");
////        cook.setRating(4.7);
////
////        when(userRepository.findById(1)).thenReturn(cook);
////
////        mvc.perform(get(VIEW_URL))
////                .andExpect(status().isOk())
////                .andExpect(content().string(containsString("4.7")));
////    }
//
//
//    // returned cook profile contains correct address/location information
//    @Test
//    @WithMockUser(username = "cook@test.com", roles = "cook")
//    void getCookProfileReturnsCorrectAddress() throws Exception {
//        User cook = new User();
//        cook.setEmail("cook@test.com");
//        cook.setFirstName("Maria");
//        cook.setLastName("Santos");
//        cook.setStreet("22 Rosewood Street");
//        cook.setCity("Melbourne");
//        cook.setPostcode("3072");
//        cook.setState("VIC");
//
//        when(userRepository.findById(1)).thenReturn(cook);
//
//        mvc.perform(get(VIEW_URL, 1))
//                .andExpect(status().isOk())
//                .andExpect(content().string(containsString("22 Rosewood Street")))
//                .andExpect(content().string(containsString("Melbourne")))
//                .andExpect(content().string(containsString("3072")))
//                .andExpect(content().string(containsString("VIC")));
//    }
//
//
//    // cook profile with optional null fields can still be retrieved
//    @Test
//    @WithMockUser(username = "cook@test.com", roles = "cook")
//    void getCookProfileWithNullOptionalFieldsSuccess() throws Exception {
//        User cook = new User();
//
//        cook.setEmail("cook@test.com");
//        cook.setFirstName("Maria");
//        cook.setLastName("Santos");
//        cook.setPhoneNum("0412345678");
//
//        // optional fields
//        cook.setBio(null);
//        cook.setCuisines(null);
//        cook.setStreet(null);
//        cook.setCity(null);
//        cook.setPostcode(null);
//        cook.setState(null);
//
//        when(userRepository.findById(1)).thenReturn(cook);
//
//        mvc.perform(get(VIEW_URL, 1))
//                .andExpect(status().isOk())
//                .andExpect(content().string(containsString("Maria")))
//                .andExpect(content().string(containsString("Santos")));
//    }
//
//    //COOK DELETE PROFILE TESTS
//
//    //happy path - cook deactivates profile and is sent to login
//    @Test
//    @WithMockUser(username = "cook@test.com", roles = "cook")
//    void cookCanDeactivateOwnAccount() throws Exception {
//
//        User cook = new User();
//        cook.setId(5);
//        cook.setEmail("cook@test.com");
//
//        when(userRepository.findByEmail("cook@test.com")).thenReturn(cook);
//
//        mvc.perform(post(DEACTIVATE_URL).with(csrf()))
//                .andExpect(status().is3xxRedirection())
//                .andExpect(redirectedUrl("/login"));
//
//        verify(adminRepository).deleteUser(5);
//    }
//
//    //session should be invalidated, and cook is logged out
//    @Test
//    @WithMockUser(username = "cook@test.com", roles = "cook")
//    void deactivateInvalidatesSession() throws Exception {
//
//        User cook = new User();
//        cook.setId(5);
//        cook.setEmail("cook@test.com");
//
//        when(userRepository.findByEmail("cook@test.com")).thenReturn(cook);
//
//        MockHttpSession session = new MockHttpSession();
//
//        mvc.perform(post(DEACTIVATE_URL).with(csrf()).session(session))
//                .andExpect(status().is3xxRedirection());
//
//        assertTrue(session.isInvalid());
//    }
//
//    //negative test; anon user cant deactivate anything
//    @Test
//    void anonUserCantDeactivate() throws Exception {
//
//        mvc.perform(post(DEACTIVATE_URL).with(csrf()))
//                .andExpect(status().is3xxRedirection());
//        verify(adminRepository, never()).deleteUser(any(Integer.class));
//    }
//
//    //buyer can't delete cook's account
//    @Test
//    @WithMockUser(username = "buyer@email.com", roles = "buyer")
//    void buyerCannotDeactivateCook() throws Exception {
//
//        mvc.perform(post(DEACTIVATE_URL).with(csrf()))
//                .andExpect(status().isForbidden());
//        verify(adminRepository, never()).deleteUser(any(Integer.class));
//    }
//
//}