package org.finalproject.dirblasa.dto.response;

import org.finalproject.dirblasa.enums.RequestStatus;

import java.time.LocalDateTime;

public record RoommateRequestResponse(
        Long id,
        String message,
        RequestStatus status,

        UserSummaryResponse requester,

        ListingSummaryResponse listing,

        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
