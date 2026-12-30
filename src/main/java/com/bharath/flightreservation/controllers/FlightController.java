package com.bharath.flightreservation.controllers;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.bharath.flightreservation.entities.Flight;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.bharath.flightreservation.repos.FlightRepository;


@Controller
public class FlightController {
	
    private FlightRepository flightRepository;


	public FlightController(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

	@GetMapping("/findFlights")
	public String displayFindFlight() {
		return "findFlights";
	}

	  @PostMapping("findFlights")
    public String findFlights(
            @RequestParam("from") String from,
            @RequestParam("to") String to,
            @RequestParam("departureDate") @DateTimeFormat(pattern = "dd-MM-yyyy") LocalDate departureDate,
            Model model) {
				System.out.println("Searching for flights from " + from + " to " + to + " on " + departureDate);
        List<Flight> flights =
                flightRepository.findFlights(from, to, departureDate);

        model.addAttribute("flights", flights);
        return "displayFlights";
    }
}
