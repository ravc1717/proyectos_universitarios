package com.trips.service;

import com.trips.model.Trip;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TripServiceImpl implements TripService {

    private final List<Trip> trips = new ArrayList<>();
    private Long idCounter = 1L;

    @Override
    public List<Trip> findAll() {
        return trips;
    }

    @Override
    public Trip findById(Long id) {
        return trips.stream()
                .filter(trip -> trip.getId() != null && trip.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Trip save(Trip trip) {
        if (trip.getId() == null) {
            trip.setId(idCounter++);
            trips.add(trip);
        } else {
            deleteById(trip.getId());
            trips.add(trip);
        }
        return trip;
    }

    @Override
    public void deleteById(Long id) {
        trips.removeIf(trip -> trip.getId() != null && trip.getId().equals(id));
    }
}