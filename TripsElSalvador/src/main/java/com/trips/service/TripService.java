package com.trips.service;

import com.trips.model.Trip;
import java.util.List;

public interface TripService {

    List<Trip> findAll();

    Trip findById(Long id);

    Trip save(Trip trip);

    void deleteById(Long id);
}