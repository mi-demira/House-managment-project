package org.example.DTO.request;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

//създаване и редактиране на служител

public class EmployeeRequestDTO {

    //при създаване ide се генерира автоматично
    //не трябва да се подава numBuildings ръчно, изчислява се в service
    @NotBlank(message = "Employee name is required")
    private String name;

    private String phoneNumber;

    //всеки служител принадлежи към компания, вместо да подаваме цялото entity обект, подаваме id на company
    @NotNull(message = "Company ID is required")
    private Long companyId;
}
