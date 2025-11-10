package com.example.applications.controller;

import com.example.applications.dto.CoursesDto;
import com.example.applications.services.CoursesService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CoursesController {
    private final CoursesService coursesService;

    public CoursesController(CoursesService coursesService) {
        this.coursesService = coursesService;
    }

    @GetMapping
    public List<CoursesDto> getAllCourses() {
        return coursesService.getAllCourses();
    }

    @GetMapping("/{id}")
    public CoursesDto getCourseById(@PathVariable Long id) {
        return coursesService.getCourseById(id);
    }
    @PostMapping
    public CoursesDto createCourse(@RequestBody CoursesDto dto) {
        return coursesService.createCourse(dto);}
    @PutMapping("/{id}")
    public CoursesDto updateCourse(@PathVariable Long id, @RequestBody CoursesDto dto) {
        return coursesService.updateCourse(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteCourse(@PathVariable Long id) {
        coursesService.deleteCourse(id);
        return "ID " + id + " удален";
    }
}
