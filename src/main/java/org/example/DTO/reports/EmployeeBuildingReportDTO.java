package org.example.DTO.reports;

import lombok.Value;
import org.example.DTO.response.BuildingComplexResponseDTO;

import java.util.List;

//imutable - връщаме резултат - справка
//ще ползваме за сортиране на служителите по брой обслужвани сгради и име
//справка за обслужваните сгради от всеки служител
@Value
public class EmployeeBuildingReportDTO {
    Long employeeId;
    String employeeName;
    Integer buildingsCount;
    //списък със сградите
    List<BuildingComplexResponseDTO> buildings;

    //override конструктор със всички параметри, за да присвойм списъка
    //чрез copyOf, създава нов списък, промените в service layer не променят оригиналният списък
    public EmployeeBuildingReportDTO(
            Long employeeId,
            String employeeName,
            Integer buildingsCount,
            List<BuildingComplexResponseDTO> buildings) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.buildingsCount = buildingsCount;
        this.buildings = List.copyOf(buildings);
    }
}
