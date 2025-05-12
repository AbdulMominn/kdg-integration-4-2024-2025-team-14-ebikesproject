//package be.kdg.integration4.evalebike.presentation.controller.mvc;
//
//import be.kdg.integration4.evalebike.presentation.controller.api.dto.UserVehicleDTO;
//import be.kdg.integration4.evalebike.service.PdfGenerationService;
//import com.lowagie.text.DocumentException;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.GetMapping;
//
//import java.io.OutputStream;
//import java.util.HashMap;
//import java.util.Map;
//
//@Controller
//public class ReportPdfController {
//
//    private final PdfGenerationService pdfService;
//
//    public ReportPdfController(PdfGenerationService pdfService) {
//        this.pdfService = pdfService;
//    }
//
//    @GetMapping("/report/pdf")
//    public void generatePdf(HttpServletResponse response) throws Exception {
//        // Dummy data - replace with your real model
//        Map<String, Object> modelData = new HashMap<>();
//        modelData.put("vehicle", getVehicle()); // replace with actual data
//        modelData.put("userVehicle", getUserVehicle()); // replace with actual data
//
//        byte[] pdfBytes = pdfService.generatePdf("report-template", modelData); // template name without ".html"
//
//        response.setContentType("application/pdf");
//        response.setHeader("Content-Disposition", "attachment; filename=report.pdf");
//
//        OutputStream os = response.getOutputStream();
//        os.write(pdfBytes);
//        os.flush();
//    }
//
//    // Dummy methods — replace these with actual service calls or DTOs
//    private VehicleDTO getVehicle() {
//        return new VehicleDTO(); // fill values
//    }
//
//    private UserVehicleDTO getUserVehicle() {
//        return new UserVehicleDTO(); // fill values
//    }
//}
