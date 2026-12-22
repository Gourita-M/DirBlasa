package org.finalproject.dirblasa.dto.response;

import org.finalproject.dirblasa.enums.RoomStatus;

import java.math.BigDecimal;

public record RoomResponse(
        Long id,
        String name,
        String description,
        BigDecimal monthlyPrice,
        Integer capacity,
        RoomStatus status,
        Long listingId
) {
}
