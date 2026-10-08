package au.edu.rmit.sept.webapp.userManagement.repositories;

import au.edu.rmit.sept.webapp.userManagement.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

import au.edu.rmit.sept.webapp.userManagement.models.ReturningUser;

@Repository
public class ReturningUserRepositoryImpl implements ReturningUserRepository{

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Override
    public User findUserByEmail(String email) {
        String findUser = "SELECT * FROM Users WHERE email = ?";
        return jdbcTemplate.queryForObject(findUser, new BeanPropertyRowMapper<>(User.class), email);
    }

    @Override
    public int updateBuyerProfile(User buyer) {
        String update = "UPDATE users SET firstName = ?, lastName = ?, phoneNum = ? WHERE email = ?";
        return jdbcTemplate.update(update, buyer.getFirstName(), buyer.getLastName(), buyer.getPhoneNum(), buyer.getEmail());
    }

    @Override
    public ReturningUser findExistingUserByEmail(String email) {
        RowMapper<ReturningUser> userRowMapper = (rs, rowNum) -> new ReturningUser(rs.getString("EMAIL"), rs.getString("PASSWORD"), rs.getString("USERTYPE"));
        List<ReturningUser> userList = jdbcTemplate.query("SELECT email, password, usertype FROM users WHERE email = ?", userRowMapper, email);
        if (userList.isEmpty()) {
            throw new RuntimeException("User not found!");
        }
        return userList.get(0);
    }

    @Override
    public int deactivateUser(int id) {
        String query = "DELETE FROM users WHERE id = ?";
        return jdbcTemplate.update(query, id);
    }

}
