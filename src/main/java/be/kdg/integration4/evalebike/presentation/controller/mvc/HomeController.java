package be.kdg.integration4.evalebike.presentation.controller.mvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping("/dashboard")
    public String showDashboard() {
        return "CustomerBikeInfo";
    }
    @GetMapping("/Login")
    public String showLogin() {
        return "Login";
    }
    @GetMapping("/Signup")
    public String showSignUp() {
        return "Signup";
    }


}
