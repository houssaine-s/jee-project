package org.course.services;

import org.course.dtos.CourseDto;

import java.util.List;

public interface ICourseService {
        CourseDto addCourse(CourseDto courseDto);
        CourseDto updateCourse(CourseDto courseDto);
        void deleteCourse(Long id);
        CourseDto getCourseById(Long id);
        List<CourseDto> selectCourses();
    }
