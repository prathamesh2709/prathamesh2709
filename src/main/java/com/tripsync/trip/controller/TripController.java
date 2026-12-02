package com.tripsync.trip.controller;

import com.tripsync.trip.dto.CreateTripRequest;
import com.tripsync.trip.dto.TripResponse;
import com.tripsync.trip.dto.UpdateTripRequest;
import com.tripsync.trip.service.TripService;
import com.tripsync.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/trips")
public class TripController {
    private final TripService tripService;
    private final UserService userService;

    @PostMapping
    public ResponseEntity<TripResponse> createTrip(@Valid @RequestBody CreateTripRequest request, Authentication authentication)
    {
        TripResponse response = tripService.createTrip(authentication.getName(),request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<TripResponse>> getMyTrips(Authentication authentication)
    {
        return ResponseEntity.ok(tripService.getMyTrips(authentication.getName()));
    }

    @GetMapping("/{tripId}")
    public ResponseEntity<TripResponse> getTripByTripId(@PathVariable Long tripId,Authentication authentication)
    {
        return ResponseEntity.ok(tripService.getTripById(tripId, authentication.getName()));
    }

    @PatchMapping("/{tripId}")
    public ResponseEntity<TripResponse> updateTrip(@PathVariable Long tripId, Authentication authentication, @Valid @RequestBody UpdateTripRequest request)
    {
        return ResponseEntity.ok(tripService.updateTrip(tripId, authentication.getName(),request));
    }

    @DeleteMapping("/{tripId}")
    public ResponseEntity<Void> deleteTrip(@PathVariable Long tripId,Authentication authentication)
    {
        tripService.deleteTrip(tripId, authentication.getName());
        return ResponseEntity.noContent().build();
    }
}
