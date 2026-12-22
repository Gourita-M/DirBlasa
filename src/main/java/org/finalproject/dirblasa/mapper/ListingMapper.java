package org.finalproject.dirblasa.mapper;

import org.finalproject.dirblasa.dto.request.ListingRequest;
import org.finalproject.dirblasa.dto.response.ListingResponse;
import org.finalproject.dirblasa.dto.response.ListingSummaryResponse;
import org.finalproject.dirblasa.entity.Listing;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ListingMapper {

    ListingSummaryResponse toSummary(Listing listing);

    @Mapping(target = "publicAddress", ignore = true)
    ListingResponse toResponse(Listing listing);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "owner", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "rooms", ignore = true)
    @Mapping(target = "photos", ignore = true)
    @Mapping(target = "requests", ignore = true)
    @Mapping(target = "favorites", ignore = true)
    @Mapping(target = "conversations", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateListing(
            ListingRequest request,
            @MappingTarget Listing listing
    );
}
