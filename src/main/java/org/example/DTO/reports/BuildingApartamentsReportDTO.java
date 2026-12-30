package org.example.DTO.reports;

import lombok.Value;
import org.example.DTO.response.ApartamentResponseDTO;

import java.util.List;

@Value
//справка колко апартамента има в определена сграда
public class BuildingApartamentsReportDTO {
    Long buildingId;
    String buildingAddress;
    Integer apartmentsCount;
    //лист с апартаментите
    List<ApartamentResponseDTO> apartments;

    //override конструктор със всички параметри, за да присвойм списъка
    //чрез copyOf, създава нов списък, промените в service layer не променят оригиналният списък
    public BuildingApartamentsReportDTO(
            Long buildingId,
            String buildingAddress,
            Integer apartmentsCount,
            List<ApartamentResponseDTO> apartments) {

        this.buildingId = buildingId;
        this.buildingAddress = buildingAddress;
        this.apartmentsCount = apartmentsCount;
        this.apartments = List.copyOf(apartments);
    }
}
