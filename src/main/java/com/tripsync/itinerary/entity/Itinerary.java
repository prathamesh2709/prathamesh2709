package com.tripsync.itinerary.entity;

import com.tripsync.common.entity.BaseEntity;
import com.tripsync.trip.entity.Trip;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Entity
@Setter
@NoArgsConstructor
@Table(name = "itineraries",uniqueConstraints = {

        //The below code is for to track the error as the uniques constrainst are applied
        //with name uk_itineraries_trip_date on following columns "trip_id","itinerary_date"
        @UniqueConstraint(name = "uk_itineraries_trip_date",columnNames =
                {
                        "trip_id","itinerary_date"
                })
})
public class Itinerary  extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "trip_id",nullable = false)
    private Trip trip;

    @Column(name = "itinerary_date",nullable = false)
    private LocalDate itineraryDate;

    @Column(length = 100)
    private String notes;
}
