package cue.edu.co.discoveryservice.eventbus.builders;

import cue.edu.co.discoveryservice.eventbus.models.Event;

import java.time.LocalDateTime;
import java.util.UUID;

public class DomainEventBuilder {

    public static Event build(String type, Object payload) {
        return Event.builder()
                .id(UUID.randomUUID().toString())
                .type(type)
                .payload(payload)
                .occurredAt(LocalDateTime.now())
                .build();
    }
}
