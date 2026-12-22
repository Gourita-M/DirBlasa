package org.finalproject.dirblasa.dto.request;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.finalproject.dirblasa.enums.GenderPreference;
import org.finalproject.dirblasa.enums.HousingType;
import org.finalproject.dirblasa.enums.LocationVisibility;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

public record ListingRequest(
        @NotBlank
        @Size(max = 150)
        String title,

        @NotBlank
        String description,

        @NotNull
        HousingType housingType,

        @NotBlank
        String address,

        @NotBlank
        String city,

        @NotBlank
        String neighborhood,

        @NotNull
        @DecimalMin("-90.0")
        @DecimalMax("90.0")
        Double latitude,

        @NotNull
        @DecimalMin("-180.0")
        @DecimalMax("180.0")
        Double longitude,

        @NotNull
        LocationVisibility locationVisibility,

        @DecimalMin("0.0")
        BigDecimal monthlyPrice,

        String charges,

        LocalDate availableFrom,

        GenderPreference genderPreference,

        Set<String> amenities
) {
}
