package be.kdg.integration4.evalebike.configuration.security;


import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;


public class CustomUserDetails extends User {
    private final int id;
    String name;
    public CustomUserDetails(int id,String username, String password,String name, Collection<? extends GrantedAuthority> authorities) {
        super(username, password,authorities);
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
