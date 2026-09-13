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
        String insertQuery = "insert into users(email, password, firstName, lastName, phoneNum, userType) values (?, ?, ?, ?, ?, ?)";
        return jdbcTemplate.update(insertQuery,
                user.getEmail(),
                user.getPassword(),
                user.getFirstName(),
                user.getLastName(),
                user.getPhoneNum(),
                user.getUserType());
    }

    @Override
    public User findByEmail(String email) {
        String query = "select * from users where email = ?";
        return jdbcTemplate.queryForObject(query, new UserRowMapper(), email);
    }

    @Override
    public int updateCookProfile(User user) {
        String updateQuery = "update users set firstName = ?, lastName = ?, city = ?, phoneNum = ?, bio = ? where email = ?";
        return jdbcTemplate.update(updateQuery,
                user.getFirstName(),
                user.getLastName(),
                user.getCity(),
                user.getPhoneNum(),
                user.getBio(),
                user.getEmail());

    }

    private static class UserRowMapper implements RowMapper<User> {
        @Override
        public User mapRow(ResultSet rs, int rowNum) throws SQLException {
            User user = new User();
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
            return user;
        }
    }

}