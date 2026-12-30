package org.example.DTO.response;


import lombok.Value;

//информация за служител - immutable
@Value
public class EmployeeResponseDTO {
    Long id;
    Integer numBuildings;
    String name;
    String phoneNumber;
    Long companyId;
}
