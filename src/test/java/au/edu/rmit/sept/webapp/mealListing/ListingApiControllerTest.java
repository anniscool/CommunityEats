////Helpful https://ranjeetborate.medium.com/mastering-junit-testing-for-rest-controllers-458d9629bf31
//package au.edu.rmit.sept.webapp.mealListing;
//import au.edu.rmit.sept.webapp.userManagement.repositories.ReturningUserRepository;
//import au.edu.rmit.sept.webapp.userManagement.models.User;
//import au.edu.rmit.sept.webapp.mealListing.controllers.ListingApiController;
//import au.edu.rmit.sept.webapp.mealListing.models.*;
//import au.edu.rmit.sept.webapp.mealListing.repositories.listingRepository;
//import com.fasterxml.jackson.core.JsonProcessingException;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.Mockito;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.http.MediaType;
//import org.springframework.mock.web.MockMultipartFile;
//import org.springframework.security.test.context.support.WithMockUser;
//import org.springframework.test.web.servlet.MockMvc;
//import java.time.LocalDate;
//import java.time.LocalTime;
//import java.util.ArrayList;
//import java.util.List;
//
//
//import static org.junit.jupiter.api.Assertions.assertAll;
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.mockito.ArgumentMatchers.any;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//
//@WebMvcTest(value = ListingApiController.class, excludeAutoConfiguration = {SecurityAutoConfiguration.class})
//public class ListingApiControllerTest {
//
//    @Autowired
//    MockMvc mockMvc;
//
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    @MockBean
//    private listingRepository listingRepository;
//
//    //user
//    @MockBean
//    private ReturningUserRepository userRepo;
//
//    final String mealName = "Twin Peaks Cherry Pie";
//    final String description = "The best of its kind";
//    final String image = "image.png";
//    final CuisineType cuisineType = CuisineType.AMERICAN;
//    final double price = 10;
//    final int portions = 4;
//    final String address = "Double R Diner, Main St, Twin Peaks 6000";
//
//
//    final int mealId = 1;
//
//    //image path
//
//
//    @BeforeEach
//    public void addRepo() throws JsonProcessingException {
//        //assign default user
//
//        User mockUser = new User();
//        mockUser.setId(123);
//        mockUser.setEmail("cooktest@gmail.com");
//        //retrieve userid
//        Mockito.when(userRepo.findUserByEmail("cooktest@gmail.com")).thenReturn((mockUser));
//
//        MockMultipartFile mockMultipartFile = new MockMultipartFile("imageFile", "test.png", MediaType.IMAGE_JPEG_VALUE, "test".getBytes());
//        Listing priorListing = new Listing();
//        List<String> ingredientsTest = new ArrayList<>();
//        List<String> pickupTimeTest = new ArrayList<>();
//        List<String> pickupDateTest = new ArrayList<>();
//
//        LocalDate currentDate = LocalDate.now();
//        LocalTime currentTime = LocalTime.now();
//
//        pickupTimeTest.add(currentTime.toString());
//        pickupDateTest.add(currentDate.toString());
//
//        ingredientsTest.add("Flour");
//        priorListing.setName("Test");
//        priorListing.setDescription("This is for the test");
//        priorListing.setImg( mockMultipartFile.toString());
//        priorListing.setPrice(10.0);
//        priorListing.setPortions(1);
//        priorListing.setStreetAddress("Building 10 Swanston St");
//        priorListing.setCityAddress("Melbourne");
//        priorListing.setStateAddress("VIC");
//        priorListing.setIngredients(ingredientsTest);
//        priorListing.setCuisineType(CuisineType.AUSTRALIAN);
//        priorListing.setPickupTimes(pickupTimeTest);
//        priorListing.setPickupDate(pickupDateTest);
//        priorListing.setCookId(123);
//        listingRepository.addListing(priorListing);
//    }
//
//    @Test
//    @WithMockUser(username = "cooktest@gmail.com", roles="cook")
//    public void getListingByIdTest() throws Exception {
//        mockMvc.perform(get("/api/listings/1")).andExpect(status().isOk());
//    }
//
//    @Test
//    @WithMockUser(username = "cooktest@gmail.com", roles="cook")
//    public void getListingsTest() throws Exception {
//        mockMvc.perform(get("/api/listings")).andExpect(status().isOk());
//    }
//
//    @Test
//    //https://stackoverflow.com/questions/49956208/spring-controller-testing-with-mockmvc-post-method
//    //https://stackoverflow.com/questions/36568518/testing-form-posts-through-mockmvc
//    @WithMockUser(username = "cooktest@gmail.com", roles="cook")
//    public void postListingTest() throws Exception {
//
//        MockMultipartFile mockMultipartFile = new MockMultipartFile("imageFile", "TwinPeaksPie.png", MediaType.IMAGE_JPEG_VALUE, "TwinPeaksPie".getBytes());
//
//        //https://stackoverflow.com/questions/31862575/how-to-pass-date-objects-as-request-parameters-through-spring-mockmvc
//        String forTime = "19:00:00";
//
//        mockMvc.perform(multipart("/api/listing")
//                        .file(mockMultipartFile)
//                        .param("name", mealName)
//                        .param("description", mealName)
//                        .param("dietaryType", "NUTFREE")
//                        .param("cuisineType", "AMERICAN")
//                        .param("ingredients", "Cherry")
//                        .param("price", "10.0")
//                        .param("portions", "4")
//                        .param("streetAddress", "Double R Diner, Main St")
//                        .param("cityAddress", "Twin Peaks")
//                        .param("postcodeAddress", "6000")
//                        .param("stateAddress", "WA")
//                        .param("pickupTime", forTime)
//                        .param("pickupDate", "2026-09-26")
//                )
//                //expect redirection
//                        .andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/listing/success"));
//
//
//    }
//
//    @Test
//    @WithMockUser(username = "cooktest@gmail.com", roles="cook")
//    public void getListingsByCookTest() throws Exception {
//        mockMvc.perform(get("/api/listings/cook/1")).andExpect(status().isOk());
//    }
//
//    //invalid type eg double when portions expected to be single
//    @Test
//    @WithMockUser(username = "cooktest@gmail.com", roles="cook")
//    public void postListingFailTest() throws Exception {
//
//        MockMultipartFile mockMultipartFile = new MockMultipartFile("imageFile", "TwinPeaksPie.png", MediaType.IMAGE_JPEG_VALUE, "TwinPeaksPie".getBytes());
//
//        mockMvc.perform(multipart("/api/listing")
//                        .file(mockMultipartFile)
//                        .param("name", mealName)
//                        .param("description", mealName)
//                        .param("dietaryType", "NUTFREE")
//                        .param("cuisineType", "AMERICAN")
//                        .param("ingredients", "Cherry")
//                        .param("price", "10.0")
//                        .param("portions", "4.5")
//                        .param("streetAddress", "Double R Diner, Main St")
//                        .param("cityAddress", "Twin Peaks")
//                        .param("postcodeAddress", "6000")
//                        .param("stateAddress", "WA")
//                        .param("pickupTime", "19:00")
//                        .param("pickupDate", "20/09/2026")
//                )
//                //expect fails
//                .andExpect(status().is4xxClientError());
//    }
//
//    @Test
//    @WithMockUser(username = "cooktest@gmail.com", roles="cook")
//    public void getListingByIdFailTest() throws Exception {
//        mockMvc.perform(get("/api/listing/-1"))
//                //expect fails
//                .andExpect(status().is4xxClientError());
//    }
//
//    @Test
//    @WithMockUser(username = "cooktest@gmail.com", roles="cook")
//    public void deleteListingTest() throws Exception {
//        //expect to be redirected to cooklisting
//    mockMvc.perform(post("/api/listing/delete/1")).andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/cooklisting"));
//
//    }
//
//    @Test
//    @WithMockUser(username = "cooktest@gmail.com", roles="cook")
//    public void updateListingTest() throws Exception {
//
//        MockMultipartFile mockMultipartFile = new MockMultipartFile("imageFile", "TwinPeaksPie.png", MediaType.IMAGE_JPEG_VALUE, "TwinPeaksPie".getBytes());
//        //https://stackoverflow.com/questions/31862575/how-to-pass-date-objects-as-request-parameters-through-spring-mockmvc
//        String forTime = "19:00:00";
//
//        mockMvc.perform(multipart("/api/listing/1")
//                        .file(mockMultipartFile)
//                        .param("name", "Pie")
//                        .param("description", mealName)
//                        .param("dietaryType", "NUTFREE")
//                        .param("cuisineType", "AMERICAN")
//                        .param("ingredients", "Cherry")
//                        .param("price", "10.0")
//                        .param("portions", "4")
//                        .param("streetAddress", "Double R Diner, Main St")
//                        .param("cityAddress", "Twin Peaks")
//                        .param("postcodeAddress", "6000")
//                        .param("stateAddress", "WA")
//                        .param("pickupDate", "2026-09-26")
//                        .param("pickupTime", forTime)
//                        .param("id", "1")
//                )
//                //expect redirection
//                .andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/cooklisting"));
//    }
//
//    //Test does not go through if invalid inputs are entered
//
//    @Test
//    @WithMockUser(username = "cooktest@gmail.com", roles="cook")
//    public void postInvalidMealNameTest() throws Exception {
//        String invalidMealName = "";
//
//        MockMultipartFile mockMultipartFile = new MockMultipartFile("imageFile", "TwinPeaksPie.png", MediaType.IMAGE_JPEG_VALUE, "TwinPeaksPie".getBytes());
//
//        mockMvc.perform(multipart("/api/listing")
//                        .file(mockMultipartFile)
//                        .param("name", invalidMealName)
//                        .param("description", mealName)
//                        .param("dietaryType", "NUTFREE")
//                        .param("cuisineType", "AMERICAN")
//                        .param("ingredients", "Cherry")
//                        .param("price", "10.0")
//                        .param("portions", "4.5")
//                        .param("streetAddress", "Double R Diner, Main St")
//                        .param("cityAddress", "Twin Peaks")
//                        .param("postcodeAddress", "6000")
//                        .param("stateAddress", "WA")
//                        .param("pickupTime", "19:00")
//                        .param("pickupDate", "20/09/2026")
//                )
//                //expect fails
//                .andExpect(status().is4xxClientError());
//    }
//
//    @Test
//    @WithMockUser(username = "cooktest@gmail.com", roles="cook")
//    public void postMealNameOver25Test() throws Exception {
//        String invalidMealName = "THI^*)SISNOTAREALMEALNAMEITISOVERTHELENGTH";
//
//        MockMultipartFile mockMultipartFile = new MockMultipartFile("imageFile", "TwinPeaksPie.png", MediaType.IMAGE_JPEG_VALUE, "TwinPeaksPie".getBytes());
//
//        mockMvc.perform(multipart("/api/listing")
//                        .file(mockMultipartFile)
//                        .param("name", invalidMealName)
//                        .param("description", mealName)
//                        .param("dietaryType", "NUTFREE")
//                        .param("cuisineType", "AMERICAN")
//                        .param("ingredients", "Cherry")
//                        .param("price", "10.0")
//                        .param("portions", "4.5")
//                        .param("streetAddress", "Double R Diner Main St")
//                        .param("cityAddress", "Twin Peaks")
//                        .param("postcodeAddress", "6000")
//                        .param("stateAddress", "WA")
//                        .param("pickupTime", "19:00")
//                        .param("pickupDate", "20/09/2026")
//                )
//                //expect fails
//                .andExpect(status().is4xxClientError());
//    }
//
//    @Test
//    @WithMockUser(username = "cooktest@gmail.com", roles="cook")
//    public void postInvalidAddress() throws Exception {
//        String invalidAddress = "832489**#&*(@#&$";
//
//        MockMultipartFile mockMultipartFile = new MockMultipartFile("imageFile", "TwinPeaksPie.png", MediaType.IMAGE_JPEG_VALUE, "TwinPeaksPie".getBytes());
//        mockMvc.perform(multipart("/api/listing")
//                        .file(mockMultipartFile)
//                        .param("name", mealName)
//                        .param("description", "Delicious")
//                        .param("dietaryType", "NUTFREE")
//                        .param("cuisineType", "AMERICAN")
//                        .param("ingredients", "Cherry")
//                        .param("price", "10.0")
//                        .param("portions", "4.5")
//                        .param("streetAddress", invalidAddress)
//                        .param("cityAddress", "Twin Peaks")
//                        .param("postcodeAddress", "6000")
//                        .param("stateAddress", "WA")
//                        .param("pickupTime", "19:00")
//                        .param("pickupDate", "20/09/2026")
//                )
//                //expect fails
//                .andExpect(status().is4xxClientError());
//    }
//}
//
