package au.edu.rmit.sept.webapp.userManagement.logIn;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public class ExistingUserRepositoryImpl implements ExistingUserRepository{

    @Autowired
    JdbcTemplate jdbcTemplate;

    public ReturningUser findUserByEmail(String email) {
        RowMapper<ReturningUser> userRowMapper = (rs, rowNum) -> new ReturningUser(rs.getString("EMAIL"), rs.getString("PASSWORD"), rs.getString("USERTYPE"));
        List<ReturningUser> userList = jdbcTemplate.query("SELECT email, password, usertype FROM users WHERE email = ?", userRowMapper, email);
        return userList.get(0);
    }
}
