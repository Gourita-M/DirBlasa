package org.finalproject.dirblasa.mapper;

import org.finalproject.dirblasa.dto.response.ReportResponse;
import org.finalproject.dirblasa.entity.Report;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ReportMapper {
    ReportResponse toResponse(Report report);
}
