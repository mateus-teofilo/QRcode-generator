package com.mateusteofilo.qrcode.generator.controller;

import com.mateusteofilo.qrcode.generator.dto.QrCodeGenerateRequest;
import com.mateusteofilo.qrcode.generator.dto.QrCodeGenerateResponse;
import com.mateusteofilo.qrcode.generator.services.QrCodeGeneratorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/qrcode")
public class QrController {

    private final QrCodeGeneratorService qrCodeGeneratorService;

    public QrController(QrCodeGeneratorService qrCodeService) {

        this.qrCodeGeneratorService = qrCodeService;
    }

    @PostMapping
    public ResponseEntity<QrCodeGenerateResponse> generate(@RequestBody QrCodeGenerateRequest request) {
        try {
            QrCodeGenerateResponse response= this.qrCodeGeneratorService.generateAndUploadQrCode(request.text());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            System.out.println(e);
            return ResponseEntity.internalServerError().build();
        }
    }
}
