package org.example.Entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

@Entity
@Table(name="Pets")
public class Pets {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="idP")
    private long id;

    @ManyToOne
    @JoinColumn(name="Apartament_idA")
    private Apartament apartament;

    @Column(name="area")
    private Boolean useArea;


}
