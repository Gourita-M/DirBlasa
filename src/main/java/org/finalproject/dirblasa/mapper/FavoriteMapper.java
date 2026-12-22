package org.finalproject.dirblasa.mapper;

import org.finalproject.dirblasa.dto.response.FavoriteResponse;
import org.finalproject.dirblasa.entity.Favorite;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FavoriteMapper {

    FavoriteResponse toResponse(Favorite favorite);
}
