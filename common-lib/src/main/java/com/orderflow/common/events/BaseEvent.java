package com.orderflow.common.events;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public abstract class BaseEvent {

    private UUID eventId;
    private Instant createdAt;

    public BaseEvent(UUID eventId) {
        this.eventId = eventId;
        this.createdAt = Instant.now();
    }
}