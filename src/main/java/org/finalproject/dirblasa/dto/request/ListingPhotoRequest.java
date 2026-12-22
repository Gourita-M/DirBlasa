package org.finalproject.dirblasa.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ListingPhotoRequest(
        @NotBlank
        String photoUrl,

        @Size(max = 255)
        String description,

        Integer displayOrder
) {
}
