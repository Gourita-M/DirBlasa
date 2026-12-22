package org.finalproject.dirblasa.dto.request;

import jakarta.validation.constraints.NotNull;

public record ConversationCreateRequest(
        @NotNull
        Long participantId,

        Long listingId
) {
}
