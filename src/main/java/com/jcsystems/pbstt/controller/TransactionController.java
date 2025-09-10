package com.jcsystems.pbstt.controller;

import com.jcsystems.pbstt.dto.TransactionRequest;
import com.jcsystems.pbstt.dto.TransactionResponse;
import com.jcsystems.pbstt.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/transaction")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    public ResponseEntity<TransactionResponse> processTransaction(@RequestBody TransactionRequest request){
        try{
            String result = transactionService.processTransaction(
                    request.getClientId(),
                    request.getAccountNumber(),
                    request.getAmount()
            );

            return ResponseEntity.ok(new TransactionResponse("00", result)); // "00" = éxito
        }catch (Exception e){
            return ResponseEntity.badRequest().body(new TransactionResponse("99", "Error: " + e.getMessage()));
        }

    }
}
