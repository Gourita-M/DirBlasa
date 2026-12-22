package org.finalproject.dirblasa.mapper;

import org.finalproject.dirblasa.dto.response.RoommateRequestResponse;
import org.finalproject.dirblasa.entity.RoommateRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoommateRequestMapper {

    RoommateRequestResponse toResponse(RoommateRequest request);
}
