package com.jcsystems.pbstt.events;

import com.jcsystems.pbstt.messaging.TransactionPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class TransactionCreatedListener {

    private final TransactionPublisher transactionPublisher;

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onAfterCommit(TransactionCreatedEvent event) {
        transactionPublisher.publish(event.getMessage());
    }
}
