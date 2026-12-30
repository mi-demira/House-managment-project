package org.example.DTO.reports;

import lombok.Value;

import java.math.BigDecimal;

@Value
//за справки за вече платените суми, чрез заявки може да видим за платените суми към:
//служител, компания и сграда
public class AmountPaidReportDTO {
    Long companyId;
    String companyName;
    Long buildingId;
    String buildingAddress;
    Long employeeId;
    String employeeName;
    BigDecimal totalPaid;
}
