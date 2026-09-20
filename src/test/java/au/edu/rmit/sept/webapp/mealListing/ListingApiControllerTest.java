//Helpful https://ranjeetborate.medium.com/mastering-junit-testing-for-rest-controllers-458d9629bf31
package au.edu.rmit.sept.webapp.mealListing;

import au.edu.rmit.sept.webapp.mealListing.api.ListingApiController;
import au.edu.rmit.sept.webapp.mealListing.internal.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletResponse;
import lombok.ToString;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.RequestBuilder;
import org.springframework.transaction.annotation.Transactional;

import javax.print.attribute.standard.Media;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(value = ListingApiController.class, excludeAutoConfiguration = {SecurityAutoConfiguration.class})
public class ListingApiControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private listingRepository listingRepository;

    final String mealName = "Twin Peaks Cherry Pie";
    final String description = "The best of its kind";
    final String image = "image.png";
    final CuisineType cuisineType = CuisineType.AMERICAN;
    final double price = 10;
    final int portions = 4;
    final String address = "Double R Diner, Main St, Twin Peaks 6000";


    final int mealId = 1;

    //image path


    @BeforeEach
    public void addRepo(){
        MockMultipartFile mockMultipartFile = new MockMultipartFile("imageFile", "test.png", MediaType.IMAGE_JPEG_VALUE, "test".getBytes());
        Listing priorListing = new Listing();
        List<String> ingredientsTest = new ArrayList<>();

        ingredientsTest.add("Flour");
        priorListing.setName("Test");
        priorListing.setDescription("This is for the test");
        priorListing.setImg( mockMultipartFile.toString());
        priorListing.setPrice(10.0);
        priorListing.setPortions(1);
        priorListing.setStreetAddress("Building 10 Swanston St");
        priorListing.setCityAddress("Melbourne");
        priorListing.setStateAddress("VIC");
        priorListing.setIngredients(ingredientsTest);
        priorListing.setCuisineType(CuisineType.AUSTRALIAN);

        listingRepository.addListing(priorListing);
    }

    @Test
    public void getListingByIdTest() throws Exception {
        mockMvc.perform(get("/api/listings/1")).andExpect(status().isOk());
    }

    @Test
    public void getListingsTest() throws Exception {
        mockMvc.perform(get("/api/listings")).andExpect(status().isOk());
    }

    //removed this method from controller we could probably delete this test
