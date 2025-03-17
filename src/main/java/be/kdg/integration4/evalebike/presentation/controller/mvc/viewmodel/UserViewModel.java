package be.kdg.integration4.evalebike.presentation.controller.mvc.viewmodel;

import be.kdg.integration4.evalebike.domain.Roles;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public class UserViewModel {

    private String name;
    private String email;
    private String  phoneNumber;
    private String address;
    private String password;
    private Roles role;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Roles getRole() {
        return role;
    }

    public void setRole(Roles role) {
        this.role = role;
    }
}
