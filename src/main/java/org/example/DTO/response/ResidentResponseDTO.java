package org.example.DTO.response;

import lombok.Value;

@Value
public class ResidentResponseDTO {
    //private final
    Long idR;
    String name;
    Integer age;
    Long apartamentId;
    Boolean useElevator;
}
