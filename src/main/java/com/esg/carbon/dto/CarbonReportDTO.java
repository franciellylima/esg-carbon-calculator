package com.esg.carbon.dto;

import java.time.LocalDateTime;
import java.util.List;

public class CarbonReportDTO {

    private String companyName;
    private String cnpj;
    private Double totalEmissions;
    private Double electricityEmissions;
    private Double fuelEmissions;
    private Double wasteEmissions;
    private String classificationLevel;
    private List<String> recommendations;
    private LocalDateTime reportDate;

    // Getters e Setters
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }

    public Double getTotalEmissions() { return totalEmissions; }
    public void setTotalEmissions(Double totalEmissions) {
        this.totalEmissions = totalEmissions;
    }

    public Double getElectricityEmissions() { return electricityEmissions; }
    public void setElectricityEmissions(Double electricityEmissions) {
        this.electricityEmissions = electricityEmissions;
    }

    public Double getFuelEmissions() { return fuelEmissions; }
    public void setFuelEmissions(Double fuelEmissions) {
        this.fuelEmissions = fuelEmissions;
    }

    public Double getWasteEmissions() { return wasteEmissions; }
    public void setWasteEmissions(Double wasteEmissions) {
        this.wasteEmissions = wasteEmissions;
    }

    public String getClassificationLevel() { return classificationLevel; }
    public void setClassificationLevel(String classificationLevel) {
        this.classificationLevel = classificationLevel;
    }

    public List<String> getRecommendations() { return recommendations; }
    public void setRecommendations(List<String> recommendations) {
        this.recommendations = recommendations;
    }

    public LocalDateTime getReportDate() { return reportDate; }
    public void setReportDate(LocalDateTime reportDate) {
        this.reportDate = reportDate;
    }
}
