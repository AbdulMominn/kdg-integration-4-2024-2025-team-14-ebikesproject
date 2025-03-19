package be.kdg.integration4.evalebike.presentation.controller.mvc;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/technician")
public class TechnicianController {

    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        return "technician/CustomerBikeInfo";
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
