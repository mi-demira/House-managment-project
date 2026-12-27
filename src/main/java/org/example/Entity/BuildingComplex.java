package org.example.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/*from lombok dependancy - generating automaticaly*/
@Getter
@Setter
@NoArgsConstructor
/*class is a table in the DB and the table*/
@Entity
@Table(name = "Building_complex")
public class BuildingComplex {

    /*FK with autoincrement. MYSQL autoincrement, original name of column - idB*/
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idB")
    private Long id;

    @Column(name="floors")
    private Integer floors;

    @Column(name="address", length = 100)
    private String address;

    @Column(name="numApartaments")
    private Integer apartamentNum;

    @Column(name="elevator")
    private Boolean elevator;

    @Column(name="feeArea", precision = 10, scale = 2)
    private BigDecimal feeArea;

    @Column(name="feePet", precision = 10, scale = 2)
    private BigDecimal feePet;

    @Column(name="feeOverAge", precision = 10, scale = 2)
    private BigDecimal feeOverAge;

    /*PK, many building for 1 employee */
    @ManyToOne
    @JoinColumn(name="Employee_idE")
    private Employee employee;



}
