package com.jcsystems.pbstt.events;

import com.jcsystems.pbstt.dto.TransactionMessage;
import lombok.Getter;
import org.springframework.context.ApplicationEvent;

@Getter
public class TransactionCreatedEvent extends ApplicationEvent {
    private final TransactionMessage message;
    public TransactionCreatedEvent(Object source, TransactionMessage message) {
        super(source);
        this.message = message;
    }

}
