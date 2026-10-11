package au.edu.rmit.sept.webapp.userManagement.repositories;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.htmlunit.corejs.javascript.interpreterv2.instruction.Int;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import au.edu.rmit.sept.webapp.userManagement.models.User;

@Repository
public class UserRepositoryImpl implements UserRepository {

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Override
    public int insertUser(User user) {

        //treat blank postcode as null
        Integer postcode = (user.getPostcode() == null || user.getPostcode().isBlank()) ? null : Integer.parseInt(user.getPostcode());

        String insertQuery = "insert into Users(email, password, firstName, lastName, phoneNum, userType, street, postcode, state) values (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        return jdbcTemplate.update(insertQuery,
                user.getEmail(),
                user.getPassword(),
                user.getFirstName(),
                user.getLastName(),
                user.getPhoneNum(),
                user.getUserType(),
                user.getStreet(),
                postcode,
                user.getState());
    }

    @Override
    public boolean searchUserByEmail(String email) {
        String query = "select count(*) from Users where email = ?";
        Integer count = jdbcTemplate.queryForObject(query, Integer.class, email);

        if (count != null && count > 0) {
            return true;
        }
        else {
            return false;
        }
    }

    @Override
    public User findByEmail(String email) {
        String query = "select * from Users where email = ?";
        User user = jdbcTemplate.queryForObject(query, new BeanPropertyRowMapper<>(User.class){
            @Override
            public User mapRow(ResultSet rs, int rowNum) throws SQLException {
                User cook = super.mapRow(rs, rowNum);

                String cuisinesJSON = rs.getString("cuisines");
                String nullString = "\"" + null + "\"";
                if (cuisinesJSON != null && !cuisinesJSON.equals(nullString)) {
                    ObjectMapper objectMapper = new ObjectMapper();


                    //strip quotation marks before and after []
//                    cuisinesJSON = cuisinesJSON.substring(1, cuisinesJSON.length() - 1);
                    cuisinesJSON = cuisinesJSON.replace("\\", "");
                    System.out.println("cuisinesJSON " + cuisinesJSON);

                    try {
                        System.out.println("trying to parse");
                        List<String> cuisinesParse = objectMapper.readValue(cuisinesJSON, new TypeReference<List<String>>() {
                        });
                        System.out.println("List string cuisines parse: " + cuisinesParse);
                        cook.setCuisines(cuisinesParse);
                    } catch (JsonProcessingException e) {
                        throw new RuntimeException(e);
                    }
                }

                return cook;
            }
        }, email);
        return user;
    }

    @Override
    public User findById(int id) {
        String query = "select * from users where id = ?";

        try {
            return jdbcTemplate.queryForObject(query, new UserRowMapper(), id);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    @Override
    public String updateCookProfile(User user) {

        Integer postcode = (user.getPostcode() == null || user.getPostcode().isBlank()) ? null : Integer.parseInt(user.getPostcode());

        String updateQuery = "update users set firstName = ?, lastName = ?, city = ?, phoneNum = ?, bio = ?, street = ?, postcode = ?, state = ?, cuisines = ? where email = ?";
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            String jsonCuisines = objectMapper.writeValueAsString(user.getCuisines());
            System.out.println("JSON cuisines: " + jsonCuisines);

            jdbcTemplate.update(updateQuery,
                user.getFirstName(),
                user.getLastName(),
                user.getCity(),
                user.getPhoneNum(),
                user.getBio(),
                user.getStreet(),
                postcode,
                user.getState(),
                jsonCuisines,
                user.getEmail());

        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return "redirect:/cookProfile";

    }

    //
    @Override
    public int getStrikeCountByCookId(int cookID) {
        String sql = """
        SELECT COALESCE(strikes, 0)
        FROM users
        WHERE id = ? AND userType = 'cook'
        """;

        return jdbcTemplate.query(
                sql,
                rs -> rs.next() ? rs.getInt(1) : 0,
                cookID
        );
    }

    private static class UserRowMapper implements RowMapper<User> {
        @Override
        public User mapRow(ResultSet rs, int rowNum) throws SQLException {
            User user = new User();
            user.setId(rs.getInt("id"));
            user.setFirstName(rs.getString("firstName"));
            user.setLastName(rs.getString("lastName"));
            user.setEmail(rs.getString("email"));
            user.setPassword(rs.getString("password"));
            user.setUserType(rs.getString("userType"));
            user.setPhoneNum(rs.getString("phoneNum"));
            user.setBio(rs.getString("bio"));
            user.setCity(rs.getString("city"));
            //user.setCuisines(rs.getString("cuisines"));
            //user.setRating(rs.getFloat("rating"));
            String cuisinesJSON = rs.getString("cuisines");

            if (cuisinesJSON != null && !cuisinesJSON.isBlank()) {
                if (cuisinesJSON.startsWith("[")) {
                    try {
                        ObjectMapper objectMapper = new ObjectMapper();

                        List<String> cuisines =
                                objectMapper.readValue(
                                        cuisinesJSON,
                                        new TypeReference<List<String>>() {}
                                );

                        user.setCuisines(cuisines);

                    } catch (JsonProcessingException e) {
                        throw new RuntimeException(e);
                    }
                } else {
                    user.setCuisines(List.of(cuisinesJSON));
                }
            }

            user.setStreet(rs.getString("street"));
            int postcode = rs.getInt("postcode");
            user.setPostcode(rs.wasNull() ? "" : String.valueOf(postcode));
            user.setState(rs.getString("state"));
            return user;


        }
    }

}