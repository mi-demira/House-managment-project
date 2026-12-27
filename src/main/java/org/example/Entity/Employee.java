package org.example.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

@Entity
@Table(name="Employee")
public class Employee {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    @Column(name="idE")
    private long id;

    @Column(name="numB")
    private Integer numBuildings;

    @Column(name="name", length = 45)
    private String name;

    @Column(name="phoneNumber", length = 30)
    private String phoneNumber;

    /*primary key from Company, many employees belong to one company */
    @ManyToOne
    @JoinColumn(name="Company_idC")
    private Company company;
}
