package org.example.DTO.response;


import lombok.Value;

import java.math.BigDecimal;
import java.time.LocalDateTime;

//imutable
@Value
public class PaidSumResponseDTO {

    Long id;
    Long employeeId;
    BigDecimal paid;
    LocalDateTime dateOfPayment;
    Long monthlyPaymentId;
}
