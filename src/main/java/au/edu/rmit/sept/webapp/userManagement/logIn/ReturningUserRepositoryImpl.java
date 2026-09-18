package au.edu.rmit.sept.webapp.userManagement.logIn;

import au.edu.rmit.sept.webapp.userManagement.signUp.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ReturningUserRepositoryImpl implements ReturningUserRepository{

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Override
    public User findUserByEmail(String email) {
        String findUser = "SELECT * FROM users WHERE email = ?";
        return jdbcTemplate.queryForObject(findUser, new BeanPropertyRowMapper<>(User.class), email);
    }

    @Override
    public int updateBuyerProfile(User buyer) {
        String update = "UPDATE users SET firstName = ?, lastName = ?, phoneNum = ? WHERE email = ?";
        return jdbcTemplate.update(update, buyer.getFirstName(), buyer.getLastName(), buyer.getPhoneNum(), buyer.getEmail());
    }

    @Override
    public int updateCuisineSpeciality(User buyer) {
        String update = "UPDATE users SET cuisines = ? WHERE email = ?";
        return  jdbcTemplate.update(update, buyer.getCuisines(), buyer.getEmail());
    }

}
