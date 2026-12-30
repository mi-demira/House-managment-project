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

//създаване на връзка между owner и apartament чрез подаване на апартамент id и owner id
//само за връзка между 2 съществуващи обекта
public class OwnerHasApartamentRequestDTO {

    @NotNull(message = "Owner ID is required")
    @Positive(message = "Owner ID must be positive")
    private Long ownerId;

    @NotNull(message = "Apartment ID is required")
    @Positive(message = "Apartment ID must be positive")
    private Long apartmentId;

}
