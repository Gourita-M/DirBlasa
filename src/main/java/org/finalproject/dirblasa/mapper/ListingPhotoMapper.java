package org.finalproject.dirblasa.mapper;

import org.finalproject.dirblasa.dto.request.ListingPhotoRequest;
import org.finalproject.dirblasa.dto.response.ListingPhotoResponse;
import org.finalproject.dirblasa.entity.ListingPhoto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ListingPhotoMapper {

    @Mapping(target = "listingId", source = "listing.id")
    ListingPhotoResponse toResponse(ListingPhoto photo);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "listing", ignore = true)
    void updatePhoto(
            ListingPhotoRequest request,
            @MappingTarget ListingPhoto photo
    );
}
