package com.example.eduplatform.web;

import com.example.eduplatform.entities.Course;
import com.example.eduplatform.entities.Module;
import com.example.eduplatform.services.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public ResponseEntity<Course> createCourse(@Valid @RequestBody Course course) {
        Course saved = courseService.createCourse(course);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public ResponseEntity<List<Course>> list() {
        return ResponseEntity.ok(courseService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> get(@PathVariable Long id) {
        return courseService.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/modules")
    public ResponseEntity<Course> addModule(@PathVariable Long id, @RequestBody Module module) {
        Course updated = courseService.addModule(id, module);
        return ResponseEntity.ok(updated);
    }
}

