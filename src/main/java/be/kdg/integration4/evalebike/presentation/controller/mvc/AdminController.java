package be.kdg.integration4.evalebike.presentation.controller.mvc;


import be.kdg.integration4.evalebike.configuration.security.CustomUserDetails;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
public class AdminController {


    @GetMapping("/dashboard")
    public String showAdminDashboard(@AuthenticationPrincipal CustomUserDetails userDetails ,Model model) {
        model.addAttribute("userDetails", userDetails);
        return "administrator/Dashboard";
    }
    @GetMapping("/testbenchusers")
    public String showTestBenchUserPage(Model model ) {
        return "administrator/TestBenchUsers";
    }

    @GetMapping("/testbenchdetails")
    public String showTestBenchDetailsPage(Model model) {

        return "administrator/TestBenchDetails";
    }

    @GetMapping("/logsinfo")
    public String showLogsPage(Model model) {

        return "administrator/ErrorLogs";
    }
    @GetMapping("/updatepage")
    public String showUpdatesPage(Model model) {

        return "administrator/Update";
    }

}
