package org.example.DTO.request;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

//автоматично генерирани конструктори и getter/setter
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
//обект ползва се когато потребителя подава информация за създаване или редактиране
public class CompanyRequestDTO {


    //информация която потребителя ще въвежда
    //полето не може да е празнен стринг, интервал или null
    @NotBlank(message = "Company name is required")
    private String name;

    private String phoneNumber;

    //анотация за проверка дали е валиден мейл и съобщение ако не е
    @Email(message = "Invalid email format")
    private String email;
}
