package org.finalproject.dirblasa.dto.response;

import java.time.LocalDateTime;
import java.util.Set;

public record ConversationResponse(
        Long id,

        Set<UserSummaryResponse> participants,

        ListingSummaryResponse listing,

        LocalDateTime createdAt
) {
}
