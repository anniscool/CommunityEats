package au.edu.rmit.sept.webapp.userManagement.signUp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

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

}