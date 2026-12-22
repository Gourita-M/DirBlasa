package org.finalproject.dirblasa.mapper;

import org.finalproject.dirblasa.dto.request.RoomRequest;
import org.finalproject.dirblasa.dto.response.RoomResponse;
import org.finalproject.dirblasa.entity.Room;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface RoomMapper {

    @Mapping(target = "listingId", source = "listing.id")
    RoomResponse toResponse(Room room);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "listing", ignore = true)
    @Mapping(target = "status", ignore = true)
    void updateRoom(RoomRequest request, @MappingTarget Room room);
}
