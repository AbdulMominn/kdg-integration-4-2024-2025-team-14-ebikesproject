package be.kdg.integration4.evalebike.presentation.controller.mvc;


import be.kdg.integration4.evalebike.configuration.security.CustomUserDetails;
import be.kdg.integration4.evalebike.domain.Roles;
import be.kdg.integration4.evalebike.domain.Status;
import be.kdg.integration4.evalebike.domain.TestBench;
import be.kdg.integration4.evalebike.domain.User;
import be.kdg.integration4.evalebike.service.TestBenchService;
import be.kdg.integration4.evalebike.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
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
    public String showAdminDashboard(@AuthenticationPrincipal CustomUserDetails userDetails ,Model model, HttpServletRequest request) {
        model.addAttribute("userDetails", userDetails);
        model.addAttribute("users", userService.getAllUsers());
        model.addAttribute("techs", userService.getAllByRole(Roles.TECHNICIAN));
        model.addAttribute("customers", userService.getAllByRole(Roles.CUSTOMER));
        model.addAttribute("testBenches", testBenchService.getAllTestBenches());
        model.addAttribute("currentUri", request.getRequestURI());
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
    public String showTestBenchUserPage(@RequestParam(required = false) Integer tech_id, Model model,HttpServletRequest request ) {

        if (tech_id != null) {
            User selectedTech = userService.findById(tech_id);
            model.addAttribute("SelectedTech", selectedTech);
        }

        model.addAttribute("testBenches", testBenchService.getAllTestBenches());
        model.addAttribute("currentUri", request.getRequestURI());

        List<User> technicians = userService.getRolesWithTestBenches(Roles.TECHNICIAN);
        model.addAttribute("technicians", technicians);

        return "administrator/TestBenchUsers";
    }

    @PostMapping("/assignTestBench")
    public String assignTestBench(@RequestParam int techId, @RequestParam int testBenchId , Model model) {
        var technician =  userService.findById(techId);
        var testBench = testBenchService.getTestBenchById(testBenchId);
        testBench.setUser(technician);
        testBenchService.save(testBench);
        technician.getTestBenches().add(testBench);
        System.out.println(technician);
        userService.save(technician);



        return "redirect:/admin/testbenchusers";
    }

    @GetMapping("/techbenches")
    @ResponseBody
    public ResponseEntity<?> getTechBenches(@RequestParam int techId) {
        System.out.println("Fetching benches for tech ID: " + techId);

        User tech = userService.findById(techId);
        if (tech == null) {
            System.out.println("Tech not found.");
            return ResponseEntity.notFound().build();
        }

        System.out.println("Benches: " + tech.getTestBenches());
        return ResponseEntity.ok(tech.getTestBenches());
    }


    @DeleteMapping("/removeOwnedBench")
    public ResponseEntity<?> removeOwnedBenchAjax(@RequestParam int benchId) {
        TestBench bench = testBenchService.getTestBenchById(benchId);
        if (bench == null || bench.getUser() == null) return ResponseEntity.notFound().build();

        bench.setUser(null);
        testBenchService.save(bench);

        return ResponseEntity.ok().build();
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
    public String showTestBenchPage(Model model, HttpServletRequest request) {
        model.addAttribute("TestBenches", testBenchService.getAllTestBenches());
        model.addAttribute("currentUri", request.getRequestURI());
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
