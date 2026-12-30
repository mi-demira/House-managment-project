package org.example.DTO.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

//създаване на resident
public class ResidentRequestDTO {

    //idR mysql generated automatically

    @NotBlank(message="Name required")
    private String name;

    @NotNull(message="Age required!")
    @Positive(message="Age should be a positive number")
    private Integer age;

    @NotNull(message="Apartament id required")
    @Positive
    private Long apartamentID;

    @NotNull
    private Boolean useElevator;
}
