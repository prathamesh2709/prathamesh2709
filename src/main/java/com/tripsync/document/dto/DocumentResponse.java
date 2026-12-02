package com.tripsync.document.dto;

import java.time.LocalDateTime;

//It will return the actual meta data file
public record DocumentResponse(
        Long id,
        Long tripId,
        Long uploadedById,
        String originalFileName,
        String contentType,
        Long fileSize,
        LocalDateTime createdAt
) {

}
