package au.edu.rmit.sept.webapp.userManagement.signUp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;

@Repository
public class UserRepositoryImpl implements UserRepository {

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Override
    public int insertUser(User user) {

        //treat blank postcode as null
        Integer postcode = (user.getPostcode() == null || user.getPostcode().isBlank()) ? null : Integer.parseInt(user.getPostcode());

        String insertQuery = "insert into users(email, password, firstName, lastName, phoneNum, userType, street, postcode, state) values (?, ?, ?, ?, ?, ?, ?, ?, ?)";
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
        String query = "select count(*) from users where email = ?";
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
        String query = "select * from users where email = ?";
        return jdbcTemplate.queryForObject(query, new UserRowMapper(), email);
    }

    @Override
    public User findById(int id) {
        String query = "select * from users where id = ?";
        return jdbcTemplate.queryForObject(query, new UserRowMapper(), id);
    }

    @Override
    public int updateCookProfile(User user) {

        Integer postcode = (user.getPostcode() == null || user.getPostcode().isBlank()) ? null : Integer.parseInt(user.getPostcode());

        String updateQuery = "update users set firstName = ?, lastName = ?, city = ?, phoneNum = ?, bio = ?, street = ?, postcode = ?, state = ?, cuisines = ? where email = ?";
        return jdbcTemplate.update(updateQuery,
                user.getFirstName(),
                user.getLastName(),
                user.getCity(),
                user.getPhoneNum(),
                user.getBio(),
                user.getStreet(),
                postcode,
                user.getState(),
                user.getCuisines(),
                user.getEmail());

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
            user.setCuisines(rs.getString("cuisines"));
            user.setRating(rs.getFloat("rating"));

            user.setStreet(rs.getString("street"));
            int postcode = rs.getInt("postcode");
            user.setPostcode(rs.wasNull() ? "" : String.valueOf(postcode));
            user.setState(rs.getString("state"));
            return user;
        }
    }

}