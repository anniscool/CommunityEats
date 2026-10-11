package au.edu.rmit.sept.webapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.logout.CookieClearingLogoutHandler;
import org.springframework.security.web.authentication.logout.HeaderWriterLogoutHandler;
import org.springframework.security.web.header.writers.ClearSiteDataHeaderWriter;
import org.springframework.security.config.http.SessionCreationPolicy;


@Configuration
@EnableWebSecurity

public class SecurityConfig {
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    private final UserDetailsService userDetailsService;

    CookieClearingLogoutHandler cookies = new CookieClearingLogoutHandler("JSESSIONID");

    HeaderWriterLogoutHandler clearSiteData = new HeaderWriterLogoutHandler(new ClearSiteDataHeaderWriter(ClearSiteDataHeaderWriter.Directive.ALL));


    public SecurityConfig(
            UserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    //bean to control which routes require authentiction and which routes don't
    //currently, .permitAll() will allow access to all pages without login [this is termporary, will fix once login logic implemented]
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests((authorize) -> authorize
                        //currently granting access to pages regardless of role
                        //will finalise this based on team discussion
                        .requestMatchers("/", "/aboutUs", "/signup", "/login", "/search").permitAll() //all of these pages can be accessed by anyone
                        .requestMatchers("/listing", "/cooklisting", "/cookDashboard", "/cookProfile", "/cookProfile/deactivate").hasRole("cook")//pages that only cook can access
                        .requestMatchers("/buyerProfile", "/buyerDashboard", "/buyerProfile/deactivate").hasRole("buyer") //pages only buyers can access
                        .requestMatchers("/adminDashboard", "/admin/**").hasRole("admin") //pages only the admins can access
                        .anyRequest().permitAll()
                )

                .formLogin((form) -> form
                        .loginPage("/login")
                        .successHandler(customSuccessHandler())
                        .permitAll()
                )

                .logout(logout -> logout
                        .logoutSuccessUrl("/login?logout")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .addLogoutHandler(cookies)
                        .addLogoutHandler(clearSiteData)
                        .clearAuthentication(true)
                        .permitAll()
                )

                //without this h2 console isn't visible
                .csrf(csrf -> csrf.ignoringRequestMatchers("/h2-console/**"))
                .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()));
//                .sessionManagement()
//                .sessionCreationPolicy(SessionCreationPolicy.ALWAYS);

        return http.build();
    }

    //using the custom success handler to redirect the user to a specific page after login based on user role
    @Bean
    public AuthenticationSuccessHandler customSuccessHandler() {
        return new CustomAuthenticationSuccessHandler();
    }
}