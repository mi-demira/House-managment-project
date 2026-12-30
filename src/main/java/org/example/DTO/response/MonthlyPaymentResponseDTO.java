package org.example.DTO.response;

import lombok.Value;

import java.math.BigDecimal;
import java.time.LocalDateTime;

//imutable
@Value
public class MonthlyPaymentResponseDTO {
    Long id;
    Long apartmentId;
    LocalDateTime createdAt;
    BigDecimal feeMonth;
    BigDecimal unpaid;
}
