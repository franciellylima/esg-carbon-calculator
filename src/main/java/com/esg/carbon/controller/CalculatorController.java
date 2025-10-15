package com.esg.carbon.controller;

import com.esg.carbon.dto.CompanyDataDTO;
import com.esg.carbon.dto.CarbonReportDTO;
import com.esg.carbon.model.CarbonReport;
import com.esg.carbon.service.CarbonCalculatorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/carbon")
@CrossOrigin(origins = "*")
public class CalculatorController {

    @Autowired
    private CarbonCalculatorService calculatorService;

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("message", "ESG Carbon Calculator está funcionando");
        response.put("version", "1.0.0");
        return ResponseEntity.ok(response);
    }

    @PostMapping("/calculate")
    public ResponseEntity<CarbonReportDTO> calculateEmissions(@Valid @RequestBody CompanyDataDTO data) {
        CarbonReportDTO report = calculatorService.calculateCarbonFootprint(data);
        return ResponseEntity.ok(report);
    }

    @GetMapping("/reports/{cnpj}")
    public ResponseEntity<List<CarbonReport>> getCompanyReports(@PathVariable String cnpj) {
        List<CarbonReport> reports = calculatorService.getCompanyReports(cnpj);
        return ResponseEntity.ok(reports);
    }

    @GetMapping("/info")
    public ResponseEntity<Map<String, Object>> getInfo() {
        Map<String, Object> info = new HashMap<>();
        info.put("application", "ESG Carbon Calculator");
        info.put("description", "API para cálculo de pegada de carbono");
        info.put("version", "1.0.0");
        info.put("endpoints", new String[]{
            "GET /api/v1/carbon/health",
            "POST /api/v1/carbon/calculate",
            "GET /api/v1/carbon/reports/{cnpj}",
            "GET /api/v1/carbon/info"
        });
        return ResponseEntity.ok(info);
    }
}
