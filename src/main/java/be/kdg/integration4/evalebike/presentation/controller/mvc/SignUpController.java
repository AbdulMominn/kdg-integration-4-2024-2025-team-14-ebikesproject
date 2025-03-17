package be.kdg.integration4.evalebike.presentation.controller.mvc;

import be.kdg.integration4.evalebike.domain.Roles;
import be.kdg.integration4.evalebike.domain.User;
import be.kdg.integration4.evalebike.presentation.controller.mvc.viewmodel.UserViewModel;
import be.kdg.integration4.evalebike.repository.UserRepository;
import be.kdg.integration4.evalebike.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class SignUpController {

    private final UserViewModel userViewModel;
    private final UserService userService;



    public SignUpController(UserService userService, UserViewModel userViewModel) {
        this.userService = userService;
        this.userViewModel = userViewModel;
    }

    @GetMapping("/Signup")
    public String signUp(){
        return "Signup";
    }

    @PostMapping("/SignupUser")
    public String signUpUser(UserViewModel userViewModel) {
        User user = new User();
        user.setAddress(userViewModel.getAddress());
        user.setRole(Roles.CUSTOMER);
        user.setEmail(userViewModel.getEmail());
        user.setPassword(userViewModel.getPassword());
        user.setPhoneNumber(userViewModel.getPhoneNumber());
        userService.createUser(user);
        return "redirect:/Login";
    }

}
