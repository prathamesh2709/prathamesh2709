package com.tripsync.document.dto;

import org.springframework.core.io.Resource;

//It will provide the meta data to the Document response for download

public record DocumentDownload(
        Resource resource,
        String originalFilename,
        String contentType
) {
}
