package com.esg.carbon.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CompanyDataDTO {

    @NotNull(message = "Nome da empresa é obrigatório")
    private String companyName;

    @NotNull(message = "CNPJ é obrigatório")
    private String cnpj;

    private String sector;

    @Positive(message = "Número de funcionários deve ser positivo")
    private Integer employees;

    @NotNull(message = "Consumo de eletricidade é obrigatório")
    @Positive(message = "Consumo de eletricidade deve ser positivo")
    private Double electricityConsumption;

    @NotNull(message = "Consumo de combustível é obrigatório")
    @Positive(message = "Consumo de combustível deve ser positivo")
    private Double fuelConsumption;

    @NotNull(message = "Geração de resíduos é obrigatória")
    @Positive(message = "Geração de resíduos deve ser positiva")
    private Double wasteGenerated;

    // Getters e Setters
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }

    public String getSector() { return sector; }
    public void setSector(String sector) { this.sector = sector; }

    public Integer getEmployees() { return employees; }
    public void setEmployees(Integer employees) { this.employees = employees; }

    public Double getElectricityConsumption() { return electricityConsumption; }
    public void setElectricityConsumption(Double electricityConsumption) {
        this.electricityConsumption = electricityConsumption;
    }

    public Double getFuelConsumption() { return fuelConsumption; }
    public void setFuelConsumption(Double fuelConsumption) {
        this.fuelConsumption = fuelConsumption;
    }

    public Double getWasteGenerated() { return wasteGenerated; }
    public void setWasteGenerated(Double wasteGenerated) {
        this.wasteGenerated = wasteGenerated;
    }
}
