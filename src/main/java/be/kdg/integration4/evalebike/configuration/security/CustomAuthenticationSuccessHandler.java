package be.kdg.integration4.evalebike.configuration.security;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import java.io.IOException;
import java.util.Collection;

public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {


    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();

        String redirectUrl = "/default";

        for (GrantedAuthority authority : authorities) {
            String role = authority.getAuthority();
            if (role.equals("ROLE_ADMINISTRATOR")) {
                redirectUrl = "/admin/dashboard";
                break;
            } else if (role.equals("ROLE_TECHNICIAN")) {
                redirectUrl = "/technician/home";
                break;
            } else if (role.equals("ROLE_SUPERADMIN")) {
                redirectUrl = "/superAdmin/dashboard";
            }
            else if (role.equals("ROLE_CUSTOMER")) {
                redirectUrl = "/customer/customerDashboard";
            }
        }

        response.sendRedirect(redirectUrl);
    }
}
