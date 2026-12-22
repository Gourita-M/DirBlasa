package org.finalproject.dirblasa.dto.response;

public record UserSummaryResponse(
        Long id,
        String firstName,
        String lastName,
        String profilePhoto
) {
}
