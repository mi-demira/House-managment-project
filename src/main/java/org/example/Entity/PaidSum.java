package org.example.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor

@Entity
@Table(name="PaidSum")
public class PaidSum {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idPS")
    private long id;

    /*FK, the table is made from m:n between employee and monthly fee tables*/
    @ManyToOne
    @JoinColumn(name = "Employee_idE")
    private Employee employee;

    @ManyToOne
    @JoinColumn(name = "Monthly_fee_idMF")
    private MonthlyPayment monthlyFee;

    @Column(name="paid",precision = 10, scale = 2)
    private BigDecimal paidAmount;

    @Column(name="dateOfPayment")
    private LocalDateTime dateOfPayment;
}
