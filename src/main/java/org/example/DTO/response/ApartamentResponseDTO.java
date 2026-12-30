package org.example.DTO.response;


import lombok.Value;

import java.math.BigDecimal;

//immutable - не може да се променя след запис, private final полета от @Value
@Value
public class ApartamentResponseDTO {
    Long id;
    Long buildingComplexId;
    Integer floors;
    Integer number;
    BigDecimal area;

}
