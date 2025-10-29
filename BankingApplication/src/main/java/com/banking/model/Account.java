package com.example.banking.model;


import lombok.*;


import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;


@Entity
@Table(name = "accounts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private String ownerName;


    @Column(nullable = false)
    private String accountType; // e.g., SAVINGS, CURRENT


    @Column(nullable = false)
    private BigDecimal balance;


    @Column(nullable = false)
    private LocalDateTime createdAt;
}