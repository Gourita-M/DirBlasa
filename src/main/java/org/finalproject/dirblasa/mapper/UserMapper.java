package org.finalproject.dirblasa.mapper;

import org.finalproject.dirblasa.dto.request.UserUpdateRequest;
import org.finalproject.dirblasa.dto.response.UserResponse;
import org.finalproject.dirblasa.dto.response.UserSummaryResponse;
import org.finalproject.dirblasa.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserSummaryResponse toSummary(User user);

    UserResponse toResponse(User user);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "enabled", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "listings", ignore = true)
    @Mapping(target = "sentRequests", ignore = true)
    @Mapping(target = "reviewsWritten", ignore = true)
    @Mapping(target = "reviewsReceived", ignore = true)
    @Mapping(target = "messages", ignore = true)
    @Mapping(target = "reports", ignore = true)
    @Mapping(target = "conversations", ignore = true)
    @Mapping(target = "favorites", ignore = true)
    void updateUser(
            UserUpdateRequest request,
            @MappingTarget User user
    );
}