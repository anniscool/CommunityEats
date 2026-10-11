package au.edu.rmit.sept.webapp.mealListing.repositories;

import au.edu.rmit.sept.webapp.userManagement.repositories.ReturningUserRepository;
import au.edu.rmit.sept.webapp.userManagement.models.User;
import au.edu.rmit.sept.webapp.userManagement.repositories.UserRepository;
import au.edu.rmit.sept.webapp.mealListing.models.*;
import au.edu.rmit.sept.webapp.userManagement.services.ReturningUserService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

//sebs stuff
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

//function: implement all the operations to the database.
@Repository
public class listingRepositoryImpl implements listingRepository {
    private int id;
    private String name;
    private String description;
    private byte[] imgByte;
    private CuisineType cuisineType;
    private DietaryType dietaryType;
    //change in sprint 2
    //add dietaryPreference
    private String ingredients;
    private float price;
    private int portions;
    private String address;
    private Date dateReleased;
    private String pickupDate;
    private String pickupTimes; //probably change to list<String>?

    //specifically for getAllListingsCooks()
    private String cookFirstName;
    private String cookLastName;
    private String cookCuisines; //this is actually JSON
    //private float cookRating;
    private String cookBio;

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ReturningUserService userService;

    @Override
    public int addListing(Listing listing) throws JsonProcessingException {
        //retrieve userid
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        User cook = userService.findByEmail(email);
        System.out.println("cookid: " + cook.getId());
        String insertQuery = "insert into listings(name, description, img, cuisineType, dietaryPreferences, dietaryType, ingredients, price, portions, streetAddress, cityAddress, stateAddress, postcodeAddress, pickupDate, pickupTimes, cookId) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        ObjectMapper objectMapper = new ObjectMapper();
        String jsonPickupTime = objectMapper.writeValueAsString(listing.getPickupTimes());
        System.out.println("JSON pick up time update: " + jsonPickupTime);

        String jsonPickupDate = objectMapper.writeValueAsString(listing.getPickupDate());
        System.out.println("JSON pick up date update: " + jsonPickupDate);

        //Ingredients input is empty
        if (listing.getIngredients().isEmpty()){
            return jdbcTemplate.update(insertQuery,listing.getName(),listing.getDescription(), listing.getImg(), listing.getCuisineType().name(), listing.getDietaryType(), null, listing.getPrice(), listing.getPortions(), listing.getStreetAddress(), listing.getCityAddress(),  listing.getStateAddress(), listing.getPostcodeAddress(), jsonPickupDate , jsonPickupTime, cook.getId());
        }

        if (listing.getDietaryType().isEmpty()){
            return jdbcTemplate.update(insertQuery,listing.getName(),listing.getDescription(), listing.getImg(), listing.getCuisineType().name(), null, listing.getIngredients(), listing.getPrice(), listing.getPortions(), listing.getStreetAddress(), listing.getCityAddress(), listing.getStateAddress(), listing.getPostcodeAddress(), jsonPickupDate, jsonPickupTime, cook.getId());
        }

        if (listing.getDietaryPreferences().isEmpty()){
            return jdbcTemplate.update(insertQuery,listing.getName(),listing.getDescription(), listing.getImg(), listing.getCuisineType().name(), null, listing.getDietaryType(), listing.getIngredients(), listing.getPrice(), listing.getPortions(), listing.getStreetAddress(), listing.getCityAddress(), listing.getStateAddress(), listing.getPostcodeAddress(), jsonPickupDate, jsonPickupTime, cook.getId());
        }

        else {
            try {
                String jsonIngredients = objectMapper.writeValueAsString(listing.getIngredients());
                System.out.println("JSON ingredients: " + jsonIngredients);

                String jsonDietaryType = objectMapper.writeValueAsString(listing.getDietaryType());
                System.out.println("JSON dietary type:" + jsonDietaryType);

                String jsonDietaryPreferences = objectMapper.writeValueAsString(listing.getDietaryPreferences());
                System.out.println("JSON dietary pref:" + jsonDietaryPreferences);

                return jdbcTemplate.update(insertQuery,listing.getName(),listing.getDescription(), listing.getImg(), listing.getCuisineType().name(), jsonDietaryPreferences, jsonDietaryType, jsonIngredients, listing.getPrice(), listing.getPortions(), listing.getStateAddress(),listing.getCityAddress(), listing.getStateAddress(), listing.getPostcodeAddress(), jsonPickupDate, jsonPickupTime, cook.getId());
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public List<Listing> getAllListings() {
        //hannah tbd: apply filtering and sorting logic her

        String selectAllQuery = "select id, name, description, img, cuisineType, dietaryPreferences, dietaryType, ingredients, price, portions, streetAddress, cityAddress, stateAddress, postcodeAddress, pickupDate, pickupTimes, dateReleased from listings";
        //Manually set using Bean with custom logic for ingredients (also dietaryType and pickupTimes in the future)
        List<Listing> allListingsList = jdbcTemplate.query(selectAllQuery, new BeanPropertyRowMapper<Listing>(Listing.class){
            @Override
            public Listing mapRow(ResultSet rs, int rowNum) throws SQLException {
                //automatically map rest of object
                Listing listing = super.mapRow(rs, rowNum);

                String ingredientsJSON = rs.getString("ingredients");
                ObjectMapper objectMapper = new ObjectMapper();
                //strip quotation marks before and after []
                //ingredientsJSON = ingredientsJSON.substring(1, ingredientsJSON.length() - 1);
                ingredientsJSON = ingredientsJSON.replace("\\", "");
                //System.out.println("ingredientsJSON: " + ingredientsJSON);

                try {
                    List<String> ingredientsParse = objectMapper.readValue(ingredientsJSON, new TypeReference<List<String>>() {});
                    //System.out.println("List string ingredients parse: " + ingredientsParse);
                    listing.setIngredients(ingredientsParse);
                } catch (JsonProcessingException e) {
                    throw new RuntimeException(e);
                }

                return listing;
            }
        });
        return allListingsList;
    }

    @Override
    //used for the search.html page - gets listings and cook information, filtering/sorting/searching if needed
    public List<ListingWithCook> getListingsAndCooks(SearchFilterSort userSearch) {
        String query = "select l.id, l.name, l.description, l.img, l.cuisineType, l.dietaryType, l.dietaryPreferences, l.ingredients, l.price, l.portions, l.streetAddress, l.cityAddress, l.stateAddress, l.postcodeAddress, l.pickupDate, l.pickupTimes, l.dateReleased, " +
                       "u.id as cookId, u.firstname, u.lastname, u.bio, u.cuisines " +
                       "from listings as l join users as u on l.cookid = u.id";

        //get data from user search, and put it into query as needed
        //searching by listing name + ingredients - ALWAYS done, so that we can have the 'where' statement
        String search = userSearch.getSearch();
        if (search == null) {
            search = "";
        }
        query += " where (UPPER(l.name) like UPPER('%" + search + "%') or UPPER(l.description) like UPPER('%" + search + "%'))";

        query += " and l.portions > 0 ";

        //filtering
        if (userSearch.getCuisineType() != null && !userSearch.getCuisineType().isEmpty()) {
            query += " and l.cuisineType = '" +  userSearch.getCuisineType() + "'";
        }
        if (userSearch.getDietaryType() != null && !userSearch.getDietaryType().isEmpty()) {
            query += " and (l.dietaryType LIKE('%" +  userSearch.getDietaryType().get(0) + "%')";

            for (int i = 1 ; i < userSearch.getDietaryType().size() ; i++) {
                query += " or l.dietaryType LIKE('%" +  userSearch.getDietaryType().get(i)  + "%')";
            }
            query += ")";
        }
        //extension task: filtering for dietary preferences
        if (userSearch.getDietaryPreferences() != null && !userSearch.getDietaryPreferences().isEmpty()) {
            query += " and (l.dietaryPreferences LIKE('%" +  userSearch.getDietaryPreferences().get(0) + "%')";
            //System.out.println("dietary preference in repo is " + userSearch.getDietaryPreferences().get(0));

            for (int i = 1 ; i < userSearch.getDietaryPreferences().size() ; i++) {
                query += " or l.dietaryPreferences LIKE('%" +  userSearch.getDietaryPreferences().get(i)  + "%')";
            }
            query += ")";
        }
        if (userSearch.getMinPrice() != null && !userSearch.getMinPrice().isEmpty()) {
            query += " and l.price >= " + userSearch.getMinPrice();
        }
        if (userSearch.getMaxPrice() != null && !userSearch.getMaxPrice().isEmpty()) {
            query += " and l.price <= " + userSearch.getMaxPrice();
        }
        if (userSearch.getSuburb() != null && !userSearch.getSuburb().isEmpty()) {
            query += " and l.cityAddress = '" +  userSearch.getSuburb() + "'";
        }
        //sorting
        if (userSearch.getSort() != null) {
            //System.out.println("get sort is " + userSearch.getSort());
            if (userSearch.getSort().equals("pickupDateAsc")) {
                query += " order by l.pickupDate ASC";
            }
            else if (userSearch.getSort().equals("mealRatingDesc")) {
                query += " order by l.mealRating DESC";
            }
            else if (userSearch.getSort().equals("priceAsc")) {
                query += " order by l.price ASC";
            }
            else if (userSearch.getSort().equals("priceDesc")) {
                query += " order by l.price DESC";
            }
        }

        //get anna's logic from getAllListings()
        //Manually set using Bean with custom logic for ingredients (also dietaryType and pickupTimes in the future)
        List<ListingWithCook> results = jdbcTemplate.query(query, new BeanPropertyRowMapper<ListingWithCook>(ListingWithCook.class){

            @Override
            public ListingWithCook mapRow(ResultSet rs, int rowNum) throws SQLException {
                //automatically map rest of object
                ListingWithCook listing = super.mapRow(rs, rowNum);

                //get ingredients
                String ingredientsJSON = rs.getString("ingredients");
                ObjectMapper objectMapper = new ObjectMapper();
                //strip quotation marks before and after []
                //ingredientsJSON = ingredientsJSON.substring(1, ingredientsJSON.length() - 1);
                ingredientsJSON = ingredientsJSON.replace("\\", "");

                //get pickup times
                String pickupTimesJSON = rs.getString("pickupTimes");
                //strip quotation marks before and after []
                //pickupTimesJSON = pickupTimesJSON.substring(1, pickupTimesJSON.length() - 1);
                pickupTimesJSON = pickupTimesJSON.replace("\\", "");

                //get dietary restrictions
                String dietaryJSON = rs.getString("dietaryType");
                //strip quotation marks before and after []
               // dietaryJSON = dietaryJSON.substring(1, dietaryJSON.length() - 1);
                dietaryJSON = dietaryJSON.replace("\\", "");

                //get dietary preferences
                String dietaryPrefJSON = rs.getString("dietaryPreferences");
                //strip quotation marks before and after []
                //dietaryPrefJSON = dietaryPrefJSON.substring(1, dietaryPrefJSON.length() - 1);
                dietaryPrefJSON = dietaryPrefJSON.replace("\\", "");

                try {
                    //attempt to get ingredients
                    List<String> ingredientsParse = objectMapper.readValue(ingredientsJSON, new TypeReference<List<String>>() {});
                    listing.setIngredients(ingredientsParse);

                    //attempt to get pickupTimes
                    List<String> pickupTimesParse = objectMapper.readValue(pickupTimesJSON, new TypeReference<List<String>>() {});
                    listing.setPickupTimes(pickupTimesParse);

                    //attempt to get dietaryTypes
                    List<String> dietaryParse = objectMapper.readValue(dietaryJSON, new TypeReference<List<String>>() {});
                    listing.setDietaryType(dietaryParse);

                    //attempt to get dietaryPreferences
                    List<String> dietaryPrefParse = objectMapper.readValue(dietaryPrefJSON, new TypeReference<List<String>>() {});
                    listing.setDietaryPreferences(dietaryPrefParse);

                } catch (JsonProcessingException e) {
                    throw new RuntimeException(e);
                }
                return listing;
            }
        });
        return results;
    }

    @Override
    public List<String> getListingSuburbs() {
        String query = "select distinct cityAddress from listings";
        List<String> results = jdbcTemplate.queryForList(query, String.class);
        return results;
    }

    @Override
    public List<String> getListingCuisines() {
        String query = "select distinct cuisineType from listings";
        List<String> results = jdbcTemplate.queryForList(query, String.class);
        return results;
    }


    @Override
    public Listing getListingById(int id) {
        String selectByIdQuery = "select id, name, description, img, cuisineType, dietaryPreferences, dietaryType, ingredients, price, portions, streetAddress, cityAddress, stateAddress, postcodeAddress, dateReleased from listings where id = ?";
        Listing listing = jdbcTemplate.queryForObject(selectByIdQuery, BeanPropertyRowMapper.newInstance(Listing.class), id);
        System.out.println("individual listing:" + listing.getIngredients());
        return listing;
    }

    @Override
    public String updateListing(Listing listing) throws JsonProcessingException {
        System.out.println("update listing reached");
        ObjectMapper objectMapper = new ObjectMapper();
        String jsonPickupTime = objectMapper.writeValueAsString(listing.getPickupTimes());
        System.out.println("JSON pick up time update: " + jsonPickupTime);

        String jsonPickupDate = objectMapper.writeValueAsString(listing.getPickupDate());
        System.out.println("JSON pick up date update: " + jsonPickupDate);

        String updateQuery = "update listings set name = ?, description = ?, img = ?, cuisineType = ?, dietaryPreferences = ?, dietaryType = ?, ingredients = ?, price = ?, portions = ?,  streetAddress = ?, cityAddress = ?, stateAddress = ?, postcodeAddress = ?, pickupDate = ?, pickupTimes=? where id = ?";
            try {
                String jsonIngredients = objectMapper.writeValueAsString(listing.getIngredients());
                //System.out.println("JSON ingredients: " + jsonIngredients);

                String jsonDietaryType = objectMapper.writeValueAsString(listing.getDietaryType());
                //System.out.println("JSON dietary type:" + jsonDietaryType);

                String jsonDietaryPreference = objectMapper.writeValueAsString(listing.getDietaryPreferences());

                jdbcTemplate.update(updateQuery,listing.getName(),listing.getDescription(), listing.getImg(), listing.getCuisineType().name(), jsonDietaryPreference, jsonDietaryType, jsonIngredients, listing.getPrice(), listing.getPortions(), listing.getStreetAddress(), listing.getCityAddress(), listing.getStateAddress(), listing.getPostcodeAddress(), jsonPickupDate, jsonPickupTime, listing.getId());

            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }

        return "redirect:/cooklisting";
    }

    @Override
    public int deleteByListingId(int id) {
        String deleteByIdQuery = "delete from listings where id = ?";
        return jdbcTemplate.update(deleteByIdQuery, id);
    }

    @Override
    public List<Listing> getListingsByCookId(int id){
        String selectAllQuery = "select id, name, description, img, cuisineType, dietaryPreferences, dietaryType, ingredients, price, portions, streetAddress, cityAddress, stateAddress, postcodeAddress, pickupDate, pickupTimes, dateReleased, cookId from listings where COOKId=?";
        //Manually set using Bean with custom logic for ingredients (also dietaryType and pickupTimes in the future)
        List<Listing> allListingsList = jdbcTemplate.query(selectAllQuery, new BeanPropertyRowMapper<Listing>(Listing.class){
            @Override
            public Listing mapRow(ResultSet rs, int rowNum) throws SQLException {
                //automatically map rest of object
                Listing listing = super.mapRow(rs, rowNum);

                String ingredientsJSON = rs.getString("ingredients");
                ObjectMapper objectMapper = new ObjectMapper();
                //strip quotation marks before and after []
                //ingredientsJSON = ingredientsJSON.substring(1, ingredientsJSON.length() - 1);
                ingredientsJSON = ingredientsJSON.replace("\\", "");
                //System.out.println("ingredientsJSON: " + ingredientsJSON);

                try {
                    List<String> ingredientsParse = objectMapper.readValue(ingredientsJSON, new TypeReference<List<String>>() {});
                    //System.out.println("List string ingredients parse: " + ingredientsParse);
                    listing.setIngredients(ingredientsParse);
                } catch (JsonProcessingException e) {
                    throw new RuntimeException(e);
                }

                return listing;
            }
        }, id);
        return allListingsList;
    }

    //extension task 2: get personalised recommmendations
    @Override
    public List<ListingWithCook> getRecommendedListings(int id) {
        List<ListingWithCook> allListings = List.of();

        //first, get all of the user's past orders. if there are no orders, then query+return the first 8 standard listings.
        String allPastCuisinesQuery = "select distinct cuisinetype FROM listings l " +
                                 "JOIN orderitems o " +
                                 "on l.id=o.listingid " +
                                 "where buyerid = ? " +
                                 "group by cuisinetype " +
                                 "order by count(cuisinetype) DESC " +
                                 "LIMIT 1;"
        ;
        List<String> allPastCuisines = jdbcTemplate.queryForList(allPastCuisinesQuery, String.class, id);

        if (!allPastCuisines.isEmpty()) { //return most common type
            String cuisine = allPastCuisines.get(0);

            String query = "select l.id, l.name, l.description, l.img, l.cuisineType, l.dietaryType, l.dietaryPreferences, l.ingredients, l.price, l.portions, l.streetAddress, l.cityAddress, l.stateAddress, l.postcodeAddress, l.pickupDate, l.pickupTimes, l.dateReleased, " +
                           "u.id as cookId, u.firstname, u.lastname, u.bio, u.cuisines " +
                           "from listings as l join users as u on l.cookid = u.id " +
                           "where l.cuisineType = '" +  cuisine + "'";

            //get anna's logic from getAllListings()
            //Manually set using Bean with custom logic for ingredients (also dietaryType and pickupTimes in the future)
            allListings = jdbcTemplate.query(query, new BeanPropertyRowMapper<ListingWithCook>(ListingWithCook.class){

                @Override
                public ListingWithCook mapRow(ResultSet rs, int rowNum) throws SQLException {
                    //automatically map rest of object
                    ListingWithCook listing = super.mapRow(rs, rowNum);

                    //get ingredients
                    String ingredientsJSON = rs.getString("ingredients");
                    ObjectMapper objectMapper = new ObjectMapper();
                    //strip quotation marks before and after []
//                    ingredientsJSON = ingredientsJSON.substring(1, ingredientsJSON.length() - 1);
                    ingredientsJSON = ingredientsJSON.replace("\\", "");

                    //get pickup times
                    String pickupTimesJSON = rs.getString("pickupTimes");
                    //strip quotation marks before and after []
//                    pickupTimesJSON = pickupTimesJSON.substring(1, pickupTimesJSON.length() - 1);
                    pickupTimesJSON = pickupTimesJSON.replace("\\", "");

                    //get dietary restrictions
                    String dietaryJSON = rs.getString("dietaryType");
                    //strip quotation marks before and after []
//                    dietaryJSON = dietaryJSON.substring(1, dietaryJSON.length() - 1);
                    dietaryJSON = dietaryJSON.replace("\\", "");

                    //get dietary preferences
                    String dietaryPrefJSON = rs.getString("dietaryPreferences");
                    //strip quotation marks before and after []
//                    dietaryPrefJSON = dietaryPrefJSON.substring(1, dietaryPrefJSON.length() - 1);
                    dietaryPrefJSON = dietaryPrefJSON.replace("\\", "");

                    try {
                        //attempt to get ingredients
                        List<String> ingredientsParse = objectMapper.readValue(ingredientsJSON, new TypeReference<List<String>>() {});
                        listing.setIngredients(ingredientsParse);

                        //attempt to get pickupTimes
                        List<String> pickupTimesParse = objectMapper.readValue(pickupTimesJSON, new TypeReference<List<String>>() {});
                        listing.setPickupTimes(pickupTimesParse);

                        //attempt to get dietaryTypes
                        List<String> dietaryParse = objectMapper.readValue(dietaryJSON, new TypeReference<List<String>>() {});
                        listing.setDietaryType(dietaryParse);

                        //attempt to get dietaryPreferences
                        List<String> dietaryPrefParse = objectMapper.readValue(dietaryPrefJSON, new TypeReference<List<String>>() {});
                        listing.setDietaryPreferences(dietaryPrefParse);

                    } catch (JsonProcessingException e) {
                        throw new RuntimeException(e);
                    }
                    return listing;
                }
            });

            allListings.subList(4, allListings.size()).clear();
            return allListings;
        }
        else { //return 4 standard listings
            SearchFilterSort dummy = new SearchFilterSort();
            allListings = getListingsAndCooks(dummy);
            allListings.subList(4, allListings.size()).clear();
        }
        return allListings;
    }

    @Override
    public Optional<Integer> getCookIdByListingId(int id) {

        List<Integer> ids = jdbcTemplate.queryForList("select cookID from listings where id = ?", Integer.class, id);

        return ids.stream().findFirst();
    }

    public void managePortions(int listingID, int change) {
        String query = "UPDATE Listings SET portions = portions + ? WHERE id = ?";
        jdbcTemplate.update(query, change, listingID);
    }

}
