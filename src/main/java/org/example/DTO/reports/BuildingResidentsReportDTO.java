package org.example.DTO.reports;

import lombok.Value;
import org.example.DTO.response.ResidentResponseDTO;

import java.util.List;

@Value
//справка на живущите в сградата
public class BuildingResidentsReportDTO {
    Long buildingId;
    String buildingAddress;
    Integer residentsCount;
    //лист за запазване на живущите
    List<ResidentResponseDTO> residents;

    //override конструктор със всички параметри, за да присвойм списъка
    //чрез copyOf, създава нов списък, промените в service layer не променят оригиналният списък
    public BuildingResidentsReportDTO(
            Long buildingId,
            String buildingAddress,
            Integer residentsCount,
            List<ResidentResponseDTO> residents) {

        this.buildingId = buildingId;
        this.buildingAddress = buildingAddress;
        this.residents = List.copyOf(residents);
        this.residentsCount = residentsCount;
    }
}
