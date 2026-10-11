package au.edu.rmit.sept.webapp.admin.repositories;

import au.edu.rmit.sept.webapp.userManagement.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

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

    @Override
    public int addStrike(int id) {
        String query = "UPDATE users SET strikes = strikes + 1 WHERE id = ? AND userType <> 'admin'";
        return jdbcTemplate.update(query, id);
    }

    @Override
    public int getStrikes(int id) {
        String query = "SELECT strikes FROM users where id = ?";
        return jdbcTemplate.queryForObject(query, Integer.class, id);
    }

    @Override
    public Optional<Integer> getBuyerIdByReviewId(int id) {
        String query = "SELECT buyerID FROM Reviews WHERE id = ?";
        return jdbcTemplate.queryForList(query, Integer.class, id).stream().findFirst();
    }

    @Override
    public int adminClearReviewById(int id) {
        String query = "UPDATE Reviews SET review = NULL WHERE id = ?";
        return jdbcTemplate.update(query, id);
    }
}
