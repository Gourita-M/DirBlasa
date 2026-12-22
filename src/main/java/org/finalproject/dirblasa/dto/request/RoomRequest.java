package org.finalproject.dirblasa.dto.request;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record RoomRequest(
        @NotBlank
        @Size(max = 100)
        String name,

        String description,

        @NotNull
        @DecimalMin("0.0")
        BigDecimal monthlyPrice,

        @NotNull
        @Min(1)
        Integer capacity
) {
}
