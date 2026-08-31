package au.edu.rmit.sept.webapp.mealListing.internal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.Date;
import java.util.List;

@Repository
public class listingRepositoryImpl implements listingRepository{
    private int id;
    private String name;
    private String description;
    private byte[] imgByte;
    private CuisineType cuisineType;
    private DietaryTypes dietaryType;
    //change in sprint 2
    private String ingredients;
    private float price;
    private int portions;
    private String address;
    private Date dateReleased;
    @Autowired
    JdbcTemplate jdbcTemplate;

    @Override
    public int addListing(Listing listing) {
        String insertQuery = "insert into listings(name, description, imgByte, cuisineType, dietaryType, ingredients, price, portions, address) values (?,?,?,?,?,?,?,?,?)";
        return jdbcTemplate.update(insertQuery,listing.getName(),listing.getDescription(), listing.getImgByte(), listing.getCuisineType().name(), listing.getDietaryType().name(), listing.getIngredients(), listing.getPrice(), listing.getPortions(), listing.getAddress());
    }

    @Override
    public List<Listing> getAllListings() {
        String selectAllQuery = "select id, name, description, imgByte, cuisineType, dietaryType, ingredients, price, portions, address, dateReleased from listings";
        List<Listing> allListingsList = jdbcTemplate.query(selectAllQuery, new BeanPropertyRowMapper<Listing>(Listing.class));
        return allListingsList;
    }


    @Override
    public Listing getListingById(int id) {
        String selectByIdQuery = "select id, name, description, imgByte, cuisineType, dietaryType, ingredients, price, portions, address, dateReleased from listings where id = ?";
        Listing listing = jdbcTemplate.queryForObject(selectByIdQuery, BeanPropertyRowMapper.newInstance(Listing.class), id);
        return listing;
    }

    @Override
    public int updateListing(Listing listing) {
        String updateQuery = "update listings set name = ?, description = ?, imgByte = ?, cuisineType = ?, dietaryType = ?, ingredients = ?, price = ?, portions = ?, address = ? where id = ?";
        return jdbcTemplate.update(updateQuery,listing.getId(),listing.getName(),listing.getDescription(), listing.getImgByte(),listing.getCuisineType().name(), listing.getDietaryType().name(), listing.getIngredients(), listing.getPrice(), listing.getPortions(), listing.getAddress(), listing.getDateReleased());
    }

    @Override
    public int deleteByListingId(int id) {
        String deleteByIdQuery = "delete from listings where id = ?";
        return jdbcTemplate.update(deleteByIdQuery, id);
    }

}
