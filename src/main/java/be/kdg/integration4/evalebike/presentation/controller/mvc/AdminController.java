package be.kdg.integration4.evalebike.presentation.controller.mvc;


import be.kdg.integration4.evalebike.configuration.security.CustomUserDetails;
import be.kdg.integration4.evalebike.domain.Roles;
import be.kdg.integration4.evalebike.domain.Status;
import be.kdg.integration4.evalebike.domain.TestBench;
import be.kdg.integration4.evalebike.domain.User;
import be.kdg.integration4.evalebike.service.TestBenchService;
import be.kdg.integration4.evalebike.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;
    private final TestBenchService testBenchService;

    public AdminController(TestBenchService testBenchService, UserService userService) {
        this.testBenchService = testBenchService;
        this.userService = userService;
    }

    @GetMapping("/dashboard")
    public String showAdminDashboard(@AuthenticationPrincipal CustomUserDetails userDetails ,Model model) {
        model.addAttribute("userDetails", userDetails);
        model.addAttribute("users", userService.getAllUsers());
        model.addAttribute("techs", userService.getAllByRole(Roles.TECHNICIAN));
        model.addAttribute("customers", userService.getAllByRole(Roles.CUSTOMER));
        model.addAttribute("testBenches", testBenchService.getAllTestBenches());
        return "administrator/Dashboard";
    }
    @PostMapping("/assignRole")
    public String assignTechnicianRole(@RequestParam List<Integer> selectedUsers) {
        for (int userId : selectedUsers) {
            User user = userService.findById(userId);
            user.setRole(Roles.TECHNICIAN);
            userService.save(user);
        }
        return "redirect:/admin/dashboard";
    }
    @PostMapping("/removeRole")
    public String RemoveTechnicianRole(@RequestParam int technicianId) {

            User user = userService.findById(technicianId);
            user.setRole(Roles.CUSTOMER);
            userService.save(user);

        return "redirect:/admin/dashboard";
    }


    @GetMapping("/testbenchusers")
    public String showTestBenchUserPage(@RequestParam(required = false) Integer tech_id, Model model ) {

        if (tech_id != null) {
            User selectedTech = userService.findById(tech_id);
            selectedTech.getTestBenches().size();
            model.addAttribute("SelectedTech", selectedTech);
        }
        System.out.println("SelectedTech: " + tech_id); // Check if it's null


        model.addAttribute("testBenches", testBenchService.getAllTestBenches());


        List<User> technicians = userService.getAllByRole(Roles.TECHNICIAN);
        for (User tech : technicians) {
            tech.getTestBenches().size(); // Force load for each technician
        }
        model.addAttribute("technicians", technicians);


//        model.addAttribute("technicians", userService.getAllByRole(Roles.TECHNICIAN));
        return "administrator/TestBenchUsers";
    }

//    @PostMapping("/assignTestBench")
//    public String assignTestBench(@RequestParam int techId, @RequestParam int testBenchId , Model model) {
//        var technician =  userService.findById(techId);
//        var ownedTestBench = testBenchService.getTestBenchesByOwner(technician);
//        var testbench = testBenchService.getTestBenchById(testBenchId);
//        testbench.setUser(technician);
//        testBenchService.save(testbench);
//        technician.setTestBenches((List<TestBench>) testbench);
//        System.out.println(technician);
//
//        userService.save(technician);
//
//
//        return "redirect:/admin/testbenchusers";
//    }

    @PostMapping("/removeOwnedBench")
    public String removeOwnedTestBench(@RequestParam int BENCH_ID, @RequestParam int techTestBenchDetails, Model model) {

        return "redirect:/admin/testbenchusers";
    }

    @GetMapping("/testbenchdetails")
    public String showTestBenchDetailsPage(Model model) {

        return "administrator/TestBenchDetails";
    }

    @GetMapping("/logsinfo")
    public String showLogsPage(Model model) {

        return "administrator/ErrorLogs";
    }

    @GetMapping("/testBench")
    public String showTestBenchPage(Model model) {
        model.addAttribute("TestBenches", testBenchService.getAllTestBenches());

        return "administrator/HandleTestBench";
    }



    @PostMapping("/createTestBench")
    public String createTestBench(@RequestParam String testBenchLoc, RedirectAttributes redirectAttributes) {

        TestBench testBench = new TestBench();
        var existingBench = testBenchService.getTestBenchByLocation(testBenchLoc);

        if (existingBench != null) {
            redirectAttributes.addFlashAttribute("existingBenchMessage", "Test Bench with this location already exists");
            return "redirect:/admin/testBench";
        }else {
            testBench.setLocation(testBenchLoc);
            testBench.setStatus(Status.PENDING);
            testBenchService.createTestBench(testBench);
        }

        return "redirect:/admin/testBench";
    }


    @PostMapping("/removeTestBench")
    public String removeTestBench(@RequestParam int deleteButtonId) {
        testBenchService.deleteTestBenchById(deleteButtonId);
        return "redirect:/admin/testBench";
    }

}
