package org.example.DTO.reports;

import lombok.Value;

import java.math.BigDecimal;
import java.time.LocalDateTime;

//полезен при запис на заплащане във файл, вместо да извличаме информацията от няколко entity класове
@Value
public class PaymentFileReportDTO {
    String companyName;
    String employeeName;
    String buildingAddress;
    String apartmentNumber;
    BigDecimal paid;
    LocalDateTime dateOfPayment;
}
