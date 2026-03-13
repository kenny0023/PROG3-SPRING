package com.example.restservice;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class BookingRequest {
    @NotBlank
    private String nomClient;

    @NotBlank
    private String telephone;

    @NotBlank
    @Email
    private String email;

    @Min(1)
    @Max(9)
    private int numeroChambre;

    @NotBlank
    private String descriptionChambre;

    @NotNull
    @FutureOrPresent
    private LocalDate dateReservation;
}
