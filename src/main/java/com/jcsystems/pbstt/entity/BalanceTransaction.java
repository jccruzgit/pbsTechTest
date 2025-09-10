package com.jcsystems.pbstt.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "BALANCE_TRANSACTIONS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BalanceTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "CREATEDDATE")
    private LocalDateTime createdDate;

    @Column(name = "AMOUNT")
    private BigDecimal amount;

    @ManyToOne
    @JoinColumn(name = "CLIENT")
    private Client client;

    @ManyToOne
    @JoinColumn(name = "ACCOUNT")
    private Balance account;
}
