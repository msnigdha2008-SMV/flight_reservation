package com.bharath.flightreservation.repos;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.bharath.flightreservation.entities.Flight;

public interface FlightRepository extends JpaRepository<Flight, Long> {
    
    @Query("SELECT f FROM Flight f WHERE f.departureCity = :from " +
       "AND f.arrivalCity = :to AND f.dateOfDeparture = :departureDate")
    List<Flight> findFlights(
        @Param(value = "from")
                String from, @Param(value = "to")
                        String to, @Param(value = "departureDate")
                                LocalDate departureDate);
}
