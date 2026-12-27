package org.example.Entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor

@Entity
@Table(name="Owner")
public class Owner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idO")
    private long id;

    @Column(name="name", length = 45)
    private String name;

    @Column(name="phoneNumber", length = 30)
    private  String phoneNumber;

    @Column(name="email", length = 45)
    private String email;


/*FK for Apartament_Has_Owners*/
    /*making the connection Bidirectional - we can search both for the owners of a certain appartment
    * and the appartaments of a certain owner
    * Inverse side - може да достъпва другото entity  */
    @ManyToMany(mappedBy = "owners")
    private List<Apartament> apartaments = new ArrayList<>();
}
