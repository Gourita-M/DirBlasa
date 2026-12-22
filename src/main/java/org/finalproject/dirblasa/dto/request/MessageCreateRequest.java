package org.finalproject.dirblasa.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record MessageCreateRequest(
        @NotNull
        Long conversationId,

        @NotBlank
        @Size(max = 5000)
        String content
) {
}
