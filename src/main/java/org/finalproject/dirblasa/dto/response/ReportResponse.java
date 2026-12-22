package org.finalproject.dirblasa.dto.response;

import org.finalproject.dirblasa.enums.ReportStatus;
import org.finalproject.dirblasa.enums.ReportTargetType;

import java.time.LocalDateTime;

public record ReportResponse(
        Long id,
        String reason,
        String description,

        ReportTargetType targetType,
        ReportStatus status,

        UserSummaryResponse reporter,
        UserSummaryResponse reportedUser,

        ListingSummaryResponse listing,

        LocalDateTime createdAt
) {
}
