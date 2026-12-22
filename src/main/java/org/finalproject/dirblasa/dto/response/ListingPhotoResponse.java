package org.finalproject.dirblasa.dto.response;

public record ListingPhotoResponse(
        Long id,
        String photoUrl,
        String description,
        Integer displayOrder,
        Long listingId
) {
}
