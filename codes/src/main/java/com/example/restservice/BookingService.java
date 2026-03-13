package com.example.restservice;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class BookingService {

    private final List<Booking> reservations = new ArrayList<>();
    private final ConcurrentHashMap<String, Boolean> occupe = new ConcurrentHashMap<>();

    public List<Booking> getToutes() {
        return new ArrayList<>(reservations);
    }

    public Booking ajouter(BookingRequest req) {

        String cle = req.getNumeroChambre() + "-" + req.getDateReservation();

        if (occupe.containsKey(cle)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Chambre " + req.getNumeroChambre() + " déjà réservée le " + req.getDateReservation()
            );
        }

        Booking b = new Booking();
        b.setNomClient(req.getNomClient());
        b.setTelephone(req.getTelephone());
        b.setEmail(req.getEmail());
        b.setNumeroChambre(req.getNumeroChambre());
        b.setDescriptionChambre(req.getDescriptionChambre());
        b.setDateReservation(req.getDateReservation());

        reservations.add(b);
        occupe.put(cle, true);

        return b;
    }
}
