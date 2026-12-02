package com.tripsync.document.entity;


import com.tripsync.common.entity.BaseEntity;
import com.tripsync.trip.entity.Trip;
import com.tripsync.user.entity.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "documents")

//As we are extending BaseEntity we will get creation and updation date
public class TripDocument extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    //One Trip many Document
    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "trip_id",nullable = false)
    private Trip trip;


    //One User many document
    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "uploaded_by_id",nullable = false)
    private User uploadedBy;

    @Column(name = "original_filename",nullable = false,length = 255)
    private String originalFilename;

    //One Trip can have many documents.
    //One User can upload many documents.
    //Each TripDocument belongs to exactly one trip and was uploaded by exactly one user.

    @Column(name = "stoarge_key",nullable = false,length = 100)
    private String storageKey;

    @Column(name = "content_type",nullable = false,length = 100)
    private String contentType;

    @NotNull
    @Positive
    @Column(name = "file_size",nullable = false)
    private Long fileSize;
}
