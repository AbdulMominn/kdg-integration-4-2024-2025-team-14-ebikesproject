package be.kdg.integration4.evalebike.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Home {

    @GetMapping("/dashboard")
    public String showDashboard() {
        return "CustomerBikeInfo";
    }
    @GetMapping("/Login")
    public String showLogin() {
        return "Login";
    }
}