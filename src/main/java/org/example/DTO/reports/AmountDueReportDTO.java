package org.example.DTO.reports;

import lombok.Value;

import java.math.BigDecimal;

@Value
//Справка за сумите които трябва да се платят, с информация за компания, служител и сграда
//може да се ползва за цяла компания, цяла сграда и конкретен служител
public class AmountDueReportDTO {

    Long companyId;
    String companyName;
    Long buildingId;
    String buildingAddress;
    Long employeeId;
    String employeeName;
    //обща дължима сума
    BigDecimal totalDue;
    //обща неплатена сума
    BigDecimal totalUnpaid;
}
