package com.jcsystems.pbstt.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionRequest {

    private Long clientId;
    private String accountNumber;
    private BigDecimal amount; //posivito = crédito, negativo = débito
}
