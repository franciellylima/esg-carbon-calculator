package com.esg.carbon.service;

import com.esg.carbon.dto.CompanyDataDTO;
import com.esg.carbon.dto.CarbonReportDTO;
import com.esg.carbon.model.Company;
import com.esg.carbon.model.CarbonReport;
import com.esg.carbon.repository.CompanyRepository;
import com.esg.carbon.repository.CarbonReportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class CarbonCalculatorService {

    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private CarbonReportRepository reportRepository;

    // Fatores de emissão médios (kgCO2 por unidade)
    private static final double ELECTRICITY_FACTOR = 0.0817; // kWh
    private static final double GASOLINE_FACTOR = 2.28; // litro
    private static final double WASTE_FACTOR = 0.94; // kg

    public CarbonReportDTO calculateCarbonFootprint(CompanyDataDTO data) {
        // Salva ou atualiza a empresa
        Company company = companyRepository.findByCnpj(data.getCnpj())
                .orElse(new Company());
        company.setName(data.getCompanyName());
        company.setCnpj(data.getCnpj());
        company.setSector(data.getSector());
        company.setEmployees(data.getEmployees());
        company = companyRepository.save(company);

        // Calcula emissões anuais
        double electricityEmissions = (data.getElectricityConsumption() * ELECTRICITY_FACTOR * 12) / 1000;
        double fuelEmissions = (data.getFuelConsumption() * GASOLINE_FACTOR * 12) / 1000;
        double wasteEmissions = (data.getWasteGenerated() * WASTE_FACTOR * 12) / 1000;
        double totalEmissions = electricityEmissions + fuelEmissions + wasteEmissions;

        // Salva o relatório
        CarbonReport reportEntity = new CarbonReport();
        reportEntity.setCompany(company);
        reportEntity.setElectricityConsumption(data.getElectricityConsumption());
        reportEntity.setFuelConsumption(data.getFuelConsumption());
        reportEntity.setWasteGenerated(data.getWasteGenerated());
        reportEntity.setTotalEmissions(totalEmissions);

        String recommendations = String.join("; ", generateRecommendations(
                electricityEmissions, fuelEmissions, wasteEmissions));
        reportEntity.setRecommendations(recommendations);
        reportRepository.save(reportEntity);

        // Monta o retorno (DTO)
        CarbonReportDTO report = new CarbonReportDTO();
        report.setCompanyName(data.getCompanyName());
        report.setCnpj(data.getCnpj());
        report.setElectricityEmissions(round(electricityEmissions));
        report.setFuelEmissions(round(fuelEmissions));
        report.setWasteEmissions(round(wasteEmissions));
        report.setTotalEmissions(round(totalEmissions));
        report.setClassificationLevel(classifyEmissionLevel(totalEmissions, data.getEmployees()));
        report.setRecommendations(generateRecommendations(electricityEmissions, fuelEmissions, wasteEmissions));
        report.setReportDate(LocalDateTime.now());

        return report;
    }

    // Classificação de emissões
    private String classifyEmissionLevel(double emissions, Integer employees) {
        if (employees == null || employees == 0) return "N/A";
        double perEmployee = emissions / employees;

        if (perEmployee < 1.0) return "A - Excelente";
        if (perEmployee < 2.5) return "B - Bom";
        if (perEmployee < 4.0) return "C - Regular";
        return "D - Precisa Melhorar";
    }

    // Recomendações automáticas
    private List<String> generateRecommendations(double electricity, double fuel, double waste) {
        List<String> rec = new ArrayList<>();

        if (electricity > fuel && electricity > waste) {
            rec.add("[ENERGIA] Principal fonte de emissões");
            rec.add("Adote energia solar ou eólica para reduzir consumo elétrico");
            rec.add("Substitua equipamentos por versões de alta eficiência");
        } else if (fuel > electricity && fuel > waste) {
            rec.add("[COMBUSTÍVEL] Principal fonte de emissões");
            rec.add("Avalie frota híbrida ou elétrica");
            rec.add("Implemente programa de carona solidária ou logística verde");
        } else {
            rec.add("[RESÍDUOS] Principal fonte de emissões");
            rec.add("Implemente reciclagem e compostagem");
            rec.add("Reduza materiais descartáveis e promova reuso");
        }

        rec.add("[META] Reduzir emissões em 20% ao ano");
        rec.add("[COMPENSAÇÃO] Avaliar compra de créditos de carbono");
        return rec;
    }

    //  Busca relatórios de uma empresa
    public List<CarbonReport> getCompanyReports(String cnpj) {
        Company company = companyRepository.findByCnpj(cnpj)
                .orElseThrow(() -> new RuntimeException("Empresa não encontrada"));
        return reportRepository.findByCompanyId(company.getId());
    }

    // Arredondamento auxiliar
    private Double round(Double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
