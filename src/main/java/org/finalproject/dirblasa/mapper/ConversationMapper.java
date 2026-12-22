package org.finalproject.dirblasa.mapper;

import org.finalproject.dirblasa.dto.response.ConversationResponse;
import org.finalproject.dirblasa.entity.Conversation;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ConversationMapper {

    ConversationResponse toResponse(Conversation conversation);
}
