package org.finalproject.dirblasa.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.finalproject.dirblasa.enums.ReportTargetType;

public record ReportCreateRequest(
        @NotNull
        ReportTargetType targetType,

        Long reportedUserId,

        Long listingId,

        @NotBlank
        @Size(max = 500)
        String reason,

        @Size(max = 2000)
        String description
) {
}
