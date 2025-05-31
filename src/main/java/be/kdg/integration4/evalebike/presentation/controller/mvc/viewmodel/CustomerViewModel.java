package be.kdg.integration4.evalebike.presentation.controller.mvc.viewmodel;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.springframework.stereotype.Component;

@Component
public class CustomerViewModel {
    @NotBlank(message = "name is mandatory!")
    @Size(min=2,max = 100, message = "name should between 3-100 characters!.")
    private String name;
    @NotBlank(message = "Email is mandatory!")
    @Email(message = "Invalid email format!")
    private String email;
    @Pattern(regexp = "^(\\+\\d{2})?\\d{10}$", message = "Invalid phone number! Must be between 10-15 digits.")
    private String  phoneNumber;
    @NotBlank(message = "address should be mandatory")
    private String address;

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