//    @Test
//    public void getListingsAndCooksTest() throws Exception {
//        mockMvc.perform(get("/api/listings/listingsAndCooks")
//                .param("name", mealName)
//                .param("description", mealName)
//                .param("dietaryType", "NUTFREE")
//                .param("cuisineType", "AMERICAN")
//                .param("ingredients", "Cherry")
//                .param("price", "10.0")
//                .param("portions", "4")
//                .param("streetAddress", "Double R Diner, Main St")
//                .param("cityAddress", "Twin Peaks")
//                .param("postcodeAddress", "6000")
//                .param("stateAddress", "WA")).andExpect(status().isOk());
//    }

    @Test
    //https://stackoverflow.com/questions/49956208/spring-controller-testing-with-mockmvc-post-method
    //https://stackoverflow.com/questions/36568518/testing-form-posts-through-mockmvc
    public void postListingTest() throws Exception {

        MockMultipartFile mockMultipartFile = new MockMultipartFile("imageFile", "TwinPeaksPie.png", MediaType.IMAGE_JPEG_VALUE, "TwinPeaksPie".getBytes());

        mockMvc.perform(multipart("/api/listing")
                        .file(mockMultipartFile)
                        .param("name", mealName)
                        .param("description", mealName)
                        .param("dietaryType", "NUTFREE")
                        .param("cuisineType", "AMERICAN")
                        .param("ingredients", "Cherry")
                        .param("price", "10.0")
                        .param("portions", "4")
                        .param("streetAddress", "Double R Diner, Main St")
                        .param("cityAddress", "Twin Peaks")
                        .param("postcodeAddress", "6000")
                        .param("stateAddress", "WA")
                )
                //expect redirection
                        .andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/listing/success"));


    }

    @Test
    public void getListingsByCookTest() throws Exception {
        mockMvc.perform(get("/api/listings/cook/1")).andExpect(status().isOk());
    }

    //invalid type eg double when portions expected to be single
    @Test
    public void postListingFailTest() throws Exception {

        MockMultipartFile mockMultipartFile = new MockMultipartFile("imageFile", "TwinPeaksPie.png", MediaType.IMAGE_JPEG_VALUE, "TwinPeaksPie".getBytes());

        mockMvc.perform(multipart("/api/listing")
                        .file(mockMultipartFile)
                        .param("name", mealName)
                        .param("description", mealName)
                        .param("dietaryType", "NUTFREE")
                        .param("cuisineType", "AMERICAN")
                        .param("ingredients", "Cherry")
                        .param("price", "10.0")
                        .param("portions", "4.5")
                        .param("streetAddress", "Double R Diner, Main St")
                        .param("cityAddress", "Twin Peaks")
                        .param("postcodeAddress", "6000")
                        .param("stateAddress", "WA")
                )
                //expect fails
                .andExpect(status().is4xxClientError());
    }

    @Test
    public void getListingByIdFailTest() throws Exception {
        mockMvc.perform(get("/api/listing/-1"))
                //expect fails
                .andExpect(status().is4xxClientError());
    }

    @Test
    public void deleteListingTest() throws Exception {
        //expect to be redirected to cooklisting
    mockMvc.perform(post("/api/listing/delete/1")).andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/cooklisting"));

    }

    /*
    @Test
    public void updateListingTest() throws Exception {
        MockMultipartFile mockMultipartFile = new MockMultipartFile("imageFile", "TwinPeaksPie.png", MediaType.IMAGE_JPEG_VALUE, "TwinPeaksPie".getBytes());
        String newName = "Apple Pie";

        mockMvc.perform(multipart("/api/listing/1")
                .file(mockMultipartFile)
                .param("name", newName)
                .param("description", "Delicious")
                .param("dietaryType", "NUTFREE")
                .param("cuisineType", "AMERICAN")
                .param("ingredients", "Cherry")
                .param("price", "10.0")
                .param("portions", "4")
                .param("streetAddress", "Double R Diner, Main St")
                .param("cityAddress", "Twin Peaks")
                .param("postcodeAddress", "6000")
                .param("stateAddress", "WA")
        ).andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/cooklisting"));
    }
*/
    /*
    @Test
    public void updateListingTest() throws Exception {
        //new name to update
        String newName = "Double R Diner Cherry Pie";
        MockMultipartFile mockMultipartFile = new MockMultipartFile("imageFile", "TwinPeaksPie.png", MediaType.IMAGE_JPEG_VALUE, "TwinPeaksPie".getBytes());

        mockMvc.perform(multipart("/api/listing/1")
                        .file(mockMultipartFile)
                        .param("name", newName)
                        .param("description", mealName)
                        .param("dietaryType", "NUTFREE")
                        .param("cuisineType", "AMERICAN")
                        .param("ingredients", "Cherry")
                        .param("price", "10.0")
                        .param("portions", "4.5")
                        .param("streetAddress", "Double R Diner, Main St")
                        .param("cityAddress", "Twin Peaks")
                        .param("postcodeAddress", "6000")
                        .param("stateAddress", "WA")
                )
                //expect as it reloads to the listing page after success
                .andExpect(redirectedUrlPattern("/api/listing/{*}"));
    }

    DIFFERENT TESTING STYLE???

    final static int cookId = 1;
    private List<Listing> listingsList = null;

    //inject the real controller
    @Autowired
    private ListingApiController listingApiController;

    //mock the dependency used inside the controller
    @MockBean
    private listingRepository listingRepository;

    //Post listing
    @Test
    public void postListingTest() throws JsonProcessingException {
        Listing listing = new Listing();

        HttpServletResponse mockHttpServletResponse = new MockHttpServletResponse();
        String name = "Twin Peaks Cherry Pie";
        String description = "Cooper's go to pie at Twin Peaks";
        MockMultipartFile mockMultipartFile = new MockMultipartFile("TwinPeaksPie", "TwinPeaksPie.png", MediaType.IMAGE_JPEG_VALUE, "TwinPeaksPie".getBytes());

        //location variables
        String streetAddress = "Double R Diner, Main St,";
        String city = ",Twin Peaks,";
        int postcode = 6000;
        String stateAddress = ",WA";

        CuisineType cuisineType = CuisineType.AMERICAN;
        String ingredients = "Cherry, Flour, Sugar, Butter";
        List<String> ingredientsList = List.of(ingredients.split(","));

        List<String> dietary = Collections.singletonList("NUTFREE");

        double price = 15;
        int portion = 8;

        listing.setName(name);
        listing.setDescription(description);
        listing.setImg("TwinPeaksPie.png");
        listing.setIngredients(ingredientsList);
        listing.setCuisineType(cuisineType);
        listing.setPrice(price);
        listing.setPortions(portion);

        given(listingRepository.addListing(any(Listing.class))).willReturn(1);

        //returns id
        int listingRepo = listingApiController.addListing(listing, ingredients,dietary, streetAddress, "", city, postcode, stateAddress,  mockMultipartFile, mockHttpServletResponse);
        assertEquals(1, listingRepo);
    }


    //get testing
    @Test
    public void getListingByIdTest() throws JsonProcessingException {
        int mealId = 1;

        Listing listing = new Listing();

        HttpServletResponse mockHttpServletResponse = new MockHttpServletResponse();
        String name = "Twin Peaks Cherry Pie";
        String description = "Cooper's go to pie at Twin Peaks";

        CuisineType cuisineType = CuisineType.AMERICAN;
        String ingredients = "Cherry, Flour, Sugar, Butter";
        List<String> ingredientsList = List.of(ingredients.split(","));

        double price = 15;
        int portion = 8;

        listing.setId(mealId);
        listing.setName(name);
        listing.setDescription(description);
        listing.setImg("TwinPeaksPie.png");
        listing.setIngredients(ingredientsList);
        listing.setCuisineType(cuisineType);
        listing.setPrice(price);
        listing.setPortions(portion);

        given(listingRepository.addListing(any(Listing.class))).willReturn(1);

        given(listingRepository.getListingById(mealId)).willReturn(listing);

        Listing getListing = listingApiController.getListingById(mealId);
        assertAll(
                () -> assertEquals("Twin Peaks Cherry Pie", getListing.getName()),
                () -> assertEquals(1, getListing.getId())
        );
    }

*/


}
