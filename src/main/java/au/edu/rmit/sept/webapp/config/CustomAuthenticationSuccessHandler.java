package au.edu.rmit.sept.webapp.config;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import java.io.IOException;

public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {
    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        String redirectURL = request.getContextPath();
        //if the user loggin in is a cook, they should be directed to the cook dashboard
        if (authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_cook"))) {
            redirectURL += "/cookDashboard";
        }
        //if the user logging in is a buyer they should be directed to the cook dashboard
        else if (authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_buyer"))) {
            redirectURL += "/buyerDashboard";
        }

        else if (authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_admin"))) {
            redirectURL += "/adminDashboard";
        }
        response.sendRedirect(redirectURL);
    }
}
