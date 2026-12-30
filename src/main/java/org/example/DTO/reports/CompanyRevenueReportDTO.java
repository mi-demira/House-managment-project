package org.example.DTO.reports;

import lombok.Value;

import java.math.BigDecimal;

@Value
//за справки за общ приход на компания, така че да може да се сортират
//връщане на списък за сортиране
public class CompanyRevenueReportDTO {
    Long companyId;
    String companyName;
    BigDecimal totalRevenue;
}
