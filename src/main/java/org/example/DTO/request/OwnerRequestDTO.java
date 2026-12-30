package org.example.DTO.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

//създаване на owner
public class OwnerRequestDTO {
//idO, автоматично от mysql

    @NotBlank(message = "Owner name is required")
    private String name;

    private String phoneNumber;

    //проверка дали подаденото е email
    @Email(message = "Invalid email format")
    private String email;
}
