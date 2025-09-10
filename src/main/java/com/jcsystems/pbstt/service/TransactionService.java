package com.jcsystems.pbstt.service;

import com.jcsystems.pbstt.dao.BalanceRepository;
import com.jcsystems.pbstt.dao.BalanceTransactionRepository;
import com.jcsystems.pbstt.dao.ClientRepository;
import com.jcsystems.pbstt.dto.TransactionMessage;
import com.jcsystems.pbstt.entity.Balance;
import com.jcsystems.pbstt.entity.BalanceTransaction;
import com.jcsystems.pbstt.entity.Client;
import com.jcsystems.pbstt.events.TransactionCreatedEvent;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final ClientRepository clientRepository;
    private final BalanceRepository balanceRepository;
    private final BalanceTransactionRepository transactionRepository;
    private final ApplicationEventPublisher eventPublisher;

    @Transactional
    public String processTransaction(Long clientId, String accountNumber, BigDecimal amount){
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado"));

        // Crear cuenta si no existe
        Balance balance = balanceRepository.findByAccount(accountNumber)
                .orElseGet(() -> balanceRepository.save(
                        new Balance(null, LocalDateTime.now(), accountNumber, BigDecimal.ZERO, client)
                ));

        // Aplicar movimiento
        balance.setBalance(balance.getBalance().add(amount));
        balanceRepository.save(balance);

        // Registrar transacción
        BalanceTransaction tx = new BalanceTransaction();
        tx.setCreatedDate(LocalDateTime.now());
        tx.setAmount(amount);
        tx.setClient(client);
        tx.setAccount(balance);
        transactionRepository.save(tx);

        // Preparar mensaje para publicación asíncrona
        TransactionMessage message = TransactionMessage.builder()
                .transactionId(tx.getId())
                .clientId(client.getId())
                .accountNumber(balance.getAccount())
                .amount(amount)
                .newBalance(balance.getBalance())
                .createdDate(tx.getCreatedDate())
                .status("OK")
                .description("Movimiento aplicado correctamente")
                .build();

        // Disparar evento; el listener publicará AFTER_COMMIT
        eventPublisher.publishEvent(new TransactionCreatedEvent(this, message));

        // Respuesta corta inmediata
        return "Transacción recibida";
    }
}
