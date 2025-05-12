package be.kdg.integration4.evalebike.presentation.controller.mvc;

import be.kdg.integration4.evalebike.domain.Vehicle;
import be.kdg.integration4.evalebike.service.QRCodeService;
import be.kdg.integration4.evalebike.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;

@RestController
@RequestMapping("/qr")
public class QRCodeController {

    private final QRCodeService qrCodeService;
    private final VehicleService vehicleService;

    @Autowired
    public QRCodeController(QRCodeService qrCodeService, VehicleService vehicleService) {
        this.qrCodeService = qrCodeService;
        this.vehicleService = vehicleService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<byte[]> getQRCode(@PathVariable int id) throws Exception {
        Vehicle vehicle = vehicleService.findById(id);
        if (vehicle == null) return ResponseEntity.notFound().build();
        int vehicleId = vehicle.getId();

//      String url = "localhost:8080/public/bikes/" + vehicle.getId() + "/reports";
        String url = "https://bikes-team14.duckdns.org/customer/report/" + vehicleId;//for secure management of reports
        System.out.println("URL: " + url);
        byte[] qrCodeBytes = qrCodeService.generateQRCodeBytes(url);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_TYPE, "image/png")
                .body(qrCodeBytes);
    }


}
