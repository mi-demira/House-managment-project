package org.example.DTO.request;


import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@Setter
@Getter
@NoArgsConstructor

//създаване на сграда
public class BuildingComplexRequestDTO {

    //без idB, генерирано автоматично от mysql

    //не позволяваме отицателни ст-ст
    @Positive(message = "Number of apartments must be positive")
    private Integer numApartments;

    //трябва да знаем дали се true,false
    @NotNull(message = "Elevator information is required")
    private Boolean elevator;

    //връзка с employee, не пренасяме цял обект, само id
    @NotNull(message = "Employee ID is required")
    private Long employeeId;

    //проверка за отрицателни числа + да е вкарана информация
    @NotNull(message = "Area fee is required")
    @DecimalMin(value = "0.00", message = "Area fee cannot be negative")
    private BigDecimal feeArea;

    //проверка да има такса + отицателна сума
    @NotNull(message = "Pet fee is required")
    @DecimalMin(value = "0.00", message = "Pet fee cannot be negative")
    private BigDecimal feePet;

    //проверка да има такса + отицателна сума
    @NotNull(message = "Additional fee for residents over 7 is required")
    @DecimalMin(value = "0.00", message = "Additional fee cannot be negative")
    private BigDecimal feeOverAge;
}
