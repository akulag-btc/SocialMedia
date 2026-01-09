package com.btc.socialmedia.controller;

import com.btc.socialmedia.service.ReportService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/users/{id}/pdf")
    public ResponseEntity<byte[]> generateUserPdf(@PathVariable Long id) throws Exception {

        byte[] pdf = reportService.generateUserReport(id);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=user_" + id + "_report.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}

