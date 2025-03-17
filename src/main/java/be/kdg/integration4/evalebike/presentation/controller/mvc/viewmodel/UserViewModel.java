package be.kdg.integration4.evalebike.presentation.controller.mvc.viewmodel;

import be.kdg.integration4.evalebike.domain.Roles;
import jakarta.validation.constraints.*;

public class UserViewModel {

    @NotBlank(message = "name is mandatory!")
    @Size(min=2,max = 100, message = "name should between 3-100 characters!.")
    private String name;
    @NotBlank(message = "Email is mandatory!")
    @Email(message = "Invalid email format!")
    private String email;
    @Pattern(regexp = "^(\\+\\d{2})?\\d{10}$", message = "Invalid phone number! Must be between 10-15 digits.")
    private String  phoneNumber;
    @NotBlank(message = "address should be manadatory")
    private String address;
    @NotBlank(message = "Password is mandatory!")
    @Size(min = 8, message = "Password must be at least 8 characters long!")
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
