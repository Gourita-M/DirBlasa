package org.finalproject.dirblasa.dto.request;

import jakarta.validation.constraints.NotNull;

public record FavoriteCreateRequest(
        @NotNull
        Long listingId
) {
}
