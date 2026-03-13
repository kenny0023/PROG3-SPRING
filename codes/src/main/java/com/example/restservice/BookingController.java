package com.example.restservice;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/booking")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Booking>> lister() {
        return ResponseEntity.ok(service.getToutes());
    }

    @PostMapping
    public ResponseEntity<Booking> creer(@Valid @RequestBody BookingRequest req) {
        Booking cree = service.ajouter(req);
        return ResponseEntity.ok(cree);
    }
}
