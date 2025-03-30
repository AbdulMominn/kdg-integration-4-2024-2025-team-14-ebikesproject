package be.kdg.integration4.evalebike.presentation.controller.mvc;

import be.kdg.integration4.evalebike.domain.Roles;
import be.kdg.integration4.evalebike.domain.User;
import be.kdg.integration4.evalebike.presentation.controller.mvc.viewmodel.UserViewModel;
import be.kdg.integration4.evalebike.service.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class SignUpController {

    private final UserService userService;
    private final BCryptPasswordEncoder passwordEncoder;


    public SignUpController(BCryptPasswordEncoder passwordEncoder, UserService userService) {
        this.passwordEncoder = passwordEncoder;
        this.userService = userService;
    }

    @GetMapping("/Signup")
    public String signUp(Model model){
        model.addAttribute("user", new UserViewModel());
        return "Signup";
    }

    @PostMapping("/Signup")
    public String signUpUser(@Valid @ModelAttribute("user") UserViewModel userViewModel) {
        System.out.println("🔴 SIGNUP METHOD CALLED");  // Debugging
        User user = new User();
        //TEMPORARY IF STATEMENT
        //=============================================
        if(userViewModel.getName().equals("Admin")){
            user.setRole(Roles.ADMINISTRATOR);
        }else {
            user.setRole(Roles.TECHNICIAN); // changed it to  ADMIN FOR TESTING ONLY
        }
        //==============================================
        user.setName(userViewModel.getName());
        user.setAddress(userViewModel.getAddress());
        user.setEmail(userViewModel.getEmail());
        user.setPassword(passwordEncoder.encode(userViewModel.getPassword()));
        user.setPhoneNumber(userViewModel.getPhoneNumber());

        System.out.println("✅ User to Save: " + user); // Debugging
        userService.createUser(user);
        return "redirect:/Login";
    }

}
