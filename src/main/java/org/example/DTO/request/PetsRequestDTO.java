package org.example.DTO.request;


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

//създаване pet
public class PetsRequestDTO {

    //automatic idP mysql generation

    @NotNull(message="Apartament id needed")
    @Positive
    private Long apartamentId;

    @NotNull
    private Boolean commonArea;


}
