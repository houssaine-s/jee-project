package org.course.mappers;

import org.course.dtos.CourseDto;
import org.course.entities.CourseEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CourseMapper {
    CourseEntity toEntity(CourseDto courseDto);
    CourseDto toDto(CourseEntity courseEntity);
}
