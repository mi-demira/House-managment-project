package org.example.DTO.response;

import lombok.Value;

//imutable - не може да се промени private final полета
@Value
public class OwnerResponseDTO {

    //връщаме и id, трябва да знаем точно кой разглеждаме
    Long id;
    String name;
    String phoneNumber;
    String email;
}

