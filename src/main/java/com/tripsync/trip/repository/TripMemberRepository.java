package com.tripsync.trip.repository;

import com.tripsync.trip.entity.TripMember;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TripMemberRepository extends JpaRepository<TripMember,Long> {

    List<TripMember> findByTrip_Id(Long id);
    List<TripMember> findByUser_Id(Long userId);
    Optional<TripMember> findByTrip_IdAndUser_Id(Long tripId, Long userId);
    boolean existsByTrip_IdAndUser_Id(Long tripId, Long userId);
}
