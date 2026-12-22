package org.finalproject.dirblasa.mapper;

import org.finalproject.dirblasa.dto.response.ReviewResponse;
import org.finalproject.dirblasa.entity.Review;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ReviewMapper {
    ReviewResponse toResponse(Review review);
}
