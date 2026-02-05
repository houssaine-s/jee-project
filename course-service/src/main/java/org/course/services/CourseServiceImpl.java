package org.course.services;

import lombok.RequiredArgsConstructor;
import org.course.dtos.CourseDto;
import org.course.entities.CourseEntity;
import org.course.mappers.CourseMapper;
import org.course.repositories.CourseRepository;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class CourseServiceImpl implements ICourseService {

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    @Override
    public CourseDto addCourse(CourseDto courseDto) {
        CourseEntity entity = courseMapper.toEntity(courseDto);
        CourseEntity savedEntity = courseRepository.save(entity);
        return courseMapper.toDto(savedEntity);
    }

    @Override
    public CourseDto updateCourse(CourseDto courseDto) {
        if (courseDto.getId() == null) {
            throw new IllegalArgumentException("Course ID cannot be null for update");
        }
        if (!courseRepository.existsById(courseDto.getId())) {
            throw new RuntimeException("Course not found with id: " + courseDto.getId());
        }
        CourseEntity entity = courseMapper.toEntity(courseDto);
        CourseEntity updatedEntity = courseRepository.save(entity);
        return courseMapper.toDto(updatedEntity);
    }

    @Override
    public void deleteCourse(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new RuntimeException("Course not found with id: " + id);
        }
        courseRepository.deleteById(id);
    }

    @Override
    @Transactional
    public CourseDto getCourseById(Long id) {
        CourseEntity entity = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));
        return courseMapper.toDto(entity);
    }

    @Override
    @Transactional
    public List<CourseDto> selectCourses() {
        return courseRepository.findAll()
                .stream()
                .map(courseMapper::toDto)
                .collect(Collectors.toList());
    }
}
