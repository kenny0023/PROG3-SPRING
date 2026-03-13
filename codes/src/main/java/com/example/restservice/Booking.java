package com.example.restservice;

import lombok.Data;

import java.time.LocalDate;

@Data
public class Booking {
    private String nomClient;
    private String telephone;
    private String email;
    private int numeroChambre;
    private String descriptionChambre;
    private LocalDate dateReservation;
}