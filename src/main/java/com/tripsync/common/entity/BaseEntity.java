package com.tripsync.common.entity;


import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

import java.time.LocalDateTime;

//below method reduces the code duplicacy and timestamp handling is improved

//the Mapped super class means this class fields will mapped with the child class fields
//this will not create separate table for the below class
@MappedSuperclass
public abstract class BaseEntity {
    @Column(name="created_at",nullable = false,updatable = false)
    private LocalDateTime createdAt;

    @Column(name="updated_at",nullable = false)
    private LocalDateTime updatedAT;


    //before child entity insert
    @PrePersist
    protected void onCreate()
    {
        LocalDateTime now = LocalDateTime.now();
        createdAt=now;
        updatedAT=now;
    }

    //before child entity update
    @PreUpdate
    protected void onUpdate()
    {
        updatedAT=LocalDateTime.now();
    }

    public LocalDateTime getCreatedAt()
    {
        return createdAt;
    }

    protected LocalDateTime getUpdatedAt()
    {
        return updatedAT;
    }
}
