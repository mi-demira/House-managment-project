package org.example.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Audited;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor

@Entity
@Table(name="MonthlyPayment")
public class MonthlyPayment {

    /*PK*/
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="idMP")
    private long id;

    /*FK - one apartament, many monthly payments*/
    @ManyToOne
    @JoinColumn(name="Apartament_idA")
    private Apartament apartament;

    /*date and hour of creation*/
    @Column(name="createdAt")
    private LocalDateTime createdAt;

    /*only date*/
    @Column(name="feeMonth")
    private LocalDate month;

    @Column(name="unpaid", precision = 10, scale = 2)
    private BigDecimal unpaid;
}
