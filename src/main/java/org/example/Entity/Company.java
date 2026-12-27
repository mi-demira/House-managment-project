package org.example.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name="Company")
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idC")
    private long id;

    @Column(name="name", length=100)
    private String name;

    @Column(name="phoneNumber",length = 30)
    private String phoneNumber;

    @Column(name="email", length = 100)
    private String email;
}
