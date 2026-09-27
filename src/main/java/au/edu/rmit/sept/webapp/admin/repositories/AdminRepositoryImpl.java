package au.edu.rmit.sept.webapp.admin.repositories;

import au.edu.rmit.sept.webapp.userManagement.signUp.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AdminRepositoryImpl implements AdminRepository {
    @Autowired
    JdbcTemplate jdbcTemplate;

    @Override
    public List<User> findAllUsers() {
        String query = "SELECT * FROM users";
        return jdbcTemplate.query(query, new BeanPropertyRowMapper<>(User.class));
    }

    @Override
    public User findUserByEmail(String email) {
        String findUser = "SELECT * FROM users WHERE email = ?";
        return jdbcTemplate.queryForObject(findUser, new BeanPropertyRowMapper<>(User.class), email);
    }

    @Override
    public int deleteUser(int id) {
        String query = "DELETE FROM users WHERE id = ?";
        return jdbcTemplate.update(query, id);
    }
}
