package org.example.DTO.reports;

import lombok.Value;

@Value
//за сортиране на живущи в конкретна сграда по име и години
public class ResidentSortingReportDTO {
    Long residentId;
    String residentName;
    Integer age;
    Long apartmentId;
    Long buildingId;
    String buildingAddress;
}
