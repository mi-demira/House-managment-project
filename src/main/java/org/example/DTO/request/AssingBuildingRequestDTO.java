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

//пренасочване на сграда към служител (ще се ползва когато някои напусне, или има нова сграда)
//само връзка между съществуващи обекти
public class AssingBuildingRequestDTO {
    @NotNull(message = "Building ID is required")
    @Positive(message = "Building ID must be positive")
    private Long buildingId;

    @NotNull(message = "Employee ID is required")
    @Positive(message = "Employee ID must be positive")
    private Long employeeId;
}

