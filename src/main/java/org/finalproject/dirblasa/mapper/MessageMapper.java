package org.finalproject.dirblasa.mapper;

import org.finalproject.dirblasa.dto.response.MessageResponse;
import org.finalproject.dirblasa.entity.Message;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MessageMapper {

    @Mapping(target = "conversationId", source = "conversation.id")
    MessageResponse toResponse(Message message);
}
