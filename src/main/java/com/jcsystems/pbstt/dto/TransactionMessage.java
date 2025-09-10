package com.jcsystems.pbstt.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionMessage {

    private Long transactionId;
    private Long clientId;
    private String accountNumber;
    private BigDecimal amount;
    private BigDecimal newBalance;
    private LocalDateTime createdDate;
    private String status;     // OK / ERROR
    private String description; // texto legible
}
