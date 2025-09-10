package com.jcsystems.pbstt.web.bean;

import com.jcsystems.pbstt.service.TransactionService;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

@Named
@ViewScoped
public class TransactionBean implements Serializable {
    public enum Operation { CREDITO, DEBITO }

    @Inject
    private TransactionService transactionService;

    @Getter
    @Setter
    private Operation operation = Operation.CREDITO;

    @Getter @Setter
    private Long clientId;

    @Getter @Setter
    private String accountNumber;

    @Getter @Setter
    private BigDecimal amount;

    @Getter
    private String lastMessage;

    public void submit() {
        try {
            if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("El monto debe ser mayor que 0");
            }

            BigDecimal signed = operation == Operation.DEBITO
                    ? amount.negate()
                    : amount;

            String msg = transactionService.processTransaction(clientId, accountNumber, signed);
            lastMessage = msg; // “Transacción recibida”
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "OK", msg));
        } catch (Exception ex) {
            lastMessage = "Error: " + ex.getMessage();
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", ex.getMessage()));
        }
    }
}
