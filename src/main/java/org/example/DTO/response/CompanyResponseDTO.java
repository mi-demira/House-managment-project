package org.example.DTO.response;

import lombok.Value;


//immutable, след като service създаде отговора, другите layers могат само да четат, без да променят
//генерира getters, прави полетата privatefinal, tostring, allargsconstructor, equals() i hash()
@Value
public class CompanyResponseDTO {
        //полета
        Long id;
        String name;
        String phoneNumber;
        String email;

}
