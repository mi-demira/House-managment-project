package org.example.DTO.response;

import lombok.Value;

//при съзадаване на връзката, няма ка в друг layer да се коригира, при reassingment, просто се създава друг обект
@Value
public class AssingBuildingResponseDTO {
    //инфо сграда
    Long buildingId;
    String buildingAddress;
    //инфо служител
    Long employeeId;
    String employeeName;
}
