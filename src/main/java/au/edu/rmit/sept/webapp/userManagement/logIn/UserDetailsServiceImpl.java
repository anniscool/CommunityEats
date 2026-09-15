package au.edu.rmit.sept.webapp.userManagement.logIn;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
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

//    @Override
//    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
//        String user = "select * from users where email = ?";
//        List<ReturningUser> userInfo = jdbcTemplate.query(user, new BeanPropertyRowMapper<>(ReturningUser.class), email);
//
//        if (userInfo.isEmpty()) {
//            throw new RuntimeException("User does not exist!");
//        }
//
//        UserDetails foundUser = userInfo.get(0);
//
//        return foundUser;
//    }

//    @Override
//    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
//        String query = "SELECT * FROM users WHERE email = ?";
//        ReturningUser user = jdbcTemplate.queryForObject(query, new BeanPropertyRowMapper<>(ReturningUser.class), email);
//
//        if (user == null) {
//            throw new RuntimeException("user not found!");
//        }
//
//        UserDetails userDetails = User.withUsername(user.getEmail())
//                .password(user.getPassword())
//                .roles(user.getUserType())
//                .build();
//
//        return userDetails;
//    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        RowMapper<ReturningUser> userRowMapper = (rs, rowNum) -> new ReturningUser(rs.getString("EMAIL"), rs.getString("PASSWORD"), rs.getString("USERTYPE"));
        List<ReturningUser> userList = jdbcTemplate.query("SELECT EMAIL, PASSWORD, USERTYPE FROM users WHERE email = ?", userRowMapper, email);
        if (userList.isEmpty()) {
            throw new RuntimeException("User does not exist!");
        }

        UserDetails foundUser = User.withUsername(userList.get(0).getEmail())
                .password(userList.get(0).getPassword())
                .roles(userList.get(0).getUserType())
                .build();

        return foundUser;
    }
}
