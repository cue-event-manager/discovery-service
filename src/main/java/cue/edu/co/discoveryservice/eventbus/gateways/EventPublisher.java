package cue.edu.co.discoveryservice.eventbus.gateways;

import cue.edu.co.discoveryservice.eventbus.models.Event;

public interface EventPublisher {
    void publish(Event event);
}
