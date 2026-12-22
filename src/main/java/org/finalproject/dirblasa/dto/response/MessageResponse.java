package org.finalproject.dirblasa.dto.response;

import java.time.LocalDateTime;

public record MessageResponse(
        Long id,
        String content,
        UserSummaryResponse sender,
        Long conversationId,
        boolean read,
        LocalDateTime sentAt
) {
}
