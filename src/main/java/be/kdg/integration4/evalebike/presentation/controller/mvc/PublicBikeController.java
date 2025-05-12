package be.kdg.integration4.evalebike.presentation.controller.mvc;
import be.kdg.integration4.evalebike.domain.TestReport;
import be.kdg.integration4.evalebike.domain.Vehicle;
import be.kdg.integration4.evalebike.service.TestReportService;
import be.kdg.integration4.evalebike.service.VehicleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/public/bikes")
public class PublicBikeController {

    private final VehicleService vehicleService;
    private final TestReportService testReportService;

    public PublicBikeController(VehicleService vehicleService, TestReportService testReportService) {
        this.vehicleService = vehicleService;
        this.testReportService = testReportService;
    }

    @GetMapping
    public String showBikes(Model model) {
        List<Vehicle> vehicles = vehicleService.findAllVehicles(); // Fetch all vehicles
        model.addAttribute("vehicles", vehicles); // Add vehicles to the model
        return "public/bikes"; // Return the correct view (public/bikes.html)
    }

    @GetMapping("/report/{bikeId}/overview")
    public String showReportOverview(@PathVariable int bikeId, Model model) {
        Vehicle vehicle = vehicleService.findById(bikeId);
        if (vehicle == null) return "error/404";

        List<TestReport> reports = testReportService.findReportsByVehicleId(bikeId);
        model.addAttribute("bike", vehicle);
        model.addAttribute("reports", reports);
        return "public/report-overview"; // public/report-overview.html
    }
//    @GetMapping("/report/{bikeId}/detail/{reportId}")
//    public String showReportDetail(@PathVariable int bikeId, @PathVariable int reportId, Model model) {
//        Vehicle vehicle = vehicleService.findById(bikeId);
//        if (vehicle == null) return "error/404";
//
//        Optional<TestReport> reportOpt = testReportService.findByBikeIdAndReportId(bikeId,reportId);
//        if (reportOpt.isEmpty()) return "error/404";
//
//        TestReport report = reportOpt.get();
//        model.addAttribute("bike", vehicle);
//        model.addAttribute("report", report);
//        return "public/report-detail"; // make sure this view exists
//         }

@GetMapping("/report/{bikeId}/detail/{reportId}")
public String showReportDetail(@PathVariable int bikeId,
                               @PathVariable int reportId,
                               Model model) {

    // Fetch report and validate bike ownership
    Optional<TestReport> reportOpt = testReportService.findByBikeIdAndReportId(bikeId, reportId);
    if (reportOpt.isEmpty()) {
        return "error/404"; // Report doesn't exist or doesn't belong to the bike
    }

    TestReport report = reportOpt.get();
    Vehicle vehicle = report.getTest().getUserVehicle().getVehicle();

    model.addAttribute("bike", vehicle);
    model.addAttribute("report", report);

    return "public/report-detail"; // Ensure this Thymeleaf view exists
}

}
