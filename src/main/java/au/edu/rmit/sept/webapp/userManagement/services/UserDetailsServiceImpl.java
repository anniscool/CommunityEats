package au.edu.rmit.sept.webapp.userManagement.services;

import au.edu.rmit.sept.webapp.userManagement.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

import au.edu.rmit.sept.webapp.userManagement.repositories.ReturningUserRepository;
import au.edu.rmit.sept.webapp.userManagement.models.ReturningUser;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private ReturningUserRepository returningUserRepository;

    //using the in built spring boot user details service to authenticate user login
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        ReturningUser foundUser = returningUserRepository.findExistingUserByEmail(email);
        if (foundUser == null) {
            throw new UsernameNotFoundException("User not found!");
        }
        //mapping the found user to the user details object that must be returned
        return User.withUsername(foundUser.getEmail())
                .password(foundUser.getPassword())
                .roles(foundUser.getUserType())
                .build();
    }
}
