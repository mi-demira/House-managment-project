package org.example.Entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor


@Entity
@Table(name="Apartament")
public class Apartament {

    /*PK, mysql autoincrement*/
    @Id
    @Column(name="idA")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    /*FK, many apartments in one building*/
    @ManyToOne
    @JoinColumn(name="Building_complex_idB")
    private BuildingComplex building;

    @Column(name="floor")
    private Integer floor;

    @Column(name="number")
    private Integer numberOfA;

    @Column(name="area",precision = 10, scale = 2)
    private BigDecimal area;

    /*one apartament - many owners, one owner - many apartaments
    * Owning side - управлява записа на връзката, таблицата и достъп до Owner entity*/
    @ManyToMany
    @JoinTable(
            /*name table in the middle*/
            name = "Apartament_has_Owner",
            /*column from apartament fk*/
            joinColumns = @JoinColumn(name = "Apartament_idA"),
            /*column from owner in the middle table - Apartament has owner*/
            inverseJoinColumns = @JoinColumn(name = "Owner_idO")
    )
    /*for stroing the owners of apartament*/
    private List<Owner> owners = new ArrayList<>();



}
