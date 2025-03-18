package be.kdg.integration4.evalebike.presentation.controller.mvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LoginController {
    @GetMapping("/Login")
    public String login() {
        return "Login";
    }

    @PostMapping("/LoginNew")
    public String loginNew() {
        return "LoginNew";
    }



}
