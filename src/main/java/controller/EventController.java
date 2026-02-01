package com.example.eventapi.controller;

import com.example.eventapi.model.Event;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EventController {

    @GetMapping("/events")
    public List<Event> getEvents() {
        return List.of(
                new Event(1L, "Conference", "Astana"),
                new Event(2L, "Workshop", "Almaty")
        );
    }
}
