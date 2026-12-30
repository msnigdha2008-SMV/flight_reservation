package com.bharath.flightreservation.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import com.bharath.flightreservation.entities.Flight;
import com.bharath.flightreservation.repos.FlightRepository;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.bharath.flightreservation.dto.ReservationRequest;
import com.bharath.flightreservation.services.ReservationService;


@Controller
public class ReservationController {

    private final FlightRepository flightRepository;

    @Autowired
    private ReservationService reservationService;

    public ReservationController(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    @GetMapping("/showCompleteReservation")
    public String showCompleteReservation(@RequestParam("flightId") Long flightId, Model model) {
        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Flight not found"));

        model.addAttribute("flight", flight);
        return "completeReservation";
    }

    @PostMapping("/completeReservation")
    public String completeReservation(ReservationRequest request, Model model) {
        try {
            reservationService.bookFlight(request);
            model.addAttribute("msg", "Reservation created successfully!");
            return "reservationConfirmation";
        } catch (Exception e) {
            model.addAttribute("error", "Error creating reservation: " + e.getMessage());
            return "completeReservation";
        }
    }
}
