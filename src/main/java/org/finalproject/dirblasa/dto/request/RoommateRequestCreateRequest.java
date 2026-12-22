package org.finalproject.dirblasa.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RoommateRequestCreateRequest(
        @NotNull
        Long listingId,

        @Size(max = 2000)
        String message
) {
}
