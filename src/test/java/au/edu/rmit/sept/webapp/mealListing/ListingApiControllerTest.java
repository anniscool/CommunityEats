//Helpful https://ranjeetborate.medium.com/mastering-junit-testing-for-rest-controllers-458d9629bf31
package au.edu.rmit.sept.webapp.mealListing;

import au.edu.rmit.sept.webapp.mealListing.api.ListingApiController;
import au.edu.rmit.sept.webapp.mealListing.internal.*;

import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.RequestBuilder;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.mock.http.server.reactive.MockServerHttpRequest.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RunWith(SpringJUnit4ClassRunner.class)
@WebMvcTest(ListingApiController.class)
public class ListingApiControllerTest {

    final static int cookId = 1;
    private List<Listing> listingsList = null;

    @Mock
    private MockMvc mockMvc;

    //inject the real controller
    @Autowired
    private ListingApiController listingApiController;

    //mock the dependency used inside the controller
    @MockBean
    private listingRepository listingRepository;

    //Post listing
    /*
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
*/
    //test get by cook id
    //this isnt working
    @Test
    public void getListingsByCookIdTest() throws Exception {
        when(listingApiController.getListingByCookId(cookId)).thenReturn(listingsList);
        mockMvc.perform((RequestBuilder) get("/listings/cook/{cookId}", cookId))
        .andExpect(status().isOk());
    }



}
