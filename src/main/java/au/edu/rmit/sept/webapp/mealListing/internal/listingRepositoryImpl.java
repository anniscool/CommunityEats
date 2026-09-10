package au.edu.rmit.sept.webapp.mealListing.internal;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.jdbc.datasource.init.UncategorizedScriptException;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import javax.sql.DataSource;
import java.io.IOException;
import java.util.Date;
import java.util.List;

//sebs stuff
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

//function: implement all the operations to the database.
@Repository
public class listingRepositoryImpl implements listingRepository{
    private int id;
    private String name;
    private String description;
    private byte[] imgByte;
    private CuisineType cuisineType;
    private DietaryType dietaryType;
    //change in sprint 2
    private String ingredients;
    private float price;
    private int portions;
    private String address;
    private Date dateReleased;

    @Autowired
    JdbcTemplate jdbcTemplate;

    //stuff from sebastian's web app coding notes - i think this differs from what u have anna
    private final DataSource source;

    public listingRepositoryImpl(DataSource source) {
        this.source = source;
    }

    @Override
    public int addListing(Listing listing)  {
        String insertQuery = "insert into listings(name, description, img, cuisineType, dietaryType, ingredients, price, portions, address) values (?,?,?,?,?,?,?,?,?)";

        //Ingredients input is empty
        if (listing.getIngredients().isEmpty()){
            return jdbcTemplate.update(insertQuery,listing.getName(),listing.getDescription(), listing.getImg(), listing.getCuisineType().name(), listing.getDietaryType().name(), null, listing.getPrice(), listing.getPortions(), listing.getAddress());
        }
        else {
            try {
                ObjectMapper objectMapper = new ObjectMapper();
                String jsonIngredients = objectMapper.writeValueAsString(listing.getIngredients());
                System.out.println("JSON: " + jsonIngredients);
                return jdbcTemplate.update(insertQuery,listing.getName(),listing.getDescription(), listing.getImg(), listing.getCuisineType().name(), listing.getDietaryType().name(), jsonIngredients, listing.getPrice(), listing.getPortions(), listing.getAddress());
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public List<Listing> getAllListings() {
        String selectAllQuery = "select id, name, description, img, cuisineType, dietaryType, ingredients, price, portions, address, dateReleased from listings";
        List<Listing> allListingsList = jdbcTemplate.query(selectAllQuery, new BeanPropertyRowMapper<Listing>(Listing.class));
        return allListingsList;
    }

    //overwriting anna's stuff with seb's web app stuff.
    @Override
    public Listing getListingById(int id) {
        String selectByIdQuery = "select id, name, description, img, cuisineType, dietaryType, ingredients, price, portions, address, dateReleased from listings where id = ?";
        Listing listing = jdbcTemplate.queryForObject(selectByIdQuery, BeanPropertyRowMapper.newInstance(Listing.class), id);
        return listing;
//        try {
//            Connection connection = this.source.getConnection();
//            PreparedStatement stm = connection.prepareStatement("SELECT * FROM listings;");
//            List<Listing> listings = new ArrayList<>();
//            ResultSet rs = stm.executeQuery();
//            while (rs.next()) {
//                Listing l = new Listing(rs.getLong(1), rs.getString(2), rs.getInt(3));
//                listings.add(l);
//            }
//            connection.close();
//            return listings;
//        } catch (SQLException e) {
//            throw new UncategorizedScriptException("Error in findAll", e);
//        }
    }

    @Override
    public int updateListing(Listing listing) {
        String updateQuery = "update listings set name = ?, description = ?, img = ?, cuisineType = ?, dietaryType = ?, ingredients = ?, price = ?, portions = ?, address = ? where id = ?";
        return jdbcTemplate.update(updateQuery,listing.getId(),listing.getName(),listing.getDescription(), listing.getImg(),listing.getCuisineType().name(), listing.getDietaryType().name(), listing.getIngredients(), listing.getPrice(), listing.getPortions(), listing.getAddress(), listing.getDateReleased());
    }

    @Override
    public int deleteByListingId(int id) {
        String deleteByIdQuery = "delete from listings where id = ?";
        return jdbcTemplate.update(deleteByIdQuery, id);
    }

}
