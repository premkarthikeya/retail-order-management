package com.example.retailorder.controller;

import com.example.retailorder.service.ReportService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/reports")
public class ReportController {

    private final ReportService service;

    public ReportController(ReportService service) {
        this.service = service;
    }

    @GetMapping("/totalsales")
    public BigDecimal totalSales() {
        return service.totalSales();
    }
}
