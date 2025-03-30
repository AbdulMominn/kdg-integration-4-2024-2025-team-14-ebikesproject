package be.kdg.integration4.evalebike.configuration.security;


import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;


public class CustomUserDetails extends User {
    String name;
    public CustomUserDetails(String username, String password,String name, Collection<? extends GrantedAuthority> authorities) {
        super(username, password,authorities);
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
