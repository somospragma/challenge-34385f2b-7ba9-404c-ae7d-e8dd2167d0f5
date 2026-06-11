package com.fintech.eventprocessing.controller;

import com.fintech.eventprocessing.model.Event;
import com.fintech.eventprocessing.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/events")
public class EventController {
    private final EventService eventService;

    @Autowired
    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Flux<Event> processEvents(@RequestBody Flux<Event> events) {
        return eventService.processEvents(events);
    }
}