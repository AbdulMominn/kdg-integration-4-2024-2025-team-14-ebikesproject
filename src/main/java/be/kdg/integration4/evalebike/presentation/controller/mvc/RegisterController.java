package be.kdg.integration4.evalebike.presentation.controller.mvc;

import be.kdg.integration4.evalebike.domain.Roles;
import be.kdg.integration4.evalebike.domain.User;
import be.kdg.integration4.evalebike.domain.UserVehicle;
import be.kdg.integration4.evalebike.domain.Vehicle;
import be.kdg.integration4.evalebike.presentation.controller.mvc.viewmodel.UserViewModel;
import be.kdg.integration4.evalebike.service.UserService;
import be.kdg.integration4.evalebike.service.VehicleService;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.validation.Valid;

import java.util.List;

@Controller
public class RegisterController {

    private final UserService userService;
    private final VehicleService vehicleService;

    public RegisterController(UserService userService, VehicleService vehicleService) {
        this.userService = userService;
        this.vehicleService = vehicleService;
    }

    @GetMapping("/registerCustomer")
    public String registerCustomer(Model model) {
        System.out.println("Inside registerCustomer method");//Debugging
        model.addAttribute("user", new UserViewModel());
        return "technician/registerCustomer";
    }

    @PostMapping("/registerCustomer")
    public String registerCustomer(@ModelAttribute("user") @Valid UserViewModel userViewModel  , BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "technician/registerCustomer";
        }

        try{
            User user = new User();
            user.setName(userViewModel.getName());
            user.setEmail(userViewModel.getEmail());
            user.setPhoneNumber(userViewModel.getPhoneNumber());
            user.setAddress(userViewModel.getAddress());
            user.setPassword(userViewModel.getPassword());
            user.setRole(Roles.CUSTOMER);
            userService.save(user);
        }catch(Exception e){
            bindingResult.rejectValue("email", "error.user", "Email already exists");
            return "technician/registerCustomer";
        }
        return "redirect:/technician/registerVehicle";
    }

    @GetMapping("/registerVehicle")
    public String registerBike(Model model) {
        model.addAttribute("vehicle", new Vehicle());
        model.addAttribute("users", userService.getAllUsers());
        return "technician/registerVehicle";
    }

    @PostMapping("/registerVehicle")
    public String registerBike(@ModelAttribute("vehicle") Vehicle vehicle,
                               @RequestParam ("user_id") int user_id,
                               BindingResult bindingResult,
                               Model model)
    {
        if (bindingResult.hasErrors()) {
            model.addAttribute("users", userService.getAllUsers());
            return "technician/registerVehicle";
        }

        User user = userService.findById(user_id);
        if (user == null) {
            bindingResult.rejectValue("user_id", "error.user", "User does not exist");
            model.addAttribute("users", userService.getAllUsers());
            return "technician/registerVehicle";
        }

        UserVehicle userVehicle = new UserVehicle();
        userVehicle.setUser(user);
        userVehicle.setVehicle(vehicle);
        vehicle.setUserVehicles(List.of(userVehicle));
        vehicleService.save(vehicle);
        return "redirect:/technician/registerVehicle";
    }
}
