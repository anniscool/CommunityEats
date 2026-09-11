package au.edu.rmit.sept.webapp.mealListing;

import au.edu.rmit.sept.webapp.mealListing.api.ListingApiController;
import au.edu.rmit.sept.webapp.mealListing.internal.*;
import com.fasterxml.jackson.core.JsonProcessingException;

import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;


import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@WebMvcTest(ListingApiController.class)
public class ListingApiControllerTest {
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

        CuisineType cuisineType = CuisineType.AMERICAN;
        DietaryType dietaryType = DietaryType.NONE;
        String ingredients = "Cherry, Flour, Sugar, Butter";
        List<String> ingredientsList = List.of(ingredients.split(","));

        double price = 15;
        int portion = 8;
        String address = "Double R Diner, Twin Peaks, WA";

        listing.setName(name);
        listing.setDescription(description);
        listing.setImg("TwinPeaksPie.png");
        listing.setIngredients(ingredientsList);
        listing.setCuisineType(cuisineType);
        listing.setDietaryType(dietaryType);
        listing.setPrice(price);
        listing.setPortions(portion);
        listing.setAddress(address);

        given(listingRepository.addListing(any(Listing.class))).willReturn(1);

        //returns id
        int listingRepo = listingApiController.addListing(listing, ingredients, mockMultipartFile, mockHttpServletResponse);
        assertEquals(1, listingRepo);

    }

    //Post images types
    @Test
    public void postInvalidImageFormat(){

    }

    //Post


}
