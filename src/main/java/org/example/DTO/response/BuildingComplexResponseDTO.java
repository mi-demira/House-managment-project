package org.example.DTO.response;


import lombok.Value;

import java.math.BigDecimal;

//immutable - не може да се променя в други layers
@Value
public class BuildingComplexResponseDTO {

    Long id;
    Integer floors;
    String address;
    Integer numApartments;
    Boolean elevator;
    Long employeeId;
    BigDecimal feeArea;
    BigDecimal feePet;
    BigDecimal feeOverAge;
}
