package com.example.applications.services;

import com.example.applications.dto.CoursesDto;
import com.example.applications.model.Courses;
import com.example.applications.repository.CoursesRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CoursesService {
    private final CoursesRepository coursesRepository;

    public CoursesService(CoursesRepository coursesRepository) {
        this.coursesRepository = coursesRepository;
    }
    public List<CoursesDto> getAllCourses() {
        return coursesRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }
    public CoursesDto getCourseById(Long id) {
        Courses course = coursesRepository.findById(id).orElseThrow(() -> new RuntimeException("курс не найден"));
        return toDto(course);}


    public CoursesDto createCourse(CoursesDto dto) {
        Courses course = toEntity(dto);
        Courses saved = coursesRepository.save(course);
        return toDto(saved);
    }

    public CoursesDto updateCourse(Long id, CoursesDto dto) {
        Courses course = coursesRepository.findById(id).orElseThrow(() -> new RuntimeException("курс не найден"));
        course.setName(dto.getName());
        course.setDescription(dto.getDescription());
        course.setPrice(dto.getPrice());
        return toDto(coursesRepository.save(course));
    }

    public void deleteCourse(Long id) {
        if (!coursesRepository.existsById(id)) {
            throw new RuntimeException("Курс не найден");
        }
        coursesRepository.deleteById(id);
    }

    public CoursesDto toDto(Courses course) {
        CoursesDto dto = new CoursesDto();
        dto.setId(course.getId());
        dto.setName(course.getName());
        dto.setDescription(course.getDescription());
        dto.setPrice(course.getPrice());
        return dto;}
    public Courses toEntity(CoursesDto dto) {
        Courses course = new Courses();
        course.setId(dto.getId());
        course.setName(dto.getName());
        course.setDescription(dto.getDescription());
        course.setPrice(dto.getPrice());
        return course;
    }
}
