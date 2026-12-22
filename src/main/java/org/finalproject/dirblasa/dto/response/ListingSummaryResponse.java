package org.finalproject.dirblasa.dto.response;

import org.finalproject.dirblasa.enums.HousingType;
import org.finalproject.dirblasa.enums.ListingStatus;

import java.math.BigDecimal;

public record ListingSummaryResponse(
        Long id,
        String title,
        String city,
        String neighborhood,
        HousingType housingType,
        BigDecimal monthlyPrice,
        ListingStatus status
) {
}
