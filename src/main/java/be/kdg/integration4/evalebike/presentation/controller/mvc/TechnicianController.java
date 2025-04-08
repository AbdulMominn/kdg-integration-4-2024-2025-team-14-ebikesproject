package be.kdg.integration4.evalebike.presentation.controller.mvc;

import be.kdg.integration4.evalebike.configuration.security.CustomUserDetails;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/technician")
public class TechnicianController {


    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        return "technician/CustomerInfo";
    }
    @GetMapping("/bike_details")
    public String showBikePage(Model model) {
        return "technician/registerBike";
    }
    @GetMapping("/home")
    public String showHomePage(@AuthenticationPrincipal CustomUserDetails userDetails ,Model model ) {
        model.addAttribute("userDetails", userDetails);
        return "technician/Home";
    }

    @GetMapping("/PreTest")
    public String showTestPage(Model model) {

        return "technician/TestCheckPage";
    }

    @GetMapping("/LiveData")
    public String showLivePage(Model model) {

        return "technician/LiveData";
    }
}
