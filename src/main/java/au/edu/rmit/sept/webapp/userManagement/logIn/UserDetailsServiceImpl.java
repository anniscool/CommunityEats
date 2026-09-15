package au.edu.rmit.sept.webapp.userManagement.logIn;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    JdbcTemplate jdbcTemplate;

    //using the in built spring boot user details service to authenticate user login
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        RowMapper<ReturningUser> userRowMapper = (rs, rowNum) -> new ReturningUser(rs.getString("EMAIL"), rs.getString("PASSWORD"), rs.getString("USERTYPE"));
        List<ReturningUser> userList = jdbcTemplate.query("SELECT email, password, usertype FROM users WHERE email = ?", userRowMapper, email);
        //if the list is empty that means that the user doesnt exist
        if (userList.isEmpty()) {
            throw new RuntimeException("User does not exist!");
        }
        //mapping the found user to the user details object that must be returned
        return User.withUsername(userList.get(0).getEmail())
                .password(userList.get(0).getPassword())
                .roles(userList.get(0).getUserType())
                .build();
    }
}
