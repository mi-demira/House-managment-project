package org.example.DTO.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

//създаване на апартамент
public class ApartamentRequestDTO {
    //idA - mysql generation

    //връзка с BuildingComplex, не пренасяме цял обект, само id
    @NotNull(message = "Employee ID is required")
    private Long buildingComplexId;

    @NotNull(message="Apartament should be on a floor")
    private Integer floor;

    @Positive
    @NotNull(message="Apartament should have a number")
    private Integer number;

    @NotNull(message="Apartment should have area!")
    @DecimalMin(value = "0.00", message = "Area cannot be negative")
    private BigDecimal area;

}
