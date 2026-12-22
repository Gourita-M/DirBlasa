package org.finalproject.dirblasa.dto.response;

import java.time.LocalDateTime;

public record FavoriteResponse(
        Long id,
        UserSummaryResponse user,
        ListingSummaryResponse listing,
        LocalDateTime createdAt
) {
}
