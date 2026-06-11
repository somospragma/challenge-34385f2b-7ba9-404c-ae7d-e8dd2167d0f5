package com.fintech.eventprocessing.service;

import com.fintech.eventprocessing.model.Event;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class EventService {
    public Flux<Event> processEvents(Flux<Event> events) {
        return events.filter(event -> event.getType().equals("payment"))
                    .map(event -> {
                         event.setProcessed(true);
                         return event;
                     })
                    .doOnError(throwable -> System.out.println("Error processing event: " + throwable.getMessage()));
    }
}