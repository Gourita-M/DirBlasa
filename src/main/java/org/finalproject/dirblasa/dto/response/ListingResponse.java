package org.finalproject.dirblasa.dto.response;

import org.finalproject.dirblasa.enums.GenderPreference;
import org.finalproject.dirblasa.enums.HousingType;
import org.finalproject.dirblasa.enums.ListingStatus;
import org.finalproject.dirblasa.enums.LocationVisibility;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

public record ListingResponse(
        Long id,
        String title,
        String description,

        HousingType housingType,

        String city,
        String neighborhood,

        // Do not expose the exact address unless the access policy allows it.
        String publicAddress,

        Double latitude,
        Double longitude,

        LocationVisibility locationVisibility,

        BigDecimal monthlyPrice,
        String charges,
        LocalDate availableFrom,

        GenderPreference genderPreference,

        Set<String> amenities,

        ListingStatus status,

        UserSummaryResponse owner,

        List<RoomResponse> rooms,
        List<ListingPhotoResponse> photos,

        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
