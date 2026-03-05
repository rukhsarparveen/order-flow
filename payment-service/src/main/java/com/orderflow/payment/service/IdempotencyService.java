package com.orderflow.payment.service;

import com.orderflow.payment.model.ProcessedEvent;
import com.orderflow.payment.repository.ProcessedEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class IdempotencyService {

    private final ProcessedEventRepository repository;

    @Transactional
    public boolean isDuplicate(UUID eventId) {

        if (repository.existsById(eventId)) {
            return true;
        }

        repository.save(new ProcessedEvent(eventId, Instant.now()));
        return false;
    }
}