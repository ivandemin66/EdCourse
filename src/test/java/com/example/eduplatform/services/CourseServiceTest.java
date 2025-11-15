package com.example.eduplatform.services;

import com.example.eduplatform.entities.Course;
import com.example.eduplatform.entities.Module;
import com.example.eduplatform.repositories.CourseRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

public class CourseServiceTest {

    @Test
    void addModuleToCourse() {
        CourseRepository repo = Mockito.mock(CourseRepository.class);
        CourseService service = new CourseService(repo);

        Course course = new Course();
        course.setId(1L);
        course.setTitle("C");

        when(repo.findById(1L)).thenReturn(Optional.of(course));
        when(repo.save(any(Course.class))).thenAnswer(inv -> inv.getArgument(0));

        Module m = new Module();
        m.setTitle("ModX");

        Course updated = service.addModule(1L, m);

        assertThat(updated.getModules()).contains(m);
        assertThat(m.getCourse()).isEqualTo(course);
    }
}

