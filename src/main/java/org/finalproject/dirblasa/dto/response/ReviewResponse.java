package org.finalproject.dirblasa.dto.response;

import java.time.LocalDateTime;

public record ReviewResponse(
        Long id,
        Integer rating,
        String comment,
        UserSummaryResponse author,
        UserSummaryResponse reviewedUser,
        LocalDateTime createdAt
) {
}
