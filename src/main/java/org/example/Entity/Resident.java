package org.example.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor

@Entity
@Table(name="resident")
public class Resident {

    /*PK, autoincrement*/
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="idR")
    private long id;

    @Column(name="name", length = 45)
    private String name;

    @Column(name="age")
    private Integer age;

    /*FK from apartament, in one apartament - many residents*/
    @ManyToOne
    @JoinColumn(name="Apartament_idA")
    private Apartament apartament;

    @Column(name="useElevator")
    private Boolean useElevator;


}
